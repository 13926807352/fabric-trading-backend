package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("goods_skus_card")
public class GoodsSkusCard {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long goodsId;

    private String name;

    private Integer sort;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private List<GoodsSkusCardValue> goodsSkusCardValue;
}
