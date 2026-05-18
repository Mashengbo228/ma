package com.macro.mall;


import cn.hutool.json.JSONUtil;
import com.macro.mall.dao.CmsPrefrenceAreaProductRelationDao;
import com.macro.mall.dao.CmsSubjectProductRelationDao;
import com.macro.mall.dao.SmsCouponDao;
import com.macro.mall.dao.SmsCouponProductCategoryRelationDao;
import com.macro.mall.dao.SmsCouponProductRelationDao;
import com.macro.mall.dao.SmsFlashPromotionProductRelationDao;
import com.macro.mall.dto.SmsCouponParam;
import com.macro.mall.dto.SmsFlashPromotionProduct;
import com.macro.mall.model.CmsPrefrenceAreaProductRelation;
import com.macro.mall.model.CmsSubjectProductRelation;
import com.macro.mall.model.SmsCouponProductCategoryRelation;
import com.macro.mall.model.SmsCouponProductRelation;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class SmsCmsDaoTests {
    @Autowired
    private SmsCouponDao couponDao;
    @Autowired
    private SmsCouponProductRelationDao couponProductRelationDao;
    @Autowired
    private SmsCouponProductCategoryRelationDao couponProductCategoryRelationDao;
    @Autowired
    private SmsFlashPromotionProductRelationDao flashPromotionProductRelationDao;
    @Autowired
    private CmsSubjectProductRelationDao subjectProductRelationDao;
    @Autowired
    private CmsPrefrenceAreaProductRelationDao prefrenceAreaProductRelationDao;
    private static final Logger LOGGER = LoggerFactory.getLogger(SmsCmsDaoTests.class);

    @Test
    public void testCouponGetItem() {
        SmsCouponParam couponParam = couponDao.getItem(1L);
        String json = JSONUtil.parse(couponParam).toString();
        LOGGER.info(json);
    }

    @Test
    public void testCouponGetItemWithNullResult() {
        SmsCouponParam couponParam = couponDao.getItem(999999L);
        LOGGER.info("查询不存在的优惠券详情: {}", couponParam);
    }

    @Test
    @Transactional
    @Rollback
    public void testCouponProductRelationInsertListBatch() {
        List<SmsCouponProductRelation> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            SmsCouponProductRelation relation = new SmsCouponProductRelation();
            relation.setProductId((long) (i + 1));
            relation.setProductName("商品" + (i + 1));
            relation.setProductSn("SN00" + (i + 1));
            relation.setCouponId(1L);
            list.add(relation);
        }
        int count = couponProductRelationDao.insertList(list);
        assertEquals(3, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testCouponProductRelationInsertListSingle() {
        List<SmsCouponProductRelation> list = new ArrayList<>();
        SmsCouponProductRelation relation = new SmsCouponProductRelation();
        relation.setProductId(1L);
        relation.setProductName("测试商品");
        relation.setProductSn("SN-TEST-001");
        relation.setCouponId(1L);
        list.add(relation);
        int count = couponProductRelationDao.insertList(list);
        assertEquals(1, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testCouponProductCategoryRelationInsertListBatch() {
        List<SmsCouponProductCategoryRelation> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            SmsCouponProductCategoryRelation relation = new SmsCouponProductCategoryRelation();
            relation.setProductCategoryId((long) (i + 1));
            relation.setProductCategoryName("分类" + (i + 1));
            relation.setParentCategoryName("父分类" + (i + 1));
            relation.setCouponId(1L);
            list.add(relation);
        }
        int count = couponProductCategoryRelationDao.insertList(list);
        assertEquals(3, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testCouponProductCategoryRelationInsertListSingle() {
        List<SmsCouponProductCategoryRelation> list = new ArrayList<>();
        SmsCouponProductCategoryRelation relation = new SmsCouponProductCategoryRelation();
        relation.setProductCategoryId(1L);
        relation.setProductCategoryName("手机数码");
        relation.setParentCategoryName("电子产品");
        relation.setCouponId(1L);
        list.add(relation);
        int count = couponProductCategoryRelationDao.insertList(list);
        assertEquals(1, count);
    }

    @Test
    public void testFlashPromotionProductRelationGetList() {
        List<SmsFlashPromotionProduct> productList = flashPromotionProductRelationDao.getList(1L, 1L);
        assertNotNull(productList);
        LOGGER.info("限时购商品数量: {}", productList.size());
        if (!productList.isEmpty()) {
            String json = JSONUtil.parse(productList).toString();
            LOGGER.info(json);
        }
    }

    @Test
    public void testFlashPromotionProductRelationGetListWithNoResult() {
        List<SmsFlashPromotionProduct> productList = flashPromotionProductRelationDao.getList(999999L, 999999L);
        assertNotNull(productList);
        assertTrue(productList.isEmpty());
    }

    @Test
    @Transactional
    @Rollback
    public void testSubjectProductRelationInsertListBatch() {
        List<CmsSubjectProductRelation> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            CmsSubjectProductRelation relation = new CmsSubjectProductRelation();
            relation.setSubjectId((long) (i + 1));
            relation.setProductId((long) (i + 1));
            list.add(relation);
        }
        int count = subjectProductRelationDao.insertList(list);
        assertEquals(3, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testSubjectProductRelationInsertListSingle() {
        List<CmsSubjectProductRelation> list = new ArrayList<>();
        CmsSubjectProductRelation relation = new CmsSubjectProductRelation();
        relation.setSubjectId(1L);
        relation.setProductId(1L);
        list.add(relation);
        int count = subjectProductRelationDao.insertList(list);
        assertEquals(1, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testPrefrenceAreaProductRelationInsertListBatch() {
        List<CmsPrefrenceAreaProductRelation> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            CmsPrefrenceAreaProductRelation relation = new CmsPrefrenceAreaProductRelation();
            relation.setPrefrenceAreaId((long) (i + 1));
            relation.setProductId((long) (i + 1));
            list.add(relation);
        }
        int count = prefrenceAreaProductRelationDao.insertList(list);
        assertEquals(3, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testPrefrenceAreaProductRelationInsertListSingle() {
        List<CmsPrefrenceAreaProductRelation> list = new ArrayList<>();
        CmsPrefrenceAreaProductRelation relation = new CmsPrefrenceAreaProductRelation();
        relation.setPrefrenceAreaId(1L);
        relation.setProductId(1L);
        list.add(relation);
        int count = prefrenceAreaProductRelationDao.insertList(list);
        assertEquals(1, count);
    }
}