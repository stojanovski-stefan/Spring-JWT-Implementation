package org.example.jwtimplementation.config;

import lombok.RequiredArgsConstructor;
import org.example.jwtimplementation.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * The @Configuration annotation teslls Spring that this class contains bean
 * definitions and that Spring should process it to manage and generate
 * beans (java objects managed by spring) in the app context.
 *
 * The @Bean annotation tells spring to "Run this method during app startup,
 * and register its return value as a bean in the application context" It allows
 * the return object instance created by the method to be used in dependency injection
 * with @Autowired or @Inject.
 *      *Note* @RequiredArgsConstructor from lombok allows spring to perform automatic
 *      constructor-based dependency injection and negates the need for at @Autowired
 *      if and only if @RequiredArgsConstructor is the only constructor for the class.
 */
@Configuration
@RequiredArgsConstructor
public class ApplicationConfiguration {
    private final UserRepository userRepository;

    @Bean
    public UserDetailsService userDetailsService() {
        return username -> userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found."));
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService());
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
}
