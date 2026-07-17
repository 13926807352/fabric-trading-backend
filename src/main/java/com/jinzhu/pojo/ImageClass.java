package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 图片分类实体类
 */
@Data
@TableName("image_class") // 指定数据库表名
public class ImageClass implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 分类ID
     */
    @TableId(type = IdType.AUTO) // 主键自增
    private Long id;

    /**
     * 分类名称
     */
    @TableField("name") // 字段映射（可省略，字段名一致时默认映射）
    private String name;

    /**
     * 排序号
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8") // 接口返回时间格式化
    @TableField(value = "create_time", fill = FieldFill.INSERT) // 插入时自动填充
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE) // 插入/更新时自动填充
    private Date updateTime;

    /**
     * 是否删除（0-未删，1-已删）
     */
    @TableLogic // MyBatis-Plus逻辑删除注解
    @TableField("is_deleted")
    private Integer isDeleted;
}