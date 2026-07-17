package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Notice;
import com.jinzhu.dao.NoticeMapper;
import com.jinzhu.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoticeServiceImpl implements NoticeService {

    @Autowired
    private NoticeMapper noticeMapper;

    // 默认每页10条
    private static final Integer DEFAULT_PAGE_SIZE = 10;

    @Override
    public List<Notice> getNoticeList(Integer page, Integer pageSize) {
        if (page == null || page < 1) {
            page = 1;
        }
        if (pageSize == null || pageSize < 1) {
            pageSize = DEFAULT_PAGE_SIZE;
        }
        return noticeMapper.selectNoticeList(page, pageSize);
    }

    @Override
    public boolean createNotice(Notice notice) {
        if (notice.getTitle() == null || notice.getTitle().isEmpty()
                || notice.getContent() == null || notice.getContent().isEmpty()) {
            return false;
        }
        if (notice.getStatus() == null) {
            notice.setStatus(1);
        }
        return noticeMapper.insertNotice(notice) > 0;
    }

    @Override
    public boolean updateNotice(Long id, Notice notice) {
        if (id == null || id < 1) {
            return false;
        }
        notice.setId(id);
        return noticeMapper.updateNotice(notice) > 0;
    }

    @Override
    public boolean deleteNotice(Long id) {
        if (id == null || id < 1) {
            return false;
        }
        return noticeMapper.deleteNotice(id) > 0;
    }

    @Override
    public IPage<Notice> page(Page<Notice> pageParam, Object o) {
        return noticeMapper.selectPage(pageParam, null);
    }
}

