package cifpfbmoll.xavier.daw.dwes2627;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
class SeguretatConfig {
    @Bean
    SecurityFilterChain filtre(HttpSecurity http) throws Exception {
        return http
            .authorizeHttpRequests(a -> a
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/privat/**").authenticated()
                .anyRequest().permitAll())
            .formLogin(f -> f.loginPage("/login").permitAll())
            .logout(l -> l.logoutSuccessUrl("/login?logout"))
            .build();
    }

    @Bean
    UserDetailsService usuaris() { // només per a pràctiques
        return new InMemoryUserDetailsManager(
            User.withUsername("anna").password("{noop}1234").roles("USER").build(),
            User.withUsername("admin").password("{noop}1234").roles("ADMIN").build());
    }
}
