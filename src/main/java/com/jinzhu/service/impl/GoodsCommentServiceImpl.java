package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.pojo.GoodsComment;
import com.jinzhu.dao.GoodsCommentMapper;
import com.jinzhu.service.GoodsCommentService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Map;

/**
 * 商品评论Service实现类
 */
@Service
public class GoodsCommentServiceImpl extends ServiceImpl<GoodsCommentMapper, GoodsComment>
        implements GoodsCommentService {

    @Override
    public IPage<GoodsComment> getCommentList(Integer pageNum, Map<String, Object> params) {
        // 构建分页对象（默认每页10条）
        Page<GoodsComment> page = new Page<>(pageNum, 10);

        // 构建筛选条件
        GoodsComment comment = new GoodsComment();
        if (params.containsKey("goodsId") && StringUtils.hasText(params.get("goodsId").toString())) {
            comment.setGoodsId(Long.valueOf(params.get("goodsId").toString()));
        }
        if (params.containsKey("status") && StringUtils.hasText(params.get("status").toString())) {
            comment.setStatus(Integer.valueOf(params.get("status").toString()));
        }
        if (params.containsKey("userId") && StringUtils.hasText(params.get("userId").toString())) {
            comment.setUserId(Long.valueOf(params.get("userId").toString()));
        }

        return baseMapper.selectCommentPage(page, comment);
    }

    @Override
    public boolean updateCommentStatus(Long id, Integer status) {
        GoodsComment comment = new GoodsComment();
        comment.setId(id);
        comment.setStatus(status);
        return this.updateById(comment);
    }

    @Override
    public boolean reviewComment(Long id, Map<String, Object> data) {
        GoodsComment comment = new GoodsComment();
        comment.setId(id);

        // 设置审核状态
        if (data.containsKey("status")) {
            comment.setStatus(Integer.valueOf(data.get("status").toString()));
        }
        // 设置审核备注
        if (data.containsKey("reviewContent")) {
            comment.setReviewContent(data.get("reviewContent").toString());
        }

        return this.updateById(comment);
    }
}