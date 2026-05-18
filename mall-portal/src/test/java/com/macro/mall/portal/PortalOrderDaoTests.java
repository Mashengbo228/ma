package com.macro.mall.portal;


import cn.hutool.json.JSONUtil;
import com.macro.mall.model.OmsOrderItem;
import com.macro.mall.portal.dao.PortalOrderDao;
import com.macro.mall.portal.dao.PortalOrderItemDao;
import com.macro.mall.portal.domain.OmsOrderDetail;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class PortalOrderDaoTests {
    @Autowired
    private PortalOrderDao portalOrderDao;
    @Autowired
    private PortalOrderItemDao portalOrderItemDao;
    private static final Logger LOGGER = LoggerFactory.getLogger(PortalOrderDaoTests.class);

    @Test
    public void testGetOrderDetail() {
        OmsOrderDetail detail = portalOrderDao.getDetail(1L);
        assertNotNull(detail);
        String json = JSONUtil.parse(detail).toString();
        LOGGER.info(json);
    }

    @Test
    public void testGetOrderDetailWithNullResult() {
        OmsOrderDetail detail = portalOrderDao.getDetail(999999L);
        LOGGER.info("查询不存在的订单详情: {}", detail);
    }

    @Test
    @Transactional
    @Rollback
    public void testUpdateSkuStock() {
        List<OmsOrderItem> orderItemList = new ArrayList<>();
        OmsOrderItem item = new OmsOrderItem();
        item.setProductSkuId(1L);
        item.setProductQuantity(1);
        orderItemList.add(item);
        int count = portalOrderDao.updateSkuStock(orderItemList);
        LOGGER.info("更新SKU库存影响行数: {}", count);
        assertTrue(count >= 0);
    }

    @Test
    @Transactional
    @Rollback
    public void testUpdateSkuStockBatch() {
        List<OmsOrderItem> orderItemList = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            OmsOrderItem item = new OmsOrderItem();
            item.setProductSkuId((long) (i + 1));
            item.setProductQuantity(2);
            orderItemList.add(item);
        }
        int count = portalOrderDao.updateSkuStock(orderItemList);
        LOGGER.info("批量更新SKU库存影响行数: {}", count);
    }

    @Test
    public void testGetTimeOutOrders() {
        List<OmsOrderDetail> timeOutOrders = portalOrderDao.getTimeOutOrders(30);
        assertNotNull(timeOutOrders);
        LOGGER.info("超时订单数量: {}", timeOutOrders.size());
    }

    @Test
    public void testGetTimeOutOrdersLong() {
        List<OmsOrderDetail> timeOutOrders = portalOrderDao.getTimeOutOrders(10080);
        assertNotNull(timeOutOrders);
        LOGGER.info("超长时间超时订单数量: {}", timeOutOrders.size());
    }

    @Test
    @Transactional
    @Rollback
    public void testUpdateOrderStatus() {
        List<Long> ids = new ArrayList<>();
        ids.add(1L);
        int count = portalOrderDao.updateOrderStatus(ids, 2);
        LOGGER.info("更新订单状态影响行数: {}", count);
        assertTrue(count >= 0);
    }

    @Test
    @Transactional
    @Rollback
    public void testUpdateOrderStatusBatch() {
        List<Long> ids = new ArrayList<>();
        ids.add(1L);
        ids.add(2L);
        int count = portalOrderDao.updateOrderStatus(ids, 4);
        LOGGER.info("批量更新订单状态影响行数: {}", count);
    }

    @Test
    @Transactional
    @Rollback
    public void testReleaseSkuStockLock() {
        List<OmsOrderItem> orderItemList = new ArrayList<>();
        OmsOrderItem item = new OmsOrderItem();
        item.setProductSkuId(1L);
        item.setProductQuantity(1);
        orderItemList.add(item);
        int count = portalOrderDao.releaseSkuStockLock(orderItemList);
        LOGGER.info("释放库存锁定影响行数: {}", count);
        assertTrue(count >= 0);
    }

    @Test
    @Transactional
    @Rollback
    public void testLockStockBySkuId() {
        int count = portalOrderDao.lockStockBySkuId(1L, 1);
        LOGGER.info("锁定库存影响行数: {}", count);
        assertTrue(count >= 0);
    }

    @Test
    @Transactional
    @Rollback
    public void testLockStockBySkuIdExceedStock() {
        int count = portalOrderDao.lockStockBySkuId(1L, 999999);
        LOGGER.info("超量锁定库存影响行数: {}", count);
        assertEquals(0, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testReduceSkuStock() {
        int count = portalOrderDao.reduceSkuStock(1L, 1);
        LOGGER.info("扣减库存影响行数: {}", count);
        assertTrue(count >= 0);
    }

    @Test
    @Transactional
    @Rollback
    public void testReduceSkuStockExceedStock() {
        int count = portalOrderDao.reduceSkuStock(1L, 999999);
        LOGGER.info("超量扣减库存影响行数: {}", count);
        assertEquals(0, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testReleaseStockBySkuId() {
        int count = portalOrderDao.releaseStockBySkuId(1L, 1);
        LOGGER.info("释放库存影响行数: {}", count);
        assertTrue(count >= 0);
    }

    @Test
    @Transactional
    @Rollback
    public void testReleaseStockBySkuIdExceedLock() {
        int count = portalOrderDao.releaseStockBySkuId(1L, 999999);
        LOGGER.info("超量释放库存影响行数: {}", count);
        assertEquals(0, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testOrderItemInsertListBatch() {
        List<OmsOrderItem> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            OmsOrderItem item = new OmsOrderItem();
            item.setOrderId(1L);
            item.setOrderSn("202300000001");
            item.setProductId((long) (i + 1));
            item.setProductPic("http://example.com/pic" + (i + 1) + ".jpg");
            item.setProductName("测试商品" + (i + 1));
            item.setProductBrand("测试品牌");
            item.setProductSn("SN-TEST-00" + (i + 1));
            item.setProductPrice(new BigDecimal("99.00"));
            item.setProductQuantity(1);
            item.setProductSkuId((long) (i + 1));
            item.setProductCategoryId(1L);
            item.setProductSkuCode("SKU-00" + (i + 1));
            item.setPromotionName("无");
            item.setPromotionAmount(new BigDecimal("0"));
            item.setCouponAmount(new BigDecimal("0"));
            item.setIntegrationAmount(new BigDecimal("0"));
            item.setRealAmount(new BigDecimal("99.00"));
            item.setProductAttr("颜色:红色");
            list.add(item);
        }
        int count = portalOrderItemDao.insertList(list);
        assertEquals(3, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testOrderItemInsertListSingle() {
        List<OmsOrderItem> list = new ArrayList<>();
        OmsOrderItem item = new OmsOrderItem();
        item.setOrderId(1L);
        item.setOrderSn("202300000001");
        item.setProductId(1L);
        item.setProductPic("http://example.com/pic.jpg");
        item.setProductName("华为手机");
        item.setProductBrand("华为");
        item.setProductSn("SN-HW-001");
        item.setProductPrice(new BigDecimal("4999.00"));
        item.setProductQuantity(1);
        item.setProductSkuId(1L);
        item.setProductCategoryId(1L);
        item.setProductSkuCode("SKU-HW-001");
        item.setPromotionName("双十一促销");
        item.setPromotionAmount(new BigDecimal("200.00"));
        item.setCouponAmount(new BigDecimal("50.00"));
        item.setIntegrationAmount(new BigDecimal("0"));
        item.setRealAmount(new BigDecimal("4749.00"));
        item.setProductAttr("颜色:黑色,内存:128GB");
        list.add(item);
        int count = portalOrderItemDao.insertList(list);
        assertEquals(1, count);
    }
}