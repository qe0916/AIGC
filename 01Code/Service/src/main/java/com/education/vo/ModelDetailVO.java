package com.education.vo;

import lombok.Data;
import java.util.List;

@Data
public class ModelDetailVO extends ModelVO {
    private String version;
    private String downloadCount;
    private String filePath;
    private String compatibleVersions;
    private String installationGuide;
    private String sampleImages;
    private String usageInstructions;
    private List<String> previewImages;
}