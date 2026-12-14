package com.ruvent.riocampobank.auth_users.services;


import com.ruvent.riocampobank.auth_users.dtos.LoginRequest;
import com.ruvent.riocampobank.auth_users.dtos.LoginResponse;
import com.ruvent.riocampobank.auth_users.dtos.RegistrationRequest;
import com.ruvent.riocampobank.auth_users.dtos.ResetPasswordRequest;
import com.ruvent.riocampobank.res.Response;

public interface AuthService {

    Response<String> register(RegistrationRequest request);

    Response<LoginResponse> login(LoginRequest loginRequest);

    Response<?> forgetPassword(String email);

    Response<?> updatePasswordViaResetCode(ResetPasswordRequest resetPasswordRequest);
}
