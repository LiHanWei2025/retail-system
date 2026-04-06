package com.xinxuan.retail.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 货架表
 * @TableName shelf
 */
@TableName(value ="shelf")
@Data
public class Shelf {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 货架名称
     */
    private String name;

    /**
     * 所在区域（A区/冷冻区）
     */
    private String area;

    /**
     * 1普通货架 2冷藏柜 3冷冻柜
     */
    private Integer type;

    /**
     * 层数
     */
    private Integer rows;

    /**
     * 列数
     */
    private Integer cols;

    /**
     * 平面图X坐标
     */
    private BigDecimal positionX;

    /**
     * 平面图Y坐标
     */
    private BigDecimal positionY;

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
        Shelf other = (Shelf) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getName() == null ? other.getName() == null : this.getName().equals(other.getName()))
            && (this.getArea() == null ? other.getArea() == null : this.getArea().equals(other.getArea()))
            && (this.getType() == null ? other.getType() == null : this.getType().equals(other.getType()))
            && (this.getRows() == null ? other.getRows() == null : this.getRows().equals(other.getRows()))
            && (this.getCols() == null ? other.getCols() == null : this.getCols().equals(other.getCols()))
            && (this.getPositionX() == null ? other.getPositionX() == null : this.getPositionX().equals(other.getPositionX()))
            && (this.getPositionY() == null ? other.getPositionY() == null : this.getPositionY().equals(other.getPositionY()))
            && (this.getCreateTime() == null ? other.getCreateTime() == null : this.getCreateTime().equals(other.getCreateTime()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getName() == null) ? 0 : getName().hashCode());
        result = prime * result + ((getArea() == null) ? 0 : getArea().hashCode());
        result = prime * result + ((getType() == null) ? 0 : getType().hashCode());
        result = prime * result + ((getRows() == null) ? 0 : getRows().hashCode());
        result = prime * result + ((getCols() == null) ? 0 : getCols().hashCode());
        result = prime * result + ((getPositionX() == null) ? 0 : getPositionX().hashCode());
        result = prime * result + ((getPositionY() == null) ? 0 : getPositionY().hashCode());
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
        sb.append(", name=").append(name);
        sb.append(", area=").append(area);
        sb.append(", type=").append(type);
        sb.append(", rows=").append(rows);
        sb.append(", cols=").append(cols);
        sb.append(", positionX=").append(positionX);
        sb.append(", positionY=").append(positionY);
        sb.append(", createTime=").append(createTime);
        sb.append("]");
        return sb.toString();
    }
}