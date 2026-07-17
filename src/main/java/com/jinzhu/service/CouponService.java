package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Coupon;
import java.util.List;
import java.util.Map;

/**
 * 优惠券Service接口
 */
public interface CouponService {
    /**
     * 分页查询优惠券列表
     * @param page 页码（前端传入的page，转换为偏移量：(page-1)*10）
     * @return 优惠券列表
     */
    List<Coupon> getCouponList(Integer page);

    /**
     * 创建优惠券
     * @param coupon 优惠券实体
     * @return 是否创建成功
     */
    boolean createCoupon(Coupon coupon);

    /**
     * 更新优惠券
     * @param id 优惠券ID
     * @param coupon 优惠券实体
     * @return 是否更新成功
     */
    boolean updateCoupon(Long id, Coupon coupon);

    /**
     * 删除优惠券
     * @param id 优惠券ID
     * @return 是否删除成功
     */
    boolean deleteCoupon(Long id);

    /**
     * 更新优惠券状态
     * @param id 优惠券ID
     * @param status 状态（0-禁用 1-启用）
     * @return 是否更新成功
     */
    boolean updateCouponStatus(Long id, Integer status);

    IPage<Coupon> getCouponListPage(Page<Coupon> pageParam, Map<String, Object> params);
}
