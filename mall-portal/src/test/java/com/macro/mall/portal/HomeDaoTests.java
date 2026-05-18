package com.macro.mall.portal;


import cn.hutool.json.JSONUtil;
import com.macro.mall.model.CmsSubject;
import com.macro.mall.model.PmsBrand;
import com.macro.mall.model.PmsProduct;
import com.macro.mall.portal.dao.HomeDao;
import com.macro.mall.portal.domain.FlashPromotionProduct;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class HomeDaoTests {
    @Autowired
    private HomeDao homeDao;
    private static final Logger LOGGER = LoggerFactory.getLogger(HomeDaoTests.class);

    @Test
    public void testGetRecommendBrandList() {
        List<PmsBrand> brandList = homeDao.getRecommendBrandList(0, 10);
        assertNotNull(brandList);
        LOGGER.info("推荐品牌数量: {}", brandList.size());
    }

    @Test
    public void testGetRecommendBrandListWithOffset() {
        List<PmsBrand> brandList = homeDao.getRecommendBrandList(0, 5);
        assertNotNull(brandList);
        assertTrue(brandList.size() <= 5);
        LOGGER.info("前5个推荐品牌数量: {}", brandList.size());
    }

    @Test
    public void testGetRecommendBrandListWithPagination() {
        List<PmsBrand> brandList = homeDao.getRecommendBrandList(5, 5);
        assertNotNull(brandList);
        LOGGER.info("分页推荐品牌数量: {}", brandList.size());
    }

    @Test
    public void testGetFlashProductList() {
        List<FlashPromotionProduct> flashProductList = homeDao.getFlashProductList(1L, 1L);
        assertNotNull(flashProductList);
        LOGGER.info("秒杀商品数量: {}", flashProductList.size());
        if (!flashProductList.isEmpty()) {
            String json = JSONUtil.parse(flashProductList).toString();
            LOGGER.info(json);
        }
    }

    @Test
    public void testGetFlashProductListWithNoResult() {
        List<FlashPromotionProduct> flashProductList = homeDao.getFlashProductList(999999L, 999999L);
        assertNotNull(flashProductList);
        assertTrue(flashProductList.isEmpty());
    }

    @Test
    public void testGetNewProductList() {
        List<PmsProduct> newProductList = homeDao.getNewProductList(0, 10);
        assertNotNull(newProductList);
        LOGGER.info("新品推荐数量: {}", newProductList.size());
    }

    @Test
    public void testGetNewProductListWithPagination() {
        List<PmsProduct> newProductList = homeDao.getNewProductList(0, 5);
        assertNotNull(newProductList);
        assertTrue(newProductList.size() <= 5);
        LOGGER.info("前5个新品推荐数量: {}", newProductList.size());
    }

    @Test
    public void testGetNewProductListWithOffset() {
        List<PmsProduct> newProductList = homeDao.getNewProductList(5, 5);
        assertNotNull(newProductList);
        LOGGER.info("分页新品推荐数量: {}", newProductList.size());
    }

    @Test
    public void testGetHotProductList() {
        List<PmsProduct> hotProductList = homeDao.getHotProductList(0, 10);
        assertNotNull(hotProductList);
        LOGGER.info("人气推荐数量: {}", hotProductList.size());
    }

    @Test
    public void testGetHotProductListWithLimit() {
        List<PmsProduct> hotProductList = homeDao.getHotProductList(0, 3);
        assertNotNull(hotProductList);
        assertTrue(hotProductList.size() <= 3);
        LOGGER.info("前3个人气推荐数量: {}", hotProductList.size());
    }

    @Test
    public void testGetHotProductListWithPagination() {
        List<PmsProduct> hotProductList = homeDao.getHotProductList(3, 3);
        assertNotNull(hotProductList);
        LOGGER.info("分页人气推荐数量: {}", hotProductList.size());
    }

    @Test
    public void testGetRecommendSubjectList() {
        List<CmsSubject> subjectList = homeDao.getRecommendSubjectList(0, 10);
        assertNotNull(subjectList);
        LOGGER.info("推荐专题数量: {}", subjectList.size());
    }

    @Test
    public void testGetRecommendSubjectListWithPagination() {
        List<CmsSubject> subjectList = homeDao.getRecommendSubjectList(0, 5);
        assertNotNull(subjectList);
        assertTrue(subjectList.size() <= 5);
        LOGGER.info("前5个推荐专题数量: {}", subjectList.size());
    }

    @Test
    public void testGetRecommendSubjectListWithOffset() {
        List<CmsSubject> subjectList = homeDao.getRecommendSubjectList(5, 5);
        assertNotNull(subjectList);
        LOGGER.info("分页推荐专题数量: {}", subjectList.size());
    }
}