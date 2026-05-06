package com.healthcare.ai.dto;

import lombok.Data;
import java.util.Map;

@Data
public class ActionRequest {
    private String action;
    private Map<String, Object> data;
}