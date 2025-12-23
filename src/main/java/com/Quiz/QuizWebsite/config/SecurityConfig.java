package com.Quiz.QuizWebsite.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.web.SecurityFilterChain;

import com.Quiz.QuizWebsite.service.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}

    @Bean
    public DaoAuthenticationProvider authenticationProvider(CustomUserDetailsService userDetailsService,
                                                            PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder);
        return authProvider;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
                                           DaoAuthenticationProvider authProvider) throws Exception {
        http
            .authenticationProvider(authProvider)
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/login","/register", "/css/**", "/js/**").permitAll()
//                .requestMatchers(HttpMethod.POST,"/register").permitAll()
                .requestMatchers("/superadmin/**").hasRole("SUPERADMIN")
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/user/**").hasRole("USER")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
            	    .loginPage("/login")
            	    .loginProcessingUrl("/perform_login") // matches your form
            	    .permitAll()
            	    .successHandler((request, response, authentication) -> {
            	        RedirectStrategy redirectStrategy = new DefaultRedirectStrategy();
            	        String targetUrl = "/login?error=true";

            	        if (authentication.getAuthorities().stream()
            	                .anyMatch(a -> a.getAuthority().equals("ROLE_SUPERADMIN"))) {
            	            targetUrl = "/superadmin/dashboard";
            	        } else if (authentication.getAuthorities().stream()
            	                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            	            targetUrl = "/admin/dashboard";
            	        } else if (authentication.getAuthorities().stream()
            	                .anyMatch(a -> a.getAuthority().equals("ROLE_USER"))) {
            	            targetUrl = "/user/home";
            	        }

            	        redirectStrategy.sendRedirect(request, response, targetUrl);
            	    })
            	)

            .csrf(csrf -> csrf.disable());

        return http.build();
    }
}

    
    
    
 
