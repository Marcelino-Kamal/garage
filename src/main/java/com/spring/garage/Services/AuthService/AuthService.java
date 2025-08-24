package com.spring.garage.Services.AuthService;

import org.springframework.stereotype.Service;

import com.spring.garage.DTOs.Response;
import com.spring.garage.Repositories.IUserRepo;

@Service
public class AuthService implements IAuthService {

    private final IUserRepo _Repo;

    public AuthService(IUserRepo _Repo) {
        this._Repo = _Repo;
    }

    @Override
    public Response<?> Register() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Register'");
    }

    @Override
    public Response<?> Login() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Login'");
    }



}
