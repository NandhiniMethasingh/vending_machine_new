package com.vending.service;

import com.vending.dto.GuestRegistrationRequest;
import com.vending.dto.AuthResponse;
import com.vending.dto.UserResponse;
import com.vending.entity.User;
import com.vending.entity.CustomerMtr;
import com.vending.entity.PersonMtr;
import com.vending.entity.TbAuditLog;
import com.vending.entity.TbLoginCookie;
import com.vending.entity.Cart;
import com.vending.repository.UserRepository;
import com.vending.repository.CustomerMtrRepository;
import com.vending.repository.PersonMtrRepository;
import com.vending.repository.TbAuditLogRepository;
import com.vending.repository.TbLoginCookieRepository;
import com.vending.repository.CartRepository;
import com.vending.security.JwtTokenProvider;

import jakarta.validation.Valid;

import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.AuthenticationManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/*@Service
@Transactional
public class GuestRegistrationService {
    
    private static final Logger logger = LoggerFactory.getLogger(GuestRegistrationService.class);
    
    private final UserRepository userRepository;
    private final CustomerMtrRepository customerMtrRepository;
    private final PersonMtrRepository personMtrRepository;
    private final CartRepository cartRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder;
    
    @Autowired
    public GuestRegistrationService(
            UserRepository userRepository,
            CustomerMtrRepository customerMtrRepository,
            PersonMtrRepository personMtrRepository,
            CartRepository cartRepository,
            JwtTokenProvider jwtTokenProvider,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.customerMtrRepository = customerMtrRepository;
        this.personMtrRepository = personMtrRepository;
        this.cartRepository = cartRepository;
        this.jwtTokenProvider = jwtTokenProvider;
        this.passwordEncoder = passwordEncoder;
    }
    
    public AuthResponse registerGuest(GuestRegistrationRequest request) {
        logger.info("Registering guest user with email: {} and phone: {}", request.getEmail(), request.getPhone());
        
        try {
            // Check if user already exists
            if (userRepository.findByUserEmailId(request.getEmail()).isPresent()) {
                logger.warn("User already exists with email: {}", request.getEmail());
                return createErrorResponse("User already exists with this email");
            }
            
            if (userRepository.findByUserMobile(request.getPhone()).isPresent()) {
                logger.warn("User already exists with phone: {}", request.getPhone());
                return createErrorResponse("User already exists with this phone number");
            }
            // Check duplicate customer by email
           if (customerMtrRepository.findByCusEmailId(request.getEmail()).isPresent()) {
               return createErrorResponse("Customer already exists with this email");
            }

// Check duplicate customer by phone
            if (customerMtrRepository.findByCusPhone(request.getPhone()).isPresent()) {
                return createErrorResponse("Customer already exists with this phone");
            }

            // Create Person record first
            PersonMtr person = new PersonMtr();
            person.setPersonType(6); // Customer type (cl_id = 6)
            person.setPersonFname(request.getName());
            person.setPersonUid(UUID.randomUUID().toString());
            person.setPersonStatus(1); // Active status (cl_id = 1)
            person.setPersonLocation(1); // Default location
            person.setPersonOrgId(null); // No organization for guest users
            person.setPersonCreatedAt(LocalDateTime.now());
            person.setPersonTimestamp(LocalDateTime.now());
            
            person = personMtrRepository.save(person);
            logger.info("Created person record with ID: {}", person.getPersonId());

            



            
            // Create Customer record
            CustomerMtr customer = new CustomerMtr();
            customer.setCusId("CUS" + System.currentTimeMillis());
            customer.setCusName(request.getName());
            customer.setCusPersonId(person.getPersonId());
            customer.setCusEmailId(request.getEmail());
            customer.setCusPhone(request.getPhone());
            customer.setCusStatus(1); // Active status (cl_id = 1)
            customer.setCusCreatedAt(LocalDateTime.now());
            customer.setCusTimestamp(LocalDateTime.now());
            customer.setCusUpdatedOn(LocalDateTime.now());

            
            customer = customerMtrRepository.save(customer);
            logger.info("Created customer record with ID: {}", customer.getCusId());
            
            // Create User record
            User user = new User();
            user.setUserPersonId(person.getPersonId());
            user.setUserOrgId(null); // No organization for guest users
            user.setUserName(request.getName());
            user.setUserEmailId(request.getEmail());
            user.setUserMobile(request.getPhone());
            user.setUserPassword(passwordEncoder.encode(generateDefaultPassword()));
            user.setUserStatus(1); // Active status (cl_id = 1)
            user.setUserCreatedAt(LocalDateTime.now());
            user.setUserTimestamp(LocalDateTime.now());
            
            user = userRepository.save(user);
            logger.info("Created user record with ID: {}", user.getUserId());
            
            // Update cart with user ID if session exists
            Cart cart = null;
            if (request.getSessionId() != null && !request.getSessionId().trim().isEmpty()) {
                List<Cart> carts = cartRepository.findBySessionId(request.getSessionId());
                if (!carts.isEmpty()) {
                    cart = carts.get(0);
                    logger.info("Associated cart {} with registered user {}", cart.getCrtId(), user.getUserId());
                }
            }
            
            // Generate JWT token
            String jwtToken = jwtTokenProvider.generateToken(user.getUserEmailId());
            
            // Create user response
            UserResponse userResponse = new UserResponse();
            userResponse.setUserId(user.getUserId());
            userResponse.setName(request.getName());
            userResponse.setEmail(request.getEmail());
            userResponse.setPhone(request.getPhone());
            userResponse.setStatus("ACTIVE");
            userResponse.setCreatedAt(user.getCreatedAt());
            
            // Create auth response
            AuthResponse authResponse = new AuthResponse(jwtToken, userResponse, "Registration successful");
            
            logger.info("Successfully registered guest user with ID: {}", user.getUserId());
            return authResponse;
            
        } catch (Exception e) {
            logger.error("Failed to register guest user", e);
            return createErrorResponse("Registration failed: " + e.getMessage());
        }
    }
    
    private String generateDefaultPassword() {
        return UUID.randomUUID().toString().substring(0, 12);
    }
    
    private AuthResponse createErrorResponse(String message) {
        AuthResponse response = new AuthResponse();
        response.setMessage(message);
        response.setJwtToken(null); // Explicitly set to null for error responses
        return response;
    }

    public void saveGuestCustomer(GuestRegistrationRequest request) {
        logger.info(
    "Request body: name={}, email={}, phone={}, sessionId={}",
    request.getName(),
    request.getEmail(),
    request.getPhone(),
    request.getSessionId()
    );


    // Optional: duplicate check
    if (customerMtrRepository.findByCusEmailId(request.getEmail()).isPresent()) {
        throw new IllegalArgumentException("Customer already exists with this email");
    }

    if (customerMtrRepository.findByCusPhone(request.getPhone()).isPresent()) {
        throw new IllegalArgumentException("Customer already exists with this phone");
    }

    // Create Person
    PersonMtr person = new PersonMtr();
    person.setPersonType(6);
    person.setPersonFname(request.getName());
    person.setPersonUid(UUID.randomUUID().toString());
    person.setPersonStatus(1);
    person.setPersonLocation(1);
    person.setPersonCreatedAt(LocalDateTime.now());
    person.setPersonTimestamp(LocalDateTime.now());

    person = personMtrRepository.save(person);

    // Create Customer
    CustomerMtr customer = new CustomerMtr();
    customer.setCusId("CUS" + System.currentTimeMillis());
    customer.setCusName(request.getName());
    customer.setCusPersonId(person.getPersonId());
    customer.setCusEmailId(request.getEmail());
    customer.setCusPhone(request.getPhone());
    customer.setCusStatus(1);
    customer.setCusCreatedAt(LocalDateTime.now());
    customer.setCusUpdatedOn(LocalDateTime.now());
    customer.setCusTimestamp(LocalDateTime.now());

    customerMtrRepository.save(customer);
 }
}
*/

