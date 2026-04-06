package com.xinxuan.retail.user.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LogPageRequest {
    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private String username;
    private String module;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}