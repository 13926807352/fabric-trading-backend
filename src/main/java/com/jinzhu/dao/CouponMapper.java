package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Coupon;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 优惠券Mapper接口
 */
public interface CouponMapper extends BaseMapper<Coupon> {
    List<Coupon> selectCouponList(@Param("pageNum") Integer pageNum, @Param("pageSize") Integer pageSize);

    int insertCoupon(Coupon coupon);

    int updateCoupon(Coupon coupon);

    int deleteCoupon(Long id);

    int updateCouponStatus(@Param("id") Long id, @Param("status") Integer status);

    Coupon selectCouponById(Long id);
}
