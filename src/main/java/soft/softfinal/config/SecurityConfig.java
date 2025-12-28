package soft.softfinal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable);

        http.authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/", "/login", "/register").permitAll()
                .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/games/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/genres/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/users/register").permitAll()

                .requestMatchers("/admin/**").hasAuthority("ROLE_ADMIN")
                .requestMatchers(HttpMethod.GET, "/api/users/**").hasAuthority("ROLE_ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/users/admin-create").hasAuthority("ROLE_ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/users/*/block").hasAuthority("ROLE_ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/users/**").hasAuthority("ROLE_ADMIN")

                .requestMatchers(HttpMethod.POST, "/api/games/**").hasAuthority("ROLE_ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/genres/**").hasAuthority("ROLE_ADMIN")

                .requestMatchers(HttpMethod.POST, "/api/ratings/**").hasAnyAuthority("ROLE_REVIEWER", "ROLE_ADMIN")
                .requestMatchers(HttpMethod.GET, "/api/ratings").hasAuthority("ROLE_ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/ratings/**").hasAuthority("ROLE_ADMIN")

                .requestMatchers(HttpMethod.GET, "/api/ratings/user/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_USER", "ROLE_REVIEWER")
                .requestMatchers(HttpMethod.GET, "/api/ratings/game/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_USER", "ROLE_REVIEWER")

                .requestMatchers(HttpMethod.PUT, "/api/users/*/profile").authenticated()
                .requestMatchers(HttpMethod.PUT, "/api/users/*/change-password").authenticated()

                .anyRequest().authenticated()
        );

        http.formLogin(login -> login
                .loginPage("/login")
                .loginProcessingUrl("/entering")
                .defaultSuccessUrl("/", true)
                .failureUrl("/login?error")
                .usernameParameter("user_email")
                .passwordParameter("user_password")
        );

        http.logout(logout -> logout
                .logoutUrl("/sign-out")
                .logoutSuccessUrl("/login?logout")
                .deleteCookies("JSESSIONID")
        );

        http.exceptionHandling(exception -> exception
                .accessDeniedPage("/login?accessDenied")
        );

        http.httpBasic(basic -> {});

        return http.build();
    }
}
