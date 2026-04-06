package com.xinxuan.retail.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 货位表
 * @TableName shelf_slot
 */
@TableName(value ="shelf_slot")
@Data
public class ShelfSlot {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 货架ID
     */
    private Long shelfId;

    /**
     * 层号
     */
    private Integer rowNum;

    /**
     * 列号
     */
    private Integer colNum;

    /**
     * 货位编码（如A01-2-3）
     */
    private String slotCode;

    /**
     * 绑定SKUID
     */
    private Long skuId;

    /**
     * 是否空缺--0空缺1有货
     */
    private Integer isEmpty;

    /**
     * 状态（1正常 0禁用）
     */
    private Integer status;

    /**
     * 创建时间
     */
    private Date createTime;

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        ShelfSlot other = (ShelfSlot) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getShelfId() == null ? other.getShelfId() == null : this.getShelfId().equals(other.getShelfId()))
            && (this.getRowNum() == null ? other.getRowNum() == null : this.getRowNum().equals(other.getRowNum()))
            && (this.getColNum() == null ? other.getColNum() == null : this.getColNum().equals(other.getColNum()))
            && (this.getSlotCode() == null ? other.getSlotCode() == null : this.getSlotCode().equals(other.getSlotCode()))
            && (this.getSkuId() == null ? other.getSkuId() == null : this.getSkuId().equals(other.getSkuId()))
            && (this.getIsEmpty() == null ? other.getIsEmpty() == null : this.getIsEmpty().equals(other.getIsEmpty()))
            && (this.getStatus() == null ? other.getStatus() == null : this.getStatus().equals(other.getStatus()))
            && (this.getCreateTime() == null ? other.getCreateTime() == null : this.getCreateTime().equals(other.getCreateTime()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getShelfId() == null) ? 0 : getShelfId().hashCode());
        result = prime * result + ((getRowNum() == null) ? 0 : getRowNum().hashCode());
        result = prime * result + ((getColNum() == null) ? 0 : getColNum().hashCode());
        result = prime * result + ((getSlotCode() == null) ? 0 : getSlotCode().hashCode());
        result = prime * result + ((getSkuId() == null) ? 0 : getSkuId().hashCode());
        result = prime * result + ((getIsEmpty() == null) ? 0 : getIsEmpty().hashCode());
        result = prime * result + ((getStatus() == null) ? 0 : getStatus().hashCode());
        result = prime * result + ((getCreateTime() == null) ? 0 : getCreateTime().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", shelfId=").append(shelfId);
        sb.append(", rowNum=").append(rowNum);
        sb.append(", colNum=").append(colNum);
        sb.append(", slotCode=").append(slotCode);
        sb.append(", skuId=").append(skuId);
        sb.append(", isEmpty=").append(isEmpty);
        sb.append(", status=").append(status);
        sb.append(", createTime=").append(createTime);
        sb.append("]");
        return sb.toString();
    }
}