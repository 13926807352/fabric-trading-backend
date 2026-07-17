package com.jinzhu.pojo;

import lombok.Data;
import java.util.Date;

/**
 * 用户等级实体类
 */
@Data
public class UserLevel {
    /** 等级ID */
    private Long id;
    /** 等级名称 */
    private String name;
    /** 状态：1-启用，0-禁用 */
    private Integer status;
    /** 关联规则ID集合（逗号分隔） */
    private String rules;
    /** 创建时间 */
    private Date createTime;
    /** 更新时间 */
    private Date updateTime;
}