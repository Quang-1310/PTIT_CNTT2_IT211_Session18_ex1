package ra.edu.ptit_cntt2_it211_session18_ex1.service;

import ra.edu.ptit_cntt2_it211_session18_ex1.model.dto.response.AuthResponse;
import ra.edu.ptit_cntt2_it211_session18_ex1.model.dto.request.LoginRequest;
import ra.edu.ptit_cntt2_it211_session18_ex1.model.dto.request.RegisterRequest;

public interface AuthService {
    String register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
