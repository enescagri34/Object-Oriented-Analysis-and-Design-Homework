package com.smartlogistics.service.impl;

import com.smartlogistics.domain.user.Permission;
import com.smartlogistics.domain.user.User;
import com.smartlogistics.dto.request.LoginRequest;
import com.smartlogistics.dto.response.LoginResponse;
import com.smartlogistics.exception.BusinessException;
import com.smartlogistics.repository.UserRepository;
import com.smartlogistics.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    @Override
    public LoginResponse login(LoginRequest request) {
        log.info("Giriş denemesi: {}", request.getEmail());

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> {
                    log.warn("Kullanıcı bulunamadı: {}", request.getEmail());
                    return new BusinessException("E-posta veya şifre hatalı.");
                });

        if (!user.isActive()) {
            throw new BusinessException("Kullanıcı hesabı pasif durumdadır.");
        }

        // Basit şifre kontrolü (Demo amaçlı hash'siz kontrol edilebilir, eğer {noop} varsa onu da silebiliriz)
        String storedPassword = user.getPasswordHash();
        if (storedPassword.startsWith("{noop}")) {
            storedPassword = storedPassword.substring(6);
        }

        if (!storedPassword.equals(request.getPassword())) {
            log.warn("Hatalı şifre denemesi: {}", request.getEmail());
            throw new BusinessException("E-posta veya şifre hatalı.");
        }

        log.info("Kullanıcı başarıyla giriş yaptı: {}", user.getEmail());

        return LoginResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole().getName().name())
                .permissions(user.getRole().getPermissions().stream()
                        .map(Permission::getActionName)
                        .collect(Collectors.toList()))
                .build();
    }
}
