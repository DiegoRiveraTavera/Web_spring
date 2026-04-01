    package com.example.demo.security;

    import org.springframework.context.annotation.Bean;
    import org.springframework.context.annotation.Configuration;
    import org.springframework.security.config.annotation.web.builders.HttpSecurity;
    import org.springframework.security.web.SecurityFilterChain;
    import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

    @Configuration
    public class WebConfig implements WebMvcConfigurer {

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
            http
                    .authorizeHttpRequests((authz) -> {
                        authz.requestMatchers("/", "/login","/email/enviar", "/email/form", "/directorio/tabla", "/anexos/tabla","/Video/video.mp4", "/ofertaEducativa").permitAll()
                        .requestMatchers(
                            //Oferta Educativa
                            "/consola/oferta-list", "/ofertaEducativa/tabla", "/consola/ofertaEducativa/add", "/consola/ofertaEducativa/save", "/consola/ofertaEducativa/edit/*", 
                            //Anexos
                            "/consola/anexos/add", "/consola/anexos/save", "/consola/anexos/edit/*", "/consola/anexos/delete/*",
                            //Directorio
                            "/consola/directorio/tabla/form", "/consola/directorio/save", "/consola/directorio/eliminar/*", "/consola/directorio/editar/*"
                        ).hasRole("ADMIN")
                        .requestMatchers("/consola/divisiones/tabla").hasAnyRole("ADMIN","COORDI")
                        
                       // .requestMatchers("/email/**").hasAnyRole("ADMIN", "COORDI")

                                .anyRequest().authenticated();
            }
        )
        .formLogin((form) -> form
        .loginPage("/login")
        .permitAll()
        )
.logout(logout -> logout.permitAll())
        .exceptionHandling(ex -> ex
            .accessDeniedPage("/login") // redirige al login en caso de 403
        );
                return http.build();
        }

    }
