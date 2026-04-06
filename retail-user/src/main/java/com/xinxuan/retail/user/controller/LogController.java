package com.xinxuan.retail.user.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.util.StringUtils;
import com.xinxuan.retail.common.result.PageResult;
import com.xinxuan.retail.common.result.Result;
import com.xinxuan.retail.user.dto.LogPageRequest;
import com.xinxuan.retail.user.entity.SysOperationLog;
import com.xinxuan.retail.user.service.SysOperationLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "日志管理")
@RestController
@RequestMapping("/user/log")
@RequiredArgsConstructor
public class LogController {

    private final SysOperationLogService logService;

    @ApiOperation("分页查询操作日志")
    @GetMapping("/page")
    public Result<PageResult<SysOperationLog>> page(LogPageRequest request) {
        Page<SysOperationLog> page = new Page<>(request.getPageNum(), request.getPageSize());
        LambdaQueryWrapper<SysOperationLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(request.getUsername()),
                        SysOperationLog::getUsername, request.getUsername())
               .like(StringUtils.hasText(request.getModule()),
                        SysOperationLog::getModule, request.getModule())
               .ge(request.getStartTime() != null,
                        SysOperationLog::getCreateTime, request.getStartTime())
               .le(request.getEndTime() != null,
                        SysOperationLog::getCreateTime, request.getEndTime())
               .orderByDesc(SysOperationLog::getCreateTime);
        Page<SysOperationLog> result = logService.page(page, wrapper);
        return Result.success(new PageResult<>(result.getTotal(), result.getRecords()));
    }
}