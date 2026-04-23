package com.example.demo.service.adapter;


import com.example.demo.model.dto.Request.auth.SignInRequest;
import com.example.demo.service.AuthServiceImpl;
import com.example.demo.service.inteface.AuthInterfaces.AuthService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;


// [Adapter] -> Adapter
@Component
@AllArgsConstructor
public class AuthAdapter implements AuthService {
    private final AuthServiceImpl authService;

    @Override
    public ResponseEntity<?> authUser(SignInRequest request, HttpServletResponse response) {
        return authService.authUser(request.getUsername(), request.getPassword(), response);
    }
}
