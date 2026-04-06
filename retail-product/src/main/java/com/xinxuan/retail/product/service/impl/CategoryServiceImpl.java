package com.xinxuan.retail.product.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinxuan.retail.product.entity.Category;
import com.xinxuan.retail.product.service.CategoryService;
import com.xinxuan.retail.product.mapper.CategoryMapper;
import org.springframework.stereotype.Service;

/**
* @author 16102
* @description 针对表【category(商品分类表)】的数据库操作Service实现
* @createDate 2026-03-30 19:36:57
*/
@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category>
    implements CategoryService{

}




