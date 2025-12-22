package com.education.webui.entity;

public class Model {
    private Integer id;
    private String name;
    private String desc;
    private String imgUrl;
    private String style;
    private Double rating;
    private String useCount;
    private String updateTime;

    // ✅ 手动加上全参构造方法
    public Model(Integer id, String name, String desc, String imgUrl, String style, Double rating, String useCount, String updateTime) {
        this.id = id;
        this.name = name;
        this.desc = desc;
        this.imgUrl = imgUrl;
        this.style = style;
        this.rating = rating;
        this.useCount = useCount;
        this.updateTime = updateTime;
    }

    // ✅ 还必须加无参构造（Spring JSON 反序列化需要）
    public Model() {}

    // ✅ 自动生成 getter/setter（你可以让 IDEA 帮你生成）
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDesc() { return desc; }
    public void setDesc(String desc) { this.desc = desc; }

    public String getImgUrl() { return imgUrl; }
    public void setImgUrl(String imgUrl) { this.imgUrl = imgUrl; }

    public String getStyle() { return style; }
    public void setStyle(String style) { this.style = style; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public String getUseCount() { return useCount; }
    public void setUseCount(String useCount) { this.useCount = useCount; }

    public String getUpdateTime() { return updateTime; }
    public void setUpdateTime(String updateTime) { this.updateTime = updateTime; }
}