package com.macro.mall.search;


import cn.hutool.json.JSONUtil;
import com.macro.mall.search.dao.EsProductDao;
import com.macro.mall.search.domain.EsProduct;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class EsProductDaoTests {
    @Autowired
    private EsProductDao esProductDao;
    private static final Logger LOGGER = LoggerFactory.getLogger(EsProductDaoTests.class);

    @Test
    public void testGetAllEsProductList() {
        List<EsProduct> esProductList = esProductDao.getAllEsProductList(null);
        assertNotNull(esProductList);
        LOGGER.info("所有ES商品数量: {}", esProductList.size());
        if (!esProductList.isEmpty()) {
            String json = JSONUtil.parse(esProductList.get(0)).toString();
            LOGGER.info("第一个ES商品: {}", json);
        }
    }

    @Test
    public void testGetAllEsProductListById() {
        List<EsProduct> esProductList = esProductDao.getAllEsProductList(26L);
        assertNotNull(esProductList);
        LOGGER.info("指定ID的ES商品数量: {}", esProductList.size());
    }

    @Test
    public void testGetAllEsProductListByNonExistId() {
        List<EsProduct> esProductList = esProductDao.getAllEsProductList(999999L);
        assertNotNull(esProductList);
        assertTrue(esProductList.isEmpty());
    }

    @Test
    public void testGetAllEsProductListCount() {
        List<EsProduct> esProductList = esProductDao.getAllEsProductList(null);
        assertNotNull(esProductList);
        for (EsProduct product : esProductList) {
            assertNotNull(product.getId());
            assertNotNull(product.getName());
        }
        LOGGER.info("已验证所有ES商品的ID和名称非空, 总数: {}", esProductList.size());
    }
}