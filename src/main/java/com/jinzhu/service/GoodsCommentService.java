package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.GoodsComment;

import java.util.Map;

/**
 * 商品评论Service接口
 */
public interface GoodsCommentService extends IService<GoodsComment> {

    /**
     * 分页查询商品评论列表
     * @param pageNum 页码
     * @param params 筛选参数
     * @return 分页结果
     */
    IPage<GoodsComment> getCommentList(Integer pageNum, Map<String, Object> params);

    /**
     * 更新评论状态
     * @param id 评论ID
     * @param status 状态
     * @return 是否成功
     */
    boolean updateCommentStatus(Long id, Integer status);

    /**
     * 审核商品评论
     * @param id 评论ID
     * @param data 审核数据（含审核备注、状态等）
     * @return 是否成功
     */
    boolean reviewComment(Long id, Map<String, Object> data);
}