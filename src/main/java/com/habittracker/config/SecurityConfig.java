package com.habittracker.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    /* 静态资源直接放行（含头像目录） */
    @Override
    public void configure(WebSecurity web) {
        web.ignoring().antMatchers(
                "/css/**", "/js/**", "/images/**",
                "/fonts/**", "/webfonts/**", "/favicon.ico",
                "/image/**",      // 头像访问路径
                "/upload/**"      // 如果你把头像放在 /upload/ 下
        );
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.csrf().disable()
                .authorizeRequests()
                .antMatchers("/captcha").permitAll()
                .antMatchers("/", "/user/**", "/record/**", "/achievement/**", "/admin/**").permitAll()
                .anyRequest().authenticated()
                .and()
                .formLogin().disable();
    }

}