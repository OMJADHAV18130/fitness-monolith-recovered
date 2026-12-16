/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.servlet.Filter
 *  lombok.Generated
 *  org.springframework.context.annotation.Bean
 *  org.springframework.context.annotation.Configuration
 *  org.springframework.security.config.annotation.web.builders.HttpSecurity
 *  org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
 *  org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer
 *  org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer$AuthorizedUrl
 *  org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
 *  org.springframework.security.crypto.password.PasswordEncoder
 *  org.springframework.security.web.SecurityFilterChain
 *  org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter
 */
package com.project.fitness.security;

import com.project.fitness.security.JwtAuthenticationFilter;
import jakarta.servlet.Filter;
import lombok.Generated;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable).authorizeHttpRequests(authorizeRequests -> ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizeRequests.requestMatchers(new String[]{"/api/admin/**"})).hasRole("ADMIN").requestMatchers(new String[]{"/api/auth/**"})).permitAll().requestMatchers(new String[]{"/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**"})).permitAll().anyRequest()).authenticated());
        http.addFilterBefore((Filter)this.jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return (SecurityFilterChain)http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Generated
    public JwtAuthenticationFilter getJwtAuthenticationFilter() {
        return this.jwtAuthenticationFilter;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SecurityConfig)) {
            return false;
        }
        SecurityConfig other = (SecurityConfig)o;
        if (!other.canEqual(this)) {
            return false;
        }
        JwtAuthenticationFilter this$jwtAuthenticationFilter = this.getJwtAuthenticationFilter();
        JwtAuthenticationFilter other$jwtAuthenticationFilter = other.getJwtAuthenticationFilter();
        return !(this$jwtAuthenticationFilter == null ? other$jwtAuthenticationFilter != null : !((Object)((Object)this$jwtAuthenticationFilter)).equals((Object)other$jwtAuthenticationFilter));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof SecurityConfig;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        JwtAuthenticationFilter $jwtAuthenticationFilter = this.getJwtAuthenticationFilter();
        result = result * 59 + ($jwtAuthenticationFilter == null ? 43 : ((Object)((Object)$jwtAuthenticationFilter)).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "SecurityConfig(jwtAuthenticationFilter=" + String.valueOf((Object)this.getJwtAuthenticationFilter()) + ")";
    }

    @Generated
    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }
}
