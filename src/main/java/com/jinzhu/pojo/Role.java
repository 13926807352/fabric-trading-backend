package com.jinzhu.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;

/**
 * 角色实体类
 */
@Data
public class Role {
    /** 角色ID */
    private Long id;
    /** 角色名称 */
    private String name;
    /** 状态 1-启用 0-禁用 */
    private Integer status;
    /** 关联权限规则ID集合（逗号分隔） */
    private String ruleIds;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
}