package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Notice;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NoticeMapper extends BaseMapper<Notice> {
    List<Notice> selectNoticeList(@Param("page") Integer page, @Param("pageSize") Integer pageSize);

    int insertNotice(Notice notice);

    int updateNotice(Notice notice);

    int deleteNotice(@Param("id") Long id);
}
