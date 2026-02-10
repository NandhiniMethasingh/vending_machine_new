// package com.vending.service;

// import com.vending.entity.CustomerMtr;
// import com.vending.entity.TbAuditLog;
// import com.vending.entity.TbLoginCookie;
// import com.vending.repository.CustomerMtrRepository;
// import com.vending.repository.TbAuditLogRepository;
// import com.vending.repository.TbLoginCookieRepository;
// import com.vending.security.JwtTokenProvider;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.security.authentication.AuthenticationManager;
// import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
// import org.springframework.security.core.Authentication;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional;

// import java.time.LocalDateTime;

// import javax.naming.AuthenticationException;

// import java.sql.Timestamp;

// @Service
// @Transactional
// public class LoginService {

//     @Autowired
//     private CustomerMtrRepository customerMtrRepository;

//     @Autowired
//     private TbLoginCookieRepository loginCookieRepository;

//     @Autowired
//     private TbAuditLogRepository auditLogRepository;

//     @Autowired
//     private PasswordEncoder passwordEncoder;

//     @Autowired
//     private JwtTokenProvider jwtTokenProvider;

//     @Autowired
//     private AuthenticationManager authenticationManager;

//    public String login(String email, String password) throws AuthenticationException {

//     CustomerMtr customer =
//         customerMtrRepository.findByCusEmailId(email)
//             .orElseThrow(() ->
//                 new IllegalArgumentException("Invalid email or password")
//             );

//     TbLoginCookie loginCookie =
//         loginCookieRepository
//             .findByLoginCustomerId(customer.getCusId())
//             .orElse(new TbLoginCookie());

//     // 🔐 AUTHENTICATION
//     Authentication authentication =
//         authenticationManager.authenticate(
//             new UsernamePasswordAuthenticationToken(email, password)
//         );

//     // =========================
//     // ✅ LOGIN SUCCESS
//     // =========================
//     loginCookie.setLoginCustomerId(customer.getCusId());
//     loginCookie.setLoginAttemptCount(
//         loginCookie.getLoginAttemptCount() == null
//             ? 1
//             : loginCookie.getLoginAttemptCount() + 1
//     );
//     loginCookie.setLoginLastLoginStatus(1); // SUCCESS
//     loginCookie.setLoginLastLoginAt(LocalDateTime.now());
//     loginCookie.setLoginOrgId(1);
//     loginCookie.setLoginCookieUpdatedAt(LocalDateTime.now());

//     loginCookieRepository.save(loginCookie);

//     TbAuditLog audit = new TbAuditLog();
//     audit.setAuditActivity(1); // LOGIN
//     audit.setAuditStatus(1);   // SUCCESS
//     audit.setAuditCustomerId(customer.getCusId());
//     audit.setAuditUserId(customer.getCusPersonId());
//     audit.setAuditCookieId(loginCookie.getLoginId());
//     audit.setAuditOrgId(1);
//     audit.setAuditInformation("Login successful");

//     auditLogRepository.save(audit);

//     // 🔑 JWT
//     return jwtTokenProvider.generateToken(authentication);
//     }
// }
