package com.xinxuan.retail.common.result;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * ClassName: PageResult Package: com.xinxuan.retail.common.result
 * Createtime:2026-03-31
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResult<T> {
    private Long total;
    private List<T> list;
    private Long pageNum;
    private Long pageSize;
    private Long pages;
    
    public PageResult(Long total, List<T> list) {
        this.total = total;
        this.list = list;
    }
}
