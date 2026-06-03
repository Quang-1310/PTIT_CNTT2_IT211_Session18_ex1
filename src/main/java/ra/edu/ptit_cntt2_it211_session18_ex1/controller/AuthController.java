package ra.edu.ptit_cntt2_it211_session18_ex1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_session18_ex1.model.dto.request.LoginRequest;
import ra.edu.ptit_cntt2_it211_session18_ex1.model.dto.request.RegisterRequest;
import ra.edu.ptit_cntt2_it211_session18_ex1.model.dto.response.ApiDataReponse;
import ra.edu.ptit_cntt2_it211_session18_ex1.model.dto.response.AuthResponse;
import ra.edu.ptit_cntt2_it211_session18_ex1.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiDataReponse<String>> register(@Valid @RequestBody RegisterRequest request) {
        String result = authService.register(request);
        return new ResponseEntity<>(new ApiDataReponse<>(
                true,
                "Đăng ký thành công",
                result,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiDataReponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return new ResponseEntity<>(new ApiDataReponse<>(
                true,
                "Đăng nhập thành công",
                response,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

}
