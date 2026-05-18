package com.macro.mall.portal;


import cn.hutool.json.JSONUtil;
import com.macro.mall.model.SmsCoupon;
import com.macro.mall.portal.dao.PortalProductDao;
import com.macro.mall.portal.dao.SmsCouponHistoryDao;
import com.macro.mall.portal.domain.CartProduct;
import com.macro.mall.portal.domain.PromotionProduct;
import com.macro.mall.portal.domain.SmsCouponHistoryDetail;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class PortalProductDaoTests {
    @Autowired
    private PortalProductDao portalProductDao;
    @Autowired
    private SmsCouponHistoryDao couponHistoryDao;
    private static final Logger LOGGER = LoggerFactory.getLogger(PortalProductDaoTests.class);

    @Test
    public void testGetCartProduct() {
        CartProduct cartProduct = portalProductDao.getCartProduct(26L);
        assertNotNull(cartProduct);
        String json = JSONUtil.parse(cartProduct).toString();
        LOGGER.info(json);
    }

    @Test
    public void testGetCartProductWithNullResult() {
        CartProduct cartProduct = portalProductDao.getCartProduct(999999L);
        LOGGER.info("查询不存在的购物车商品: {}", cartProduct);
    }

    @Test
    public void testGetPromotionProductList() {
        List<Long> ids = new ArrayList<>();
        ids.add(26L);
        ids.add(27L);
        ids.add(28L);
        ids.add(29L);
        List<PromotionProduct> promotionProductList = portalProductDao.getPromotionProductList(ids);
        assertEquals(4, promotionProductList.size());
        String json = JSONUtil.parse(promotionProductList).toString();
        LOGGER.info(json);
    }

    @Test
    public void testGetPromotionProductListSingle() {
        List<Long> ids = new ArrayList<>();
        ids.add(26L);
        List<PromotionProduct> promotionProductList = portalProductDao.getPromotionProductList(ids);
        assertEquals(1, promotionProductList.size());
    }

    @Test
    public void testGetPromotionProductListWithNoResult() {
        List<Long> ids = new ArrayList<>();
        ids.add(999999L);
        List<PromotionProduct> promotionProductList = portalProductDao.getPromotionProductList(ids);
        assertTrue(promotionProductList.isEmpty());
    }

    @Test
    public void testGetAvailableCouponList() {
        List<SmsCoupon> couponList = portalProductDao.getAvailableCouponList(26L, 1L);
        assertNotNull(couponList);
        LOGGER.info("可用优惠券数量: {}", couponList.size());
        if (!couponList.isEmpty()) {
            String json = JSONUtil.parse(couponList).toString();
            LOGGER.info(json);
        }
    }

    @Test
    public void testGetAvailableCouponListByCategoryOnly() {
        List<SmsCoupon> couponList = portalProductDao.getAvailableCouponList(999999L, 1L);
        assertNotNull(couponList);
        LOGGER.info("按分类可用优惠券数量: {}", couponList.size());
    }

    @Test
    public void testGetCouponHistoryDetailList() {
        List<SmsCouponHistoryDetail> detailList = couponHistoryDao.getDetailList(1L);
        assertNotNull(detailList);
        LOGGER.info("会员优惠券详情数量: {}", detailList.size());
        if (!detailList.isEmpty()) {
            String json = JSONUtil.parse(detailList).toString();
            LOGGER.info(json);
        }
    }

    @Test
    public void testGetCouponHistoryDetailListWithNoResult() {
        List<SmsCouponHistoryDetail> detailList = couponHistoryDao.getDetailList(999999L);
        assertNotNull(detailList);
        assertTrue(detailList.isEmpty());
    }

    @Test
    public void testGetCouponList() {
        List<SmsCoupon> couponList = couponHistoryDao.getCouponList(1L, 0);
        assertNotNull(couponList);
        LOGGER.info("未使用优惠券数量: {}", couponList.size());
    }

    @Test
    public void testGetCouponListUsed() {
        List<SmsCoupon> couponList = couponHistoryDao.getCouponList(1L, 1);
        assertNotNull(couponList);
        LOGGER.info("已使用优惠券数量: {}", couponList.size());
    }

    @Test
    public void testGetCouponListExpired() {
        List<SmsCoupon> couponList = couponHistoryDao.getCouponList(1L, 2);
        assertNotNull(couponList);
        LOGGER.info("已过期优惠券数量: {}", couponList.size());
    }

    @Test
    public void testGetCouponListWithNoResult() {
        List<SmsCoupon> couponList = couponHistoryDao.getCouponList(999999L, 0);
        assertNotNull(couponList);
        assertTrue(couponList.isEmpty());
    }
}