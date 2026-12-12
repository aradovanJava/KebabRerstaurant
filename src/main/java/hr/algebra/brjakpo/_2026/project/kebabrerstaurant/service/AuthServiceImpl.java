package hr.algebra.brjakpo._2026.project.kebabrerstaurant.service;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.dto.LoginRequest;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    @Override
    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        String accessToken = jwtService.generateAccessToken(request.getUsername());
        String refreshToken = refreshTokenService.createRefreshToken(request.getUsername()).getToken();

        return new LoginResponse(accessToken, refreshToken);
    }
}
