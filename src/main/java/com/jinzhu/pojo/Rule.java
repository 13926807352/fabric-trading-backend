package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
@TableName("rule")
public class Rule {
    /**
     * 规则ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 父规则ID
     */
    private Long ruleId;

    /**
     * 名称
     */
    private String name;

    /**
     * 菜单/规则 1-菜单 0-规则
     */
    private Integer menu;

    /**
     * 图标
     */
    private String icon;

    /**
     * 前端路由
     */
    private String frontpath;

        /**
     * 后端规则
     */
    @TableField(value = "`condition`")
    private String condition;

    /**
     * 请求方式
     */
    @TableField(value = "`method`")
    private String method;

    /**
     * 状态 1-启用 0-禁用
     */
    private Integer status;

    /**
     * 排序
     */
    @TableField(value = "`order`")
    private Integer order;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
}
