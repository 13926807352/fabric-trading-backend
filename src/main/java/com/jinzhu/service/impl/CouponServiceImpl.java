package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.dao.CouponMapper;
import com.jinzhu.pojo.Coupon;
import com.jinzhu.service.CouponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Map;

/**
 * 优惠券Service实现类
 */
@Service
public class CouponServiceImpl implements CouponService {

    @Autowired
    private CouponMapper couponMapper;

    // 每页默认条数
    private static final Integer PAGE_SIZE = 10;

    @Override
    public List<Coupon> getCouponList(Integer page) {
        // 前端page从1开始，转换为偏移量：(page-1)*PAGE_SIZE
        Integer pageNum = (page - 1) * PAGE_SIZE;
        return couponMapper.selectCouponList(pageNum, PAGE_SIZE);
    }

    @Override
    public boolean createCoupon(Coupon coupon) {
        // 默认启用状态
        if (ObjectUtils.isEmpty(coupon.getStatus())) {
            coupon.setStatus(1);
        }
        int rows = couponMapper.insertCoupon(coupon);
        return rows > 0;
    }

    @Override
    public boolean updateCoupon(Long id, Coupon coupon) {
        // 校验ID一致性
        coupon.setId(id);
        int rows = couponMapper.updateCoupon(coupon);
        return rows > 0;
    }

    @Override
    public boolean deleteCoupon(Long id) {
        int rows = couponMapper.deleteCoupon(id);
        return rows > 0;
    }

    @Override
    public boolean updateCouponStatus(Long id, Integer status) {
        if (id == null || id < 1 || status == null) {
            return false;
        }
        return couponMapper.updateCouponStatus(id, status) > 0;
    }

    @Override
    public IPage<Coupon> getCouponListPage(Page<Coupon> page, Map<String, Object> params) {
        return couponMapper.selectPage(page, null);
    }
}