package com.macro.mall;


import cn.hutool.json.JSONUtil;
import com.macro.mall.dao.UmsAdminRoleRelationDao;
import com.macro.mall.dao.UmsRoleDao;
import com.macro.mall.model.UmsAdminRoleRelation;
import com.macro.mall.model.UmsMenu;
import com.macro.mall.model.UmsResource;
import com.macro.mall.model.UmsRole;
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
public class UmsDaoTests {
    @Autowired
    private UmsAdminRoleRelationDao adminRoleRelationDao;
    @Autowired
    private UmsRoleDao roleDao;
    private static final Logger LOGGER = LoggerFactory.getLogger(UmsDaoTests.class);

    @Test
    @Transactional
    @Rollback
    public void testAdminRoleRelationInsertListBatch() {
        List<UmsAdminRoleRelation> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            UmsAdminRoleRelation relation = new UmsAdminRoleRelation();
            relation.setAdminId(1L);
            relation.setRoleId((long) (i + 1));
            list.add(relation);
        }
        int count = adminRoleRelationDao.insertList(list);
        assertEquals(3, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testAdminRoleRelationInsertListSingle() {
        List<UmsAdminRoleRelation> list = new ArrayList<>();
        UmsAdminRoleRelation relation = new UmsAdminRoleRelation();
        relation.setAdminId(1L);
        relation.setRoleId(5L);
        list.add(relation);
        int count = adminRoleRelationDao.insertList(list);
        assertEquals(1, count);
    }

    @Test
    @Transactional
    @Rollback
    public void testAdminRoleRelationInsertListEmpty() {
        List<UmsAdminRoleRelation> list = new ArrayList<>();
        int count = adminRoleRelationDao.insertList(list);
        assertEquals(0, count);
    }

    @Test
    public void testGetRoleList() {
        List<UmsRole> roleList = adminRoleRelationDao.getRoleList(1L);
        assertNotNull(roleList);
        LOGGER.info("用户角色数量: {}", roleList.size());
        String json = JSONUtil.parse(roleList).toString();
        LOGGER.info(json);
    }

    @Test
    public void testGetRoleListWithNoRole() {
        List<UmsRole> roleList = adminRoleRelationDao.getRoleList(999999L);
        assertNotNull(roleList);
        assertTrue(roleList.isEmpty());
    }

    @Test
    public void testGetResourceList() {
        List<UmsResource> resourceList = adminRoleRelationDao.getResourceList(1L);
        assertNotNull(resourceList);
        LOGGER.info("用户资源数量: {}", resourceList.size());
        String json = JSONUtil.parse(resourceList).toString();
        LOGGER.info(json);
    }

    @Test
    public void testGetResourceListWithNoResource() {
        List<UmsResource> resourceList = adminRoleRelationDao.getResourceList(999999L);
        assertNotNull(resourceList);
        assertTrue(resourceList.isEmpty());
    }

    @Test
    public void testGetAdminIdList() {
        List<Long> adminIdList = adminRoleRelationDao.getAdminIdList(1L);
        assertNotNull(adminIdList);
        LOGGER.info("拥有该资源的用户ID数量: {}", adminIdList.size());
    }

    @Test
    public void testGetAdminIdListWithNoResult() {
        List<Long> adminIdList = adminRoleRelationDao.getAdminIdList(999999L);
        assertNotNull(adminIdList);
        assertTrue(adminIdList.isEmpty());
    }

    @Test
    public void testGetMenuList() {
        List<UmsMenu> menuList = roleDao.getMenuList(1L);
        assertNotNull(menuList);
        LOGGER.info("用户菜单数量: {}", menuList.size());
        String json = JSONUtil.parse(menuList).toString();
        LOGGER.info(json);
    }

    @Test
    public void testGetMenuListWithNoMenu() {
        List<UmsMenu> menuList = roleDao.getMenuList(999999L);
        assertNotNull(menuList);
        assertTrue(menuList.isEmpty());
    }

    @Test
    public void testGetMenuListByRoleId() {
        List<UmsMenu> menuList = roleDao.getMenuListByRoleId(1L);
        assertNotNull(menuList);
        LOGGER.info("角色菜单数量: {}", menuList.size());
    }

    @Test
    public void testGetMenuListByRoleIdWithNoMenu() {
        List<UmsMenu> menuList = roleDao.getMenuListByRoleId(999999L);
        assertNotNull(menuList);
        assertTrue(menuList.isEmpty());
    }

    @Test
    public void testGetResourceListByRoleId() {
        List<UmsResource> resourceList = roleDao.getResourceListByRoleId(1L);
        assertNotNull(resourceList);
        LOGGER.info("角色资源数量: {}", resourceList.size());
    }

    @Test
    public void testGetResourceListByRoleIdWithNoResource() {
        List<UmsResource> resourceList = roleDao.getResourceListByRoleId(999999L);
        assertNotNull(resourceList);
        assertTrue(resourceList.isEmpty());
    }
}