package com.xinxuan.retail.product.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinxuan.retail.product.entity.Product;
import com.xinxuan.retail.product.service.ProductService;
import com.xinxuan.retail.product.mapper.ProductMapper;
import org.springframework.stereotype.Service;

/**
* @author 16102
* @description 针对表【product(商品表（SPU）)】的数据库操作Service实现
* @createDate 2026-03-30 19:36:57
*/
@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product>
    implements ProductService{

}




