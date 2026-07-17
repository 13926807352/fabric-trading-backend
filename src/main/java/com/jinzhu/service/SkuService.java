package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.Sku;

public interface SkuService extends IService<Sku> {
    /**
     * 分页查询规格列表（兼容Page对象入参）
     * @param page 分页对象（包含页码、每页条数）
     * @return 分页结果
     */
    IPage<Sku> getSkuList(Page<Sku> page);

    /**
     * 批量删除规格
     * @param ids 规格ID集合
     * @return 是否成功
     */
    boolean deleteBatch(Long[] ids);

    /**
     * 更新规格状态
     * @param id 规格ID
     * @param status 状态（1-启用，0-禁用）
     * @return 是否成功
     */
    boolean updateSkuStatus(Long id, Integer status);

    // 新增：根据商品ID删除SKU
    void removeByGoodsId(Long goodsId);
}