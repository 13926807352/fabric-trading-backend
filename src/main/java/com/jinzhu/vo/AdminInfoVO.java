package com.jinzhu.vo;

import lombok.Data;
import java.util.List;

@Data
public class AdminInfoVO {
    // 前端状态码（固定200表示成功）
    private Integer code = 200;
    private Long id;
    private String username;
    private String role;
    private String avatar;
    // 核心：前端权限菜单列表
    private List<MenuVO> menus;

    // 扩展字段（不影响前端渲染）
    private Integer status;
    private String phone;
    private String email;
    private java.time.LocalDateTime lastLoginTime;
    private java.time.LocalDateTime createTime;
}