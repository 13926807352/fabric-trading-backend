package com.jinzhu.vo;

import lombok.Data;

@Data
public class MetaVO {
    // 菜单中文标题（前端优先读取这个）
    private String title;
    // 菜单图标
    private String icon;
    // 新增：是否隐藏菜单
    private Boolean hidden = false;
    // 新增：是否缓存页面
    private Boolean keepAlive = false;
}