package com.ma.service;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class UserServiceTest {

    private UserService userService;

    @Before
    public void setUp() {
        userService = new UserService();
    }

    @Test
    public void testGetUserById_NormalQuery() {
        // Arrange
        Long testId = 1L;
        
        // Act
        User user = userService.getUserById(testId);
        
        // Assert
        Assert.assertNotNull("返回的用户不应为空", user);
        Assert.assertEquals("用户 ID 应该匹配", testId, user.getId());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetUserById_NullId_ThrowsException() {
        // Act
        userService.getUserById(null);
    }
}
