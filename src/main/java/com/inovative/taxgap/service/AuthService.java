package com.inovative.taxgap.service;

import com.inovative.taxgap.dto.request.LoginRequest;
import com.inovative.taxgap.dto.response.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest loginRequest);

}