// @Service
// @Transactional
// public class GuestRegistrationService {

//     private static final Logger logger =
//             LoggerFactory.getLogger(GuestRegistrationService.class);

//     private final CustomerMtrRepository customerMtrRepository;
//     private final PersonMtrRepository personMtrRepository;
//     private final CartRepository cartRepository;
//     private final PasswordEncoder passwordEncoder;


// @Autowired
// public GuestRegistrationService(
//         CustomerMtrRepository customerMtrRepository,
//         PersonMtrRepository personMtrRepository,
//         CartRepository cartRepository,
//         PasswordEncoder passwordEncoder) {

//     this.customerMtrRepository = customerMtrRepository;
//     this.personMtrRepository = personMtrRepository;
//     this.cartRepository = cartRepository;
//     this.passwordEncoder = passwordEncoder;
// }
// @Autowired
// private UserRepository userRepository;




//     /**
//      * Save guest customer details only
//      * NO user
//      * NO JWT
//      */
//     public void saveGuestCustomer(GuestRegistrationRequest request) {

//         logger.info(
//             "Saving guest customer: name={}, email={}, phone={}, password={}, sessionId={}",
//             request.getName(),
//             request.getEmail(),
//             request.getPhone(),
//             request.getPassword(),
//             request.getSessionId()
//         );

//         // =========================
//         // 1️⃣ DUPLICATE VALIDATION
//         // =========================
//         if (customerMtrRepository.findByCusEmailId(request.getEmail()).isPresent()) {
//             throw new IllegalArgumentException(
//                 "Customer already exists with this email"
//             );
//         }

//         if (customerMtrRepository.findByCusPhone(request.getPhone()).isPresent()) {
//             throw new IllegalArgumentException(
//                 "Customer already exists with this phone"
//             );
//         }

//         // =========================
//         // 2️⃣ CREATE PERSON
//         // =========================
//         PersonMtr person = new PersonMtr();
//         person.setPersonType(6); // customer
//         person.setPersonFname(request.getName());
//         person.setPersonUid(UUID.randomUUID().toString());
//         person.setPersonStatus(1);
//         person.setPersonLocation(1);
//         person.setPersonCreatedAt(LocalDateTime.now());
//         person.setPersonTimestamp(LocalDateTime.now());

//         person = personMtrRepository.save(person);

//         // =========================
//         // 3️⃣ CREATE CUSTOMER
//         // =========================
//         CustomerMtr customer = new CustomerMtr();
//         customer.setCusId("CUS" + System.currentTimeMillis());
//         customer.setCusName(request.getName());
//         customer.setCusPersonId(person.getPersonId());
//         customer.setCusEmailId(request.getEmail());
//         customer.setCusPhone(request.getPhone());
//         // 🔐 Store encrypted password
//         customer.setCusPassword(
//           passwordEncoder.encode(request.getPassword())
//         );

//         customer.setCusStatus(1);
//         customer.setCusCreatedAt(LocalDateTime.now());
//         customer.setCusUpdatedOn(LocalDateTime.now());
//         customer.setCusTimestamp(LocalDateTime.now());

//         customerMtrRepository.save(customer);

//         // =========================
//         // 4️⃣ OPTIONAL: LINK CART
//         // =========================
//         if (request.getSessionId() != null && !request.getSessionId().isBlank()) {

//             cartRepository.findBySessionId(request.getSessionId())
//                 .stream()
//                 .findFirst()
//                 .ifPresent(cart -> {
//                     cart.setCreatedAt(LocalDateTime.now());
//                     cartRepository.save(cart);

//                     logger.info(
//                         "Linked cart {} with guest customer {}",
//                         cart.getCrtId(),
//                         customer.getCusId()
//                     );
//                 });
//         }

//         logger.info("Guest customer saved successfully");
//         public void login(String email, String rawPassword) {

//     User user = userRepository.findByUserEmailId(email)
//         .orElseThrow(() ->
//             new IllegalArgumentException("Invalid email or password")
//         );

//     // 🔐 Compare hashed password
//     if (!passwordEncoder.matches(rawPassword, user.getUserPassword())) {
//         throw new IllegalArgumentException("Invalid email or password");
//     }

