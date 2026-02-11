package com.vending.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.vending.entity.CustomerMtr;
import com.vending.entity.TbAuditLog;
import com.vending.entity.TbLoginCookie;
import com.vending.repository.CustomerMtrRepository;
import com.vending.repository.TbAuditLogRepository;
import com.vending.repository.TbLoginCookieRepository;
import com.vending.security.JwtTokenProvider;

@Service
public class LoginService {

    @Autowired
    private CustomerMtrRepository customerMtrRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private TbLoginCookieRepository loginCookieRepository;

    @Autowired
    private TbAuditLogRepository auditLogRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    public String login(String email, String rawPassword) {

        CustomerMtr customer = customerMtrRepository
                .findByCusEmailId(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid email or password")
                );

        boolean success = passwordEncoder.matches(
                rawPassword,
                customer.getCusPassword()
        );

        // =========================
        // LOGIN COOKIE (DB)
        // =========================
        TbLoginCookie cookie = loginCookieRepository
                .findByLoginCustomerId(customer.getCusId())
                .orElse(new TbLoginCookie());

        cookie.setLoginCustomerId(customer.getCusId());
        cookie.setLoginAttemptCount(
                cookie.getLoginAttemptCount() == null
                        ? 1
                        : cookie.getLoginAttemptCount() + 1
        );
        cookie.setLoginLastLoginStatus(success ? 1 : 2);
        cookie.setLoginLastLoginAt(LocalDateTime.now());
        cookie.setLoginOrgId(1);
        cookie.setLoginCookieUpdatedAt(LocalDateTime.now());

        cookie = loginCookieRepository.save(cookie);

        // =========================
        // AUDIT LOG
        // =========================
        TbAuditLog audit = new TbAuditLog();
        audit.setAuditActivity(1); // LOGIN
        audit.setAuditStatus(success ? 1 : 2);
        audit.setAuditCustomerId(customer.getCusId());
        audit.setAuditCookieId(cookie.getLoginId());
        audit.setAuditOrgId(1);
        audit.setAuditInformation(
                success ? "Login successful" : "Invalid password"
        );

        auditLogRepository.save(audit);

        if (!success) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        // =========================
        // JWT
        // =========================
        return jwtTokenProvider.generateToken(customer.getCusEmailId());
    }

    public void logout(String customerEmail) {

    CustomerMtr customer = customerMtrRepository
            .findByCusEmailId(customerEmail)
            .orElseThrow(() ->
                    new IllegalArgumentException("Customer not found")
            );

    // =========================
    // LOGIN COOKIE UPDATE
    // =========================
    loginCookieRepository
        .findByLoginCustomerId(customer.getCusId())
        .ifPresent(cookie -> {
            cookie.setLoginLastLoginStatus(3); // 3 = LOGOUT
            cookie.setLoginCookieUpdatedAt(LocalDateTime.now());
            loginCookieRepository.save(cookie);
        });

    // =========================
    // AUDIT LOG
    // =========================
    TbAuditLog audit = new TbAuditLog();
    audit.setAuditActivity(2); // LOGOUT
    audit.setAuditStatus(1);   // SUCCESS
    audit.setAuditCustomerId(customer.getCusId());
    audit.setAuditOrgId(1);
    audit.setAuditInformation("Logout successful");

    auditLogRepository.save(audit);
}

}
