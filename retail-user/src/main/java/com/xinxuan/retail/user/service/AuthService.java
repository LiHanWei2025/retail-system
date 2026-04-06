package com.xinxuan.retail.user.service;

import com.xinxuan.retail.user.dto.LoginRequest;
import com.xinxuan.retail.user.dto.LoginResponse;
import com.xinxuan.retail.user.dto.PasswordChangeRequest;

public interface AuthService {

    LoginResponse login(LoginRequest request);


    /**
     * 修改密码
     */
    void changePassword(Long userId, PasswordChangeRequest request);

    void logout(String token);
    /**
     * 刷新 token
     */
    String refreshToken(String token);
}
