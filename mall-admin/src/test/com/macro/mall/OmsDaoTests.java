package com.macro.mall;


import cn.hutool.json.JSONUtil;
import com.macro.mall.dao.OmsOrderDao;
import com.macro.mall.dao.OmsOrderOperateHistoryDao;
import com.macro.mall.dao.OmsOrderReturnApplyDao;
import com.macro.mall.dto.OmsOrderDeliveryParam;
import com.macro.mall.dto.OmsOrderDetail;
import com.macro.mall.dto.OmsOrderQueryParam;
import com.macro.mall.dto.OmsOrderReturnApplyResult;
import com.macro.mall.dto.OmsReturnApplyQueryParam;
import com.macro.mall.model.OmsOrder;
import com.macro.mall.model.OmsOrderOperateHistory;
import com.macro.mall.model.OmsOrderReturnApply;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class OmsDaoTests {
    @Autowired
    private OmsOrderDao orderDao;
    @Autowired
    private OmsOrderOperateHistoryDao orderOperateHistoryDao;
    @Autowired
    private OmsOrderReturnApplyDao orderReturnApplyDao;
    private static final Logger LOGGER = LoggerFactory.getLogger(OmsDaoTests.class);

    @Test
    public void testOrderGetListAll() {
        OmsOrderQueryParam queryParam = new OmsOrderQueryParam();
        List<OmsOrder> orderList = orderDao.getList(queryParam);
        assertNotNull(orderList);
        LOGGER.info("全部订单数量: {}", orderList.size());
    }

    @Test
    public void testOrderGetListByOrderSn() {
        OmsOrderQueryParam queryParam = new OmsOrderQueryParam();
        queryParam.setOrderSn("202300000001");
        List<OmsOrder> orderList = orderDao.getList(queryParam);
        assertNotNull(orderList);
        LOGGER.info("按订单编号查询结果数量: {}", orderList.size());
    }

    @Test
    public void testOrderGetListByStatus() {
        OmsOrderQueryParam queryParam = new OmsOrderQueryParam();
        queryParam.setStatus(0);
        List<OmsOrder> orderList = orderDao.getList(queryParam);
        assertNotNull(orderList);
        LOGGER.info("待付款订单数量: {}", orderList.size());
    }

    @Test
    public void testOrderGetListBySourceType() {
        OmsOrderQueryParam queryParam = new OmsOrderQueryParam();
        queryParam.setSourceType(1);
        List<OmsOrder> orderList = orderDao.getList(queryParam);
        assertNotNull(orderList);
        LOGGER.info("PC端订单数量: {}", orderList.size());
    }

    @Test
    public void testOrderGetListByOrderType() {
        OmsOrderQueryParam queryParam = new OmsOrderQueryParam();
        queryParam.setOrderType(1);
        List<OmsOrder> orderList = orderDao.getList(queryParam);
        assertNotNull(orderList);
        LOGGER.info("秒杀订单数量: {}", orderList.size());
    }

    @Test
    public void testOrderGetListByReceiverKeyword() {
        OmsOrderQueryParam queryParam = new OmsOrderQueryParam();
        queryParam.setReceiverKeyword("test");
        List<OmsOrder> orderList = orderDao.getList(queryParam);
        assertNotNull(orderList);
        LOGGER.info("按收货人关键字查询结果数量: {}", orderList.size());
    }

    @Test
    public void testOrderGetListByCreateTime() {
        OmsOrderQueryParam queryParam = new OmsOrderQueryParam();
        queryParam.setCreateTime("2026-05");
        List<OmsOrder> orderList = orderDao.getList(queryParam);
        assertNotNull(orderList);
        LOGGER.info("按创建时间查询结果数量: {}", orderList.size());
    }

    @Test
    public void testOrderGetListWithCombinedQuery() {
        OmsOrderQueryParam queryParam = new OmsOrderQueryParam();
        queryParam.setStatus(1);
        queryParam.setSourceType(0);
        List<OmsOrder> orderList = orderDao.getList(queryParam);
        assertNotNull(orderList);
        LOGGER.info("组合条件查询结果数量: {}", orderList.size());
    }

    @Test
    @Transactional
    @Rollback
    public void testOrderDelivery() {
        List<OmsOrderDeliveryParam> deliveryParamList = new ArrayList<>();
        OmsOrderDeliveryParam param = new OmsOrderDeliveryParam();
        param.setOrderId(1L);
        param.setDeliverySn("SF1234567890");
        param.setDeliveryCompany("顺丰快递");
        deliveryParamList.add(param);
        int count = orderDao.delivery(deliveryParamList);
        LOGGER.info("批量发货影响行数: {}", count);
        assertTrue(count >= 0);
    }

    @Test
    @Transactional
    @Rollback
    public void testOrderDeliveryBatch() {
        List<OmsOrderDeliveryParam> deliveryParamList = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            OmsOrderDeliveryParam param = new OmsOrderDeliveryParam();
            param.setOrderId((long) (i + 1));
            param.setDeliverySn("YT" + System.currentTimeMillis() + i);
            param.setDeliveryCompany("圆通快递");
            deliveryParamList.add(param);
        }
        int count = orderDao.delivery(deliveryParamList);
        LOGGER.info("批量发货影响行数: {}", count);
    }

    @Test
    public void testOrderGetDetail() {
        OmsOrderDetail detail = orderDao.getDetail(1L);
        assertNotNull(detail);
        String json = JSONUtil.parse(detail).toString();
        LOGGER.info(json);
    }

    @Test
    public void testOrderGetDetailWithNullResult() {
        OmsOrderDetail detail = orderDao.getDetail(999999L);
        LOGGER.info("查询不存在的订单详情: {}", detail);
    }

    @Test
    @Transactional
    @Rollback
    public void testOrderOperateHistoryInsertListBatch() {
        List<OmsOrderOperateHistory> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            OmsOrderOperateHistory history = new OmsOrderOperateHistory();
            history.setOrderId(1L);
            history.setOperateMan("操作员" + (i + 1));
            history.setCreateTime(new Date());
            history.setOrderStatus(i);
            history.setNote("备注信息" + (i + 1));
            list.add(history);
        }
        int count = orderOperateHistoryDao.insertList(list);
        assertEquals(3, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testOrderOperateHistoryInsertListSingle() {
        List<OmsOrderOperateHistory> list = new ArrayList<>();
        OmsOrderOperateHistory history = new OmsOrderOperateHistory();
        history.setOrderId(1L);
        history.setOperateMan("系统管理员");
        history.setCreateTime(new Date());
        history.setOrderStatus(0);
        history.setNote("创建订单");
        list.add(history);
        int count = orderOperateHistoryDao.insertList(list);
        assertEquals(1, count);
    }

    @Test
    public void testOrderReturnApplyGetListAll() {
        OmsReturnApplyQueryParam queryParam = new OmsReturnApplyQueryParam();
        List<OmsOrderReturnApply> applyList = orderReturnApplyDao.getList(queryParam);
        assertNotNull(applyList);
        LOGGER.info("退货申请列表数量: {}", applyList.size());
    }

    @Test
    public void testOrderReturnApplyGetListById() {
        OmsReturnApplyQueryParam queryParam = new OmsReturnApplyQueryParam();
        queryParam.setId(1L);
        List<OmsOrderReturnApply> applyList = orderReturnApplyDao.getList(queryParam);
        assertNotNull(applyList);
        LOGGER.info("按ID查询退货申请数量: {}", applyList.size());
    }

    @Test
    public void testOrderReturnApplyGetListByStatus() {
        OmsReturnApplyQueryParam queryParam = new OmsReturnApplyQueryParam();
        queryParam.setStatus(0);
        List<OmsOrderReturnApply> applyList = orderReturnApplyDao.getList(queryParam);
        assertNotNull(applyList);
        LOGGER.info("待处理退货申请数量: {}", applyList.size());
    }

    @Test
    public void testOrderReturnApplyGetListByHandleMan() {
        OmsReturnApplyQueryParam queryParam = new OmsReturnApplyQueryParam();
        queryParam.setHandleMan("admin");
        List<OmsOrderReturnApply> applyList = orderReturnApplyDao.getList(queryParam);
        assertNotNull(applyList);
        LOGGER.info("按处理人查询退货申请数量: {}", applyList.size());
    }

    @Test
    public void testOrderReturnApplyGetListByReceiverKeyword() {
        OmsReturnApplyQueryParam queryParam = new OmsReturnApplyQueryParam();
        queryParam.setReceiverKeyword("test");
        List<OmsOrderReturnApply> applyList = orderReturnApplyDao.getList(queryParam);
        assertNotNull(applyList);
        LOGGER.info("按收货人关键字查询退货申请数量: {}", applyList.size());
    }

    @Test
    public void testOrderReturnApplyGetDetail() {
        OmsOrderReturnApplyResult result = orderReturnApplyDao.getDetail(1L);
        String json = JSONUtil.parse(result).toString();
        LOGGER.info(json);
    }

    @Test
    public void testOrderReturnApplyGetDetailWithNullResult() {
        OmsOrderReturnApplyResult result = orderReturnApplyDao.getDetail(999999L);
        LOGGER.info("查询不存在的退货申请详情: {}", result);
    }
}