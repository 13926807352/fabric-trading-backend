package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("goods_banner")
public class GoodsBanner {
    @TableId(type = IdType.AUTO)
    private Long id; // 轮播图ID
    private Long goodsId; // 商品ID
    private String imgUrl; // 轮播图地址
    private Integer sort; // 排序
    private LocalDateTime createTime; // 创建时间
}