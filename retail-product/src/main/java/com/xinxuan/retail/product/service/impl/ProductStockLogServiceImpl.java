package com.xinxuan.retail.product.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinxuan.retail.product.entity.ProductStockLog;
import com.xinxuan.retail.product.service.ProductStockLogService;
import com.xinxuan.retail.product.mapper.ProductStockLogMapper;
import org.springframework.stereotype.Service;

/**
* @author 16102
* @description 针对表【product_stock_log(库存变动记录表)】的数据库操作Service实现
* @createDate 2026-03-30 19:36:57
*/
@Service
public class ProductStockLogServiceImpl extends ServiceImpl<ProductStockLogMapper, ProductStockLog>
    implements ProductStockLogService{

}




