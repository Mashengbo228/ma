package com.ma.service;

public class UserService {

    /**
     * 根据 ID 获取用户信息
     * @param id 用户 ID
     * @return 用户信息
     */
    public User getUserById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        
        // 模拟正常查询返回结果
        return new User(id, "User" + id);
    }
}
