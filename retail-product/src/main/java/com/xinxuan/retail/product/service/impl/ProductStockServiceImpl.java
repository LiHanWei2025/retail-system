package com.xinxuan.retail.product.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinxuan.retail.product.entity.ProductStock;
import com.xinxuan.retail.product.service.ProductStockService;
import com.xinxuan.retail.product.mapper.ProductStockMapper;
import org.springframework.stereotype.Service;

/**
* @author 16102
* @description 针对表【product_stock(库存表)】的数据库操作Service实现
* @createDate 2026-03-30 19:36:57
*/
@Service
public class ProductStockServiceImpl extends ServiceImpl<ProductStockMapper, ProductStock>
    implements ProductStockService{

}




