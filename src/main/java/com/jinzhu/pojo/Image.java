package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 图片实体类
 */
@Data
@TableName("image")
public class Image implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 图片ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 所属分类ID
     */
    @TableField("class_id")
    private Long classId;

    /**
     * 图片名称
     */
    @TableField("name")
    private String name;

    /**
     * 图片URL
     */
    @TableField("url")
    private String url;

    /**
     * 图片大小（字节）
     */
    @TableField("size")
    private Long size;

    /**
     * 文件类型
     */
    @TableField("file_type")
    private String fileType;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
}