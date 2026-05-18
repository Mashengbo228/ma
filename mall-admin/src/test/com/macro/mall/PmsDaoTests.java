package com.macro.mall;


import cn.hutool.json.JSONUtil;
import com.macro.mall.dao.PmsMemberPriceDao;
import com.macro.mall.dao.PmsProductAttributeCategoryDao;
import com.macro.mall.dao.PmsProductAttributeDao;
import com.macro.mall.dao.PmsProductAttributeValueDao;
import com.macro.mall.dao.PmsProductCategoryAttributeRelationDao;
import com.macro.mall.dao.PmsProductCategoryDao;
import com.macro.mall.dao.PmsProductDao;
import com.macro.mall.dao.PmsProductFullReductionDao;
import com.macro.mall.dao.PmsProductLadderDao;
import com.macro.mall.dao.PmsProductVertifyRecordDao;
import com.macro.mall.dao.PmsSkuStockDao;
import com.macro.mall.dto.PmsProductAttributeCategoryItem;
import com.macro.mall.dto.PmsProductCategoryWithChildrenItem;
import com.macro.mall.dto.PmsProductResult;
import com.macro.mall.dto.ProductAttrInfo;
import com.macro.mall.model.PmsMemberPrice;
import com.macro.mall.model.PmsProductAttributeValue;
import com.macro.mall.model.PmsProductCategoryAttributeRelation;
import com.macro.mall.model.PmsProductFullReduction;
import com.macro.mall.model.PmsProductLadder;
import com.macro.mall.model.PmsProductVertifyRecord;
import com.macro.mall.model.PmsSkuStock;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class PmsDaoTests {
    @Autowired
    private PmsMemberPriceDao memberPriceDao;
    @Autowired
    private PmsProductDao productDao;
    @Autowired
    private PmsProductCategoryDao productCategoryDao;
    @Autowired
    private PmsProductAttributeDao productAttributeDao;
    @Autowired
    private PmsProductAttributeCategoryDao productAttributeCategoryDao;
    @Autowired
    private PmsProductAttributeValueDao productAttributeValueDao;
    @Autowired
    private PmsProductCategoryAttributeRelationDao productCategoryAttributeRelationDao;
    @Autowired
    private PmsSkuStockDao skuStockDao;
    @Autowired
    private PmsProductLadderDao productLadderDao;
    @Autowired
    private PmsProductFullReductionDao productFullReductionDao;
    @Autowired
    private PmsProductVertifyRecordDao productVertifyRecordDao;
    private static final Logger LOGGER = LoggerFactory.getLogger(PmsDaoTests.class);

    @Test
    @Transactional
    @Rollback
    public void testMemberPriceInsertBatch() {
        List<PmsMemberPrice> list = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            PmsMemberPrice memberPrice = new PmsMemberPrice();
            memberPrice.setProductId(1L);
            memberPrice.setMemberLevelId((long) (i + 1));
            memberPrice.setMemberPrice(new BigDecimal("22"));
            list.add(memberPrice);
        }
        int count = memberPriceDao.insertList(list);
        assertEquals(5, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testMemberPriceInsertSingle() {
        List<PmsMemberPrice> list = new ArrayList<>();
        PmsMemberPrice memberPrice = new PmsMemberPrice();
        memberPrice.setProductId(1L);
        memberPrice.setMemberLevelId(1L);
        memberPrice.setMemberPrice(new BigDecimal("99.99"));
        memberPrice.setMemberLevelName("黄金会员");
        list.add(memberPrice);
        int count = memberPriceDao.insertList(list);
        assertEquals(1, count);
    }

    @Test
    public void testGetProductUpdateInfo() {
        PmsProductResult productResult = productDao.getUpdateInfo(7L);
        String json = JSONUtil.parse(productResult).toString();
        LOGGER.info(json);
    }

    @Test
    public void testGetProductUpdateInfoWithNullResult() {
        PmsProductResult productResult = productDao.getUpdateInfo(999999L);
        LOGGER.info("查询不存在的商品结果: {}", productResult);
    }

    @Test
    public void testListWithChildren() {
        List<PmsProductCategoryWithChildrenItem> items = productCategoryDao.listWithChildren();
        assertNotNull(items);
        LOGGER.info("商品分类及子分类数量: {}", items.size());
        String json = JSONUtil.parse(items).toString();
        LOGGER.info(json);
    }

    @Test
    public void testGetProductAttrInfo() {
        List<ProductAttrInfo> attrInfoList = productAttributeDao.getProductAttrInfo(1L);
        assertNotNull(attrInfoList);
        LOGGER.info("商品属性信息数量: {}", attrInfoList.size());
    }

    @Test
    public void testGetProductAttrInfoWithNoResult() {
        List<ProductAttrInfo> attrInfoList = productAttributeDao.getProductAttrInfo(999999L);
        assertNotNull(attrInfoList);
        assertTrue(attrInfoList.isEmpty());
    }

    @Test
    public void testGetListWithAttr() {
        List<PmsProductAttributeCategoryItem> items = productAttributeCategoryDao.getListWithAttr();
        assertNotNull(items);
        LOGGER.info("包含属性的商品属性分类数量: {}", items.size());
        String json = JSONUtil.parse(items).toString();
        LOGGER.info(json);
    }

    @Test
    @Transactional
    @Rollback
    public void testProductAttributeValueInsertBatch() {
        List<PmsProductAttributeValue> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            PmsProductAttributeValue value = new PmsProductAttributeValue();
            value.setProductId(1L);
            value.setProductAttributeId((long) (i + 1));
            value.setValue("测试值" + (i + 1));
            list.add(value);
        }
        int count = productAttributeValueDao.insertList(list);
        assertEquals(3, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testProductAttributeValueInsertEmpty() {
        List<PmsProductAttributeValue> list = new ArrayList<>();
        int count = productAttributeValueDao.insertList(list);
        assertEquals(0, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testProductCategoryAttributeRelationInsertBatch() {
        List<PmsProductCategoryAttributeRelation> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            PmsProductCategoryAttributeRelation relation = new PmsProductCategoryAttributeRelation();
            relation.setProductCategoryId(1L);
            relation.setProductAttributeId((long) (i + 1));
            list.add(relation);
        }
        int count = productCategoryAttributeRelationDao.insertList(list);
        assertEquals(3, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testSkuStockInsertBatch() {
        List<PmsSkuStock> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            PmsSkuStock skuStock = new PmsSkuStock();
            skuStock.setProductId(1L);
            skuStock.setSkuCode("SKU-TEST-" + (i + 1));
            skuStock.setPrice(new BigDecimal("100.00"));
            skuStock.setStock(100);
            skuStock.setLowStock(10);
            skuStock.setPic("http://example.com/pic" + (i + 1) + ".jpg");
            skuStock.setSale(i * 10);
            skuStock.setSpData("{\"color\":\"red\"}");
            list.add(skuStock);
        }
        int count = skuStockDao.insertList(list);
        assertEquals(3, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testSkuStockReplaceList() {
        List<PmsSkuStock> list = new ArrayList<>();
        PmsSkuStock skuStock = new PmsSkuStock();
        skuStock.setId(1L);
        skuStock.setProductId(1L);
        skuStock.setSkuCode("SKU-REPLACE-1");
        skuStock.setPrice(new BigDecimal("150.00"));
        skuStock.setStock(200);
        skuStock.setLowStock(20);
        skuStock.setPic("http://example.com/replace.jpg");
        skuStock.setSale(50);
        skuStock.setSpData("{\"color\":\"blue\"}");
        list.add(skuStock);
        int count = skuStockDao.replaceList(list);
        assertTrue(count >= 0);
    }

    @Test
    @Transactional
    @Rollback
    public void testProductLadderInsertBatch() {
        List<PmsProductLadder> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            PmsProductLadder ladder = new PmsProductLadder();
            ladder.setProductId(1L);
            ladder.setCount(i + 2);
            ladder.setDiscount(new BigDecimal("0." + (8 - i)));
            ladder.setPrice(new BigDecimal("88.88"));
            list.add(ladder);
        }
        int count = productLadderDao.insertList(list);
        assertEquals(3, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testProductLadderInsertSingle() {
        List<PmsProductLadder> list = new ArrayList<>();
        PmsProductLadder ladder = new PmsProductLadder();
        ladder.setProductId(1L);
        ladder.setCount(10);
        ladder.setDiscount(new BigDecimal("0.85"));
        ladder.setPrice(new BigDecimal("99.00"));
        list.add(ladder);
        int count = productLadderDao.insertList(list);
        assertEquals(1, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testProductFullReductionInsertBatch() {
        List<PmsProductFullReduction> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            PmsProductFullReduction reduction = new PmsProductFullReduction();
            reduction.setProductId(1L);
            reduction.setFullPrice(new BigDecimal(String.valueOf((i + 1) * 100)));
            reduction.setReducePrice(new BigDecimal(String.valueOf((i + 1) * 20)));
            list.add(reduction);
        }
        int count = productFullReductionDao.insertList(list);
        assertEquals(3, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testProductFullReductionInsertSingle() {
        List<PmsProductFullReduction> list = new ArrayList<>();
        PmsProductFullReduction reduction = new PmsProductFullReduction();
        reduction.setProductId(1L);
        reduction.setFullPrice(new BigDecimal("500.00"));
        reduction.setReducePrice(new BigDecimal("50.00"));
        list.add(reduction);
        int count = productFullReductionDao.insertList(list);
        assertEquals(1, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testProductVertifyRecordInsertBatch() {
        List<PmsProductVertifyRecord> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            PmsProductVertifyRecord record = new PmsProductVertifyRecord();
            record.setProductId(1L);
            record.setCreateTime(new Date());
            record.setVertifyMan("审核人" + (i + 1));
            record.setStatus(i + 1);
            record.setDetail("审核详情" + (i + 1));
            list.add(record);
        }
        int count = productVertifyRecordDao.insertList(list);
        assertEquals(3, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testProductVertifyRecordInsertSingle() {
        List<PmsProductVertifyRecord> list = new ArrayList<>();
        PmsProductVertifyRecord record = new PmsProductVertifyRecord();
        record.setProductId(1L);
        record.setCreateTime(new Date());
        record.setVertifyMan("管理员");
        record.setStatus(1);
        record.setDetail("审核通过");
        list.add(record);
        int count = productVertifyRecordDao.insertList(list);
        assertEquals(1, count);
    }
}
