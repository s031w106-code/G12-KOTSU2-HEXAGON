package com.example.memberapp.driver;

import com.example.memberapp.controller.LoginController;
import com.example.memberapp.dto.AuthResult;
import com.example.memberapp.dto.LoginRequest;
import com.example.memberapp.service.AuthService;
import com.example.memberapp.stub.AuthServiceStub;

public class LoginControllerDriver {

    public static void main(String[] args) {

        AuthService service = new AuthServiceStub();
        LoginController controller = new LoginController(service);

        LoginRequest request = new LoginRequest();
        request.setUsername("user");
        request.setPassword("password");

        AuthResult result = controller.login(request);

        System.out.println("成功：" + result.success);
        System.out.println("メッセージ：" + result.message);
    }
}