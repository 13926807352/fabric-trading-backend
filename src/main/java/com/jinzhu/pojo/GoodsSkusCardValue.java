package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("goods_skus_card_value")
public class GoodsSkusCardValue {
    @TableId(type = IdType.AUTO)
    private Long id; // 规格值ID
    private Long cardId; // 规格卡ID
    private String value; // 规格值
    private Integer sort; // 排序
    private LocalDateTime createTime; // 创建时间
}