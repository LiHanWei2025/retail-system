-- 为商品表添加推荐和特价字段
USE retail_product_db;

-- 添加是否推荐字段（0-否，1-是，默认 0）
ALTER TABLE product ADD COLUMN `is_featured` INT DEFAULT 0 COMMENT '是否推荐 0 否 1 是' AFTER expire_warn_days;

-- 添加特价价格字段（允许 NULL，不推荐时为空）
ALTER TABLE product ADD COLUMN `featured_price` DECIMAL(10,2) DEFAULT NULL COMMENT '特价价格' AFTER is_featured;

-- 验证添加结果
SELECT COLUMN_NAME, DATA_TYPE, COLUMN_COMMENT, COLUMN_DEFAULT, IS_NULLABLE
FROM INFORMATION_SCHEMA.COLUMNS
WHERE TABLE_SCHEMA = 'retail_product_db'
  AND TABLE_NAME = 'product'
  AND COLUMN_NAME IN ('is_featured', 'featured_price');