//     // ✅ Login success


    

// }
// }



// @Service
// @Transactional
// public class GuestRegistrationService {

//     private static final Logger logger =
//             LoggerFactory.getLogger(GuestRegistrationService.class);

//     private final CustomerMtrRepository customerMtrRepository;
//     private final PersonMtrRepository personMtrRepository;
//     private final CartRepository cartRepository;
//     private final PasswordEncoder passwordEncoder;
//     private final JwtTokenProvider jwtTokenProvider;

//     @Autowired
//     public GuestRegistrationService(
//             CustomerMtrRepository customerMtrRepository,
//             PersonMtrRepository personMtrRepository,
//             CartRepository cartRepository,
//             PasswordEncoder passwordEncoder,
//             JwtTokenProvider jwtTokenProvider) {

//         this.customerMtrRepository = customerMtrRepository;
//         this.personMtrRepository = personMtrRepository;
//         this.cartRepository = cartRepository;
//         this.passwordEncoder = passwordEncoder;
//         this.jwtTokenProvider = jwtTokenProvider;
//     }

//     // =========================
//     // SAVE CUSTOMER (SIGNUP)
//     // =========================
//     public void saveGuestCustomer(GuestRegistrationRequest request) {

//         if (customerMtrRepository.findByCusEmailId(request.getEmail()).isPresent()) {
//             throw new IllegalArgumentException("Customer already exists with this email");
//         }

//         if (customerMtrRepository.findByCusPhone(request.getPhone()).isPresent()) {
//             throw new IllegalArgumentException("Customer already exists with this phone");
//         }

//         PersonMtr person = new PersonMtr();
//         person.setPersonType(6);
//         person.setPersonFname(request.getName());
//         person.setPersonUid(UUID.randomUUID().toString());
//         person.setPersonStatus(1);
//         person.setPersonLocation(1);
//         person.setPersonCreatedAt(LocalDateTime.now());
//         person.setPersonTimestamp(LocalDateTime.now());

//         person = personMtrRepository.save(person);

//         CustomerMtr customer = new CustomerMtr();
//         customer.setCusId("CUS" + System.currentTimeMillis());
//         customer.setCusName(request.getName());
//         customer.setCusPersonId(person.getPersonId());
//         customer.setCusEmailId(request.getEmail());
//         customer.setCusPhone(request.getPhone());
//         customer.setCusPassword(passwordEncoder.encode(request.getPassword()));
//         customer.setCusStatus(1);
//         customer.setCusCreatedAt(LocalDateTime.now());
//         customer.setCusUpdatedOn(LocalDateTime.now());
//         customer.setCusTimestamp(LocalDateTime.now());

//         customerMtrRepository.save(customer);
//     }

//     // =========================
//     // LOGIN
//     // =========================
//     public String login(String email, String rawPassword) {

//         CustomerMtr customer = customerMtrRepository
//                 .findByCusEmailId(email)
//                 .orElseThrow(() ->
//                         new IllegalArgumentException("Invalid email or password")
//                 );

//         if (!passwordEncoder.matches(rawPassword, customer.getCusPassword())) {
//             throw new IllegalArgumentException("Invalid email or password");
//         }

//         // ✅ JWT
//         return jwtTokenProvider.generateToken(customer.getCusEmailId());
//     }
// }


@Service
@Transactional
public class GuestRegistrationService {

    // =========================
    // 🔗 REPOSITORIES
    // =========================
    private final CustomerMtrRepository customerMtrRepository;
    private final PersonMtrRepository personMtrRepository;
    private final TbLoginCookieRepository loginCookieRepository;
    private final TbAuditLogRepository auditLogRepository;

