package com.spring.garage.Services.AuthService;

import com.spring.garage.DTOs.Response;

public interface IAuthService {

    Response<?> Register();
    Response<?> Login();

}
