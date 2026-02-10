// package com.vending.service;

// import com.vending.entity.User;
// import com.vending.repository.UserRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.security.core.authority.SimpleGrantedAuthority;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.security.core.userdetails.UserDetailsService;
// import org.springframework.security.core.userdetails.UsernameNotFoundException;
// import org.springframework.stereotype.Service;

// import java.util.Collections;

// @Service
// public class UserDetailsServiceImpl implements UserDetailsService {

//     @Autowired
//     private UserRepository userRepository;

//     @Override
//     public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//         User user = userRepository.findByUserEmailId(username)
//                 .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

//         return new org.springframework.security.core.userdetails.User(
//                 user.getUserEmailId(),
//                 user.getUserPassword(),
//                 Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
//         );
//     }
// }

package com.vending.service;

import com.vending.entity.CustomerMtr;
import com.vending.entity.User;
import com.vending.repository.CustomerMtrRepository;
import com.vending.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

// @Service
// public class UserDetailsServiceImpl implements UserDetailsService {

// //     @Autowired
// //     private UserRepository userRepository;
// @Autowired
// private CustomerMtrRepository customerMtrRepository;


//     @Override
//     public UserDetails loadUserByUsername(String email) {

//         UserRepository userRepository = null;
//         User user = userRepository.findByUserEmailId(email)
//                 .orElseThrow(() ->
//                         new BadCredentialsException("Invalid email or password")
//                 );

//         return org.springframework.security.core.userdetails.User
//                 .withUsername(user.getUserEmailId())
//                 .password(user.getUserPassword())
//                 .authorities("ROLE_USER")
//                 .build();
//     }
// }


@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private CustomerMtrRepository customerMtrRepository;

    @Override
    public UserDetails loadUserByUsername(String email) {

        CustomerMtr customer = customerMtrRepository
                .findByCusEmailId(email)
                .orElseThrow(() ->
                        new BadCredentialsException("Invalid email or password")
                );

        return org.springframework.security.core.userdetails.User
                .withUsername(customer.getCusEmailId())
                .password(customer.getCusPassword())
                .authorities("ROLE_CUSTOMER")
                .build();
    }
}
