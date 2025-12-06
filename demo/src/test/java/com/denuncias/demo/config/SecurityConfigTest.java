//package com.denuncias.demo.config;
//
//import com.denuncias.demo.security.JwtAuthFilterSecurity;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.mockito.Mockito.mock;
//
//@ExtendWith(MockitoExtension.class)
//class SecurityConfigTest {
//
//    @Mock
//    private SecurityConfig securityConfig;
//
//    private JwtAuthFilterSecurity jwtAuthFilterSecurity;
//
//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.openMocks(this);
//        securityConfig = new SecurityConfig(jwtAuthFilterSecurity);
//    }
//
//    @Test
//    void testSecurityFilterChain() throws Exception {
//        HttpSecurity http = mock(HttpSecurity.class);
//        SecurityFilterChain securityFilterChain = securityConfig.securityFilterChain(http);
//        assertNotNull(securityFilterChain, "SecurityFilterChain should not be null");
//    }
//
//    @Test
//    void testPasswordEncoder() {
//        PasswordEncoder passwordEncoder = securityConfig.passwordEncoder();
//        assertNotNull(passwordEncoder, "PasswordEncoder should not be null");
//    }
//}