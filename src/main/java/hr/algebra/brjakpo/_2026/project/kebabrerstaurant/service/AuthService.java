package hr.algebra.brjakpo._2026.project.kebabrerstaurant.service;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.dto.LoginRequest;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.dto.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
}
