package com.suza.ClinicAppointmentSystem.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {



    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {


        http
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth

                // allow swagger
                .requestMatchers(
                    "/swagger-ui/**",
                    "/v3/api-docs/**"
                ).permitAll()


                // allow authentication endpoints
                .requestMatchers(
                    "/api/v1/auth/**"
                ).permitAll()


                // temporarily allow everything
                .anyRequest().permitAll()
            )

            // remove default login page
            .formLogin(login -> login.disable())

            // remove basic authentication popup
            .httpBasic(basic -> basic.disable());



        return http.build();

    }

}

// package com.suza.ClinicAppointmentSystem.config;


// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.web.SecurityFilterChain;


// @Configuration
// public class SecurityConfig {



//     @Bean
//     public SecurityFilterChain securityFilterChain(HttpSecurity http)
//             throws Exception {


//         http

//             // Disable CSRF because we are building REST API
//             .csrf(csrf -> csrf.disable())


//             .authorizeHttpRequests(auth -> auth


//                 // Swagger access
//                 .requestMatchers(
//                         "/swagger-ui/**",
//                         "/v3/api-docs/**"
//                 )
//                 .permitAll()



//                 // Authentication is public
//                 .requestMatchers(
//                         "/api/v1/auth/**"
//                 )
//                 .permitAll()



//                 // Only ADMIN can access admin endpoints
//                 .requestMatchers(
//                         "/api/v1/admin/**"
//                 )
//                 .hasRole("ADMIN")



//                 // Only DOCTOR can access doctor endpoints
//                 .requestMatchers(
//                         "/api/v1/doctor/**"
//                 )
//                 .hasRole("DOCTOR")



//                 // Only PATIENT can access patient endpoints
//                 .requestMatchers(
//                         "/api/v1/patient/**"
//                 )
//                 .hasRole("PATIENT")



//                 // Any other request requires authentication
//                 .anyRequest()
//                 .authenticated()

//             )



//             // Remove default Spring login page
//             .formLogin(login -> login.disable())


//             // Remove basic authentication popup
//             .httpBasic(basic -> basic.disable());



//         return http.build();

//     }

// }