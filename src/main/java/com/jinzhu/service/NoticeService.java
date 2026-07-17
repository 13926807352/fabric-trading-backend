package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Notice;

import java.util.List;

public interface NoticeService {
    /**
     * 分页查询通知列表
     * @param page 页码
     * @param pageSize 每页条数（默认10）
     * @return 通知列表
     */
    List<Notice> getNoticeList(Integer page, Integer pageSize);

    /**
     * 创建通知
     * @param notice 通知实体
     * @return 是否成功
     */
    boolean createNotice(Notice notice);

    /**
     * 更新通知
     * @param id 通知ID
     * @param notice 通知实体
     * @return 是否成功
     */
    boolean updateNotice(Long id, Notice notice);

    /**
     * 删除通知
     * @param id 通知ID
     * @return 是否成功
     */
    boolean deleteNotice(Long id);

    IPage<Notice> page(Page<Notice> pageParam, Object o);
}