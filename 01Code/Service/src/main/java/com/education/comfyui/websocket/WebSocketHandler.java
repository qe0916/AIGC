package com.comfyui.websocket;

import com.comfyui.security.JwtTokenProvider;
import com.google.gson.Gson;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.net.URI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
@RequiredArgsConstructor
public class WebSocketHandler extends TextWebSocketHandler {

    private final JwtTokenProvider jwtTokenProvider;
    private final Gson gson = new Gson();

    // 用户ID -> WebSocket会话
    private final ConcurrentHashMap<String, WebSocketSession> userSessions = new ConcurrentHashMap<>();
    // 会话ID -> 用户ID
    private final ConcurrentHashMap<String, String> sessionUserMap = new ConcurrentHashMap<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        String userId = getUserIdFromSession(session);
        if (userId != null) {
            userSessions.put(userId, session);
            sessionUserMap.put(session.getId(), userId);
            log.info("WebSocket连接建立: userId={}", userId);
            
            // 发送连接成功消息
            sendMessage(session, Map.of(
                    "type", "connected",
                    "userId", userId,
                    "timestamp", System.currentTimeMillis()
            ));
        } else {
            log.warn("WebSocket连接未认证");
            sendMessage(session, Map.of(
                    "type", "connected",
                    "userId", "anonymous",
                    "timestamp", System.currentTimeMillis()
            ));
        }
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> data = gson.fromJson(message.getPayload(), Map.class);
            String type = (String) data.get("type");

            switch (type) {
                case "ping":
                    sendMessage(session, Map.of("type", "pong", "timestamp", System.currentTimeMillis()));
                    break;
                case "subscribe":
                    String taskId = (String) data.get("taskId");
                    log.info("订阅任务: {}", taskId);
                    sendMessage(session, Map.of("type", "subscribed", "taskId", taskId));
                    break;
                default:
                    log.debug("未知消息类型: {}", type);
            }
        } catch (Exception e) {
            log.error("处理WebSocket消息失败", e);
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        String userId = sessionUserMap.remove(session.getId());
        if (userId != null) {
            userSessions.remove(userId);
            log.info("WebSocket连接关闭: userId={}", userId);
        }
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        log.error("WebSocket传输错误", exception);
        session.close(CloseStatus.SERVER_ERROR);
    }

    /**
     * 从会话中获取用户ID
     */
    private String getUserIdFromSession(WebSocketSession session) {
        try {
            URI uri = session.getUri();
            if (uri != null && uri.getQuery() != null) {
                String query = uri.getQuery();
                for (String param : query.split("&")) {
                    String[] kv = param.split("=");
                    if (kv.length == 2 && "token".equals(kv[0])) {
                        String token = kv[1];
                        if (jwtTokenProvider.validateToken(token)) {
                            return jwtTokenProvider.getUserIdFromToken(token).toString();
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.warn("解析WebSocket token失败", e);
        }
        return null;
    }

    /**
     * 发送消息给指定会话
     */
    private void sendMessage(WebSocketSession session, Object message) {
        try {
            if (session.isOpen()) {
                session.sendMessage(new TextMessage(gson.toJson(message)));
            }
        } catch (IOException e) {
            log.error("发送WebSocket消息失败", e);
        }
    }

    /**
     * 发送消息给指定用户
     */
    public void sendToUser(String userId, Object message) {
        WebSocketSession session = userSessions.get(userId);
        if (session != null && session.isOpen()) {
            sendMessage(session, message);
        }
    }

    /**
     * 发送进度更新
     */
    public void sendProgress(String userId, String taskId, int progress, String message) {
        sendToUser(userId, Map.of(
                "type", "task_progress",
                "taskId", taskId,
                "progress", progress,
                "message", message,
                "timestamp", System.currentTimeMillis()
        ));
    }

    /**
     * 发送任务完成通知
     */
    public void sendCompleted(String userId, String taskId, String resultUrl) {
        sendToUser(userId, Map.of(
                "type", "task_completed",
                "taskId", taskId,
                "resultUrl", resultUrl,
                "timestamp", System.currentTimeMillis()
        ));
    }

    /**
     * 发送任务失败通知
     */
    public void sendFailed(String userId, String taskId, String error) {
        sendToUser(userId, Map.of(
                "type", "task_failed",
                "taskId", taskId,
                "error", error,
                "timestamp", System.currentTimeMillis()
        ));
    }

    /**
     * 广播消息
     */
    public void broadcast(Object message) {
        userSessions.values().forEach(session -> sendMessage(session, message));
    }

    /**
     * 获取在线用户数
     */
    public int getOnlineCount() {
        return userSessions.size();
    }
}