    // =========================
    // 🔐 SECURITY
    // =========================
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    // =========================
    // 🔧 CONSTRUCTOR INJECTION
    // =========================
    @Autowired
    public GuestRegistrationService(
            CustomerMtrRepository customerMtrRepository,
            PersonMtrRepository personMtrRepository,
            TbLoginCookieRepository loginCookieRepository,
            TbAuditLogRepository auditLogRepository,
            PasswordEncoder passwordEncoder,
            JwtTokenProvider jwtTokenProvider) {

        this.customerMtrRepository = customerMtrRepository;
        this.personMtrRepository = personMtrRepository;
        this.loginCookieRepository = loginCookieRepository;
        this.auditLogRepository = auditLogRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    // =========================
    // 📝 SIGNUP
    // =========================
    public void saveGuestCustomer(GuestRegistrationRequest request) {

        if (customerMtrRepository.findByCusEmailId(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Customer already exists with this email");
        }

        if (customerMtrRepository.findByCusPhone(request.getPhone()).isPresent()) {
            throw new IllegalArgumentException("Customer already exists with this phone");
        }

        PersonMtr person = new PersonMtr();
        person.setPersonType(6);
        person.setPersonFname(request.getName());
        person.setPersonUid(UUID.randomUUID().toString());
        person.setPersonStatus(1);
        person.setPersonLocation(1);
        person.setPersonCreatedAt(LocalDateTime.now());
        person.setPersonTimestamp(LocalDateTime.now());

        person = personMtrRepository.save(person);

        CustomerMtr customer = new CustomerMtr();
        customer.setCusId("CUS" + System.currentTimeMillis());
        customer.setCusName(request.getName());
        customer.setCusPersonId(person.getPersonId());
        customer.setCusEmailId(request.getEmail());
        customer.setCusPhone(request.getPhone());
        customer.setCusPassword(passwordEncoder.encode(request.getPassword()));
        customer.setCusStatus(1);
        customer.setCusCreatedAt(LocalDateTime.now());
        customer.setCusUpdatedOn(LocalDateTime.now());
        customer.setCusTimestamp(LocalDateTime.now());

        customerMtrRepository.save(customer);
    }

    // // =========================
    // // 🔐 LOGIN + AUDIT + COOKIE
    // // =========================
    // public String login(String email, String rawPassword) {

    //     CustomerMtr customer = customerMtrRepository
    //             .findByCusEmailId(email)
    //             .orElseThrow(() ->
    //                     new IllegalArgumentException("Invalid email or password")
    //             );

    //     boolean success = passwordEncoder.matches(
    //             rawPassword,
    //             customer.getCusPassword()
    //     );

    //     // =========================
    //     // 🍪 LOGIN COOKIE
    //     // =========================
    //     TbLoginCookie cookie = loginCookieRepository
    //             .findByLoginCustomerId(customer.getCusId())
    //             .orElse(new TbLoginCookie());

    //     cookie.setLoginCustomerId(customer.getCusId());
    //     cookie.setLoginAttemptCount(
    //             cookie.getLoginAttemptCount() == null
    //                     ? 1
    //                     : cookie.getLoginAttemptCount() + 1
    //     );
    //     cookie.setLoginLastLoginStatus(success ? 1 : 2); // 1=SUCCESS, 2=FAILURE
    //     cookie.setLoginLastLoginAt(LocalDateTime.now());
    //     cookie.setLoginOrgId(1);
    //     cookie.setLoginCookieUpdatedAt(LocalDateTime.now());

    //     cookie = loginCookieRepository.save(cookie);

    //     // =========================
    //     // 📜 AUDIT LOG
    //     // =========================
    //     TbAuditLog audit = new TbAuditLog();
    //     audit.setAuditActivity(1); // LOGIN
    //     audit.setAuditStatus(success ? 1 : 2);
    //     audit.setAuditCustomerId(customer.getCusId());
    //     audit.setAuditCookieId(cookie.getLoginId());
    //     audit.setAuditOrgId(1);
    //     audit.setAuditInformation(
    //             success ? "Login successful" : "Invalid password"
    //     );

    //     auditLogRepository.save(audit);

    //     // =========================
    //     // ❌ STOP ON FAILURE
    //     // =========================
    //     if (!success) {
    //         throw new IllegalArgumentException("Invalid email or password");
    //     }

    //     // =========================
    //     // ✅ JWT ON SUCCESS
    //     // =========================
    //     return jwtTokenProvider.generateToken(customer.getCusEmailId());
    // }
}





