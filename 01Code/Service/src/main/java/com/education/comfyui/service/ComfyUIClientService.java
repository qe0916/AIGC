package com.comfyui.service;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * ComfyUI API客户端
 */
@Slf4j
@Service
public class ComfyUIClientService {

    @Value("${comfyui.host}")
    private String comfyuiHost;

    private final OkHttpClient httpClient;
    private final Gson gson = new Gson();

    public ComfyUIClientService() {
        this.httpClient = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)
                .build();
    }

    /**
     * 检查ComfyUI是否在线
     */
    public boolean isOnline() {
        try {
            Request request = new Request.Builder()
                    .url(comfyuiHost + "/system_stats")
                    .get()
                    .build();
            try (Response response = httpClient.newCall(request).execute()) {
                return response.isSuccessful();
            }
        } catch (Exception e) {
            log.warn("ComfyUI不可用: {}", e.getMessage());
            return false;
        }
    }

    /**
     * 获取系统信息
     */
    public JsonObject getSystemInfo() throws IOException {
        Request request = new Request.Builder()
                .url(comfyuiHost + "/system_stats")
                .get()
                .build();
        try (Response response = httpClient.newCall(request).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                return gson.fromJson(response.body().string(), JsonObject.class);
            }
        }
        return null;
    }

    /**
     * 获取所有节点信息
     */
    public JsonObject getObjectInfo() throws IOException {
        Request request = new Request.Builder()
                .url(comfyuiHost + "/object_info")
                .get()
                .build();
        try (Response response = httpClient.newCall(request).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                return gson.fromJson(response.body().string(), JsonObject.class);
            }
        }
        return null;
    }

    /**
     * 提交工作流执行
     */
    public JsonObject queuePrompt(Map<String, Object> prompt, String clientId) throws IOException {
        Map<String, Object> payload = Map.of(
                "prompt", prompt,
                "client_id", clientId
        );

        RequestBody body = RequestBody.create(
                gson.toJson(payload),
                MediaType.parse("application/json")
        );

        Request request = new Request.Builder()
                .url(comfyuiHost + "/prompt")
                .post(body)
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                return gson.fromJson(response.body().string(), JsonObject.class);
            } else {
                String errorBody = response.body() != null ? response.body().string() : "Unknown error";
                throw new IOException("提交任务失败: " + errorBody);
            }
        }
    }

    /**
     * 获取任务历史
     */
    public JsonObject getHistory(String promptId) throws IOException {
        String url = promptId != null 
                ? comfyuiHost + "/history/" + promptId 
                : comfyuiHost + "/history";
        
        Request request = new Request.Builder()
                .url(url)
                .get()
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                return gson.fromJson(response.body().string(), JsonObject.class);
            }
        }
        return null;
    }

    /**
     * 获取队列状态
     */
    public JsonObject getQueue() throws IOException {
        Request request = new Request.Builder()
                .url(comfyuiHost + "/queue")
                .get()
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                return gson.fromJson(response.body().string(), JsonObject.class);
            }
        }
        return null;
    }

    /**
     * 中断当前任务
     */
    public void interrupt() throws IOException {
        Request request = new Request.Builder()
                .url(comfyuiHost + "/interrupt")
                .post(RequestBody.create("", MediaType.parse("application/json")))
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            log.info("中断任务: {}", response.isSuccessful());
        }
    }

    /**
     * 获取生成的图片
     */
    public byte[] getImage(String filename, String subfolder, String type) throws IOException {
        HttpUrl url = HttpUrl.parse(comfyuiHost + "/view").newBuilder()
                .addQueryParameter("filename", filename)
                .addQueryParameter("subfolder", subfolder != null ? subfolder : "")
                .addQueryParameter("type", type != null ? type : "output")
                .build();

        Request request = new Request.Builder()
                .url(url)
                .get()
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                return response.body().bytes();
            }
        }
        return null;
    }

    /**
     * 上传图片
     */
    public JsonObject uploadImage(byte[] imageData, String filename) throws IOException {
        RequestBody requestBody = new MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart("image", filename,
                        RequestBody.create(imageData, MediaType.parse("image/png")))
                .build();

        Request request = new Request.Builder()
                .url(comfyuiHost + "/upload/image")
                .post(requestBody)
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                return gson.fromJson(response.body().string(), JsonObject.class);
            }
        }
        return null;
    }
}
