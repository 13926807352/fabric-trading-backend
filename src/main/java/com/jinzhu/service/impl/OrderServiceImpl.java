package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.OrderMapper;
import com.jinzhu.dao.OrderShipMapper;
import com.jinzhu.dto.RefundOrderDTO;
import com.jinzhu.pojo.Order;
import com.jinzhu.pojo.OrderShip;
import com.jinzhu.service.OrderService;
import org.springframework.util.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderServiceImpl.class);

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private OrderShipMapper orderShipMapper;

    @Override
    public IPage<Order> getOrderList(Long page, Long size, Map<String, Object> params) {
        try {
            String tab = (String) params.get("tab");
            if (StringUtils.hasText(tab)) {
                switch (tab) {
                    case "unpay":
                        params.put("payStatus", 0);
                        break;
                    case "paid":
                        params.put("payStatus", 1);
                        break;
                    case "unship":
                        params.put("shipStatus", 0);
                        break;
                    case "shipped":
                        params.put("shipStatus", 1);
                        break;
                    case "signed":
                        params.put("shipStatus", 2);
                        break;
                }
            }

            Page<Order> pageObj = new Page<>(page, size);

            IPage<Order> orderIPage = orderMapper.selectOrderPage(pageObj, params);

            if (orderIPage == null) {
                Page<Order> emptyPage = new Page<>(page, size);
                emptyPage.setRecords(new ArrayList<>());
                emptyPage.setTotal(0);
                return emptyPage;
            }

            if (orderIPage.getRecords() == null) {
                orderIPage.setRecords(new ArrayList<>());
            }

            return orderIPage;
        } catch (Exception e) {
            log.error("分页查询订单失败", e);
            Page<Order> emptyPage = new Page<>(page, size);
            emptyPage.setRecords(new ArrayList<>());
            emptyPage.setTotal(0);
            return emptyPage;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteOrder(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return false;
        }
        return this.updateBatchById(ids.stream().map(id -> {
            Order order = new Order();
            order.setId(id);
            order.setIsDeleted(1);
            return order;
        }).collect(Collectors.toList()));
    }

    @Override
    public void exportOrder(Map<String, Object> params, HttpServletResponse response) {
        try {
            Page<Order> pageObj = new Page<>(1, Integer.MAX_VALUE);
            IPage<Order> orderIPage = orderMapper.selectOrderPage(pageObj, params);
            List<Order> orderList = orderIPage.getRecords();

            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("订单数据");
            Row headerRow = sheet.createRow(0);
            String[] headers = {"订单ID", "订单编号", "用户ID", "总金额", "支付状态", "发货状态", "退款状态", "创建时间"};
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }
            for (int i = 0; i < orderList.size(); i++) {
                Order order = orderList.get(i);
                Row dataRow = sheet.createRow(i + 1);
                dataRow.createCell(0).setCellValue(order.getId() == null ? "" : String.valueOf(order.getId()));
                dataRow.createCell(1).setCellValue(order.getOrderNo() == null ? "" : order.getOrderNo());
                dataRow.createCell(2).setCellValue(order.getUserId() == null ? "" : String.valueOf(order.getUserId()));
                dataRow.createCell(3).setCellValue(order.getTotalAmount() == null ? "" : order.getTotalAmount().toString());
                dataRow.createCell(4).setCellValue(order.getPayStatus() == 0 ? "未支付" : "已支付");
                dataRow.createCell(5).setCellValue(getShipStatusDesc(order.getShipStatus()));
                dataRow.createCell(6).setCellValue(getRefundStatusDesc(order.getRefundStatus()));
                dataRow.createCell(7).setCellValue(order.getCreateTime() == null ? "" : order.getCreateTime().toString());
            }

            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode("订单数据.xlsx", "UTF-8"));
            response.setCharacterEncoding("UTF-8");
            OutputStream os = response.getOutputStream();
            workbook.write(os);
            os.flush();
            os.close();
            workbook.close();
        } catch (Exception e) {
            log.error("导出订单失败", e);
            throw new RuntimeException("导出订单失败：" + e.getMessage(), e);
        }
    }

    private String getShipStatusDesc(Integer shipStatus) {
        if (shipStatus == null) return "";
        switch (shipStatus) {
            case 0:
                return "未发货";
            case 1:
                return "已发货";
            case 2:
                return "已签收";
            default:
                return "未知";
        }
    }

    private String getRefundStatusDesc(Integer refundStatus) {
        if (refundStatus == null) return "";
        switch (refundStatus) {
            case 0:
                return "未退款";
            case 1:
                return "退款中";
            case 2:
                return "已退款";
            case 3:
                return "退款失败";
            default:
                return "未知";
        }
    }

    @Override
    public OrderShip getShipInfo(Long id) {
        if (id == null) {
            return null;
        }
        LambdaQueryWrapper<OrderShip> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(OrderShip::getOrderId, id);
        return orderShipMapper.selectOne(wrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean refundOrder(Long id, RefundOrderDTO dto) {
        if (id == null || dto == null) {
            throw new RuntimeException("参数不能为空");
        }
        Order order = this.getById(id);
        if (order == null || order.getIsDeleted() == 1) {
            throw new RuntimeException("订单不存在或已删除");
        }
        if (order.getRefundStatus() == 2) {
            throw new RuntimeException("该订单已退款，无需重复处理");
        }
        order.setRefundStatus(1);
        return this.updateById(order);
    }
}
