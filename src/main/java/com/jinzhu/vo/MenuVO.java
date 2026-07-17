package com.jinzhu.vo;

import lombok.Data;
import java.util.List;

@Data
public class MenuVO {
    private Long id;
    private String path;
    private String name;
    private String icon;
    private String title;
    private MetaVO meta;
    private String component;

    // ✅ 【致命关键】前端只遍历 child，不是 children！！！
    private List<MenuVO> child;
}