package com.example.E_Notes_project.config;

//This class is used to configure security settings for the application and remove the custom security settings
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.authorization.AuthorityReactiveAuthorizationManager.hasRole;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private UserDetailsService userDetailsService;

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(){
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(userDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
        return daoAuthenticationProvider;
    }


    //Security filter chain to configure security settings for the application
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception
    {
        // htttp://localhost:8080/register ,sigin
        //htttp://localhost:8080/user/addNotes , viewNotes

        http.csrf(csrf ->csrf.disable()).authorizeHttpRequests(auth -> auth.requestMatchers("/user/**").hasRole("USER")
                .requestMatchers("/**").permitAll())
                .formLogin(form -> form.loginPage("/signin")
                .loginProcessingUrl("/userLogin")
                .defaultSuccessUrl("/user/addNotes").permitAll());
        return http.build();
    }

}
