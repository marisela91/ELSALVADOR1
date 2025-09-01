package TELO.ELSALVADOR1.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
public class DatabaseWebSecurity {

    @Bean
    public UserDetailsManager customUsers(DataSource dataSource) {
        JdbcUserDetailsManager users = new JdbcUserDetailsManager(dataSource);

        users.setUsersByUsernameQuery(
                "SELECT email, clave, 1 as enabled FROM Usuario WHERE email = ?"
        );

        users.setAuthoritiesByUsernameQuery(
                "SELECT u.email, r.NombreRol " +
                        "FROM UsuarioRol ur " +
                        "INNER JOIN Usuario u ON u.UsuarioID = ur.UsuarioID " +
                        "INNER JOIN Rol r ON r.RolID = ur.RolID " +
                        "WHERE u.email = ?"
        );

        return users;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(authorize -> authorize
                // Archivos estáticos
                .requestMatchers("/assets/**", "/css/**", "/js/**").permitAll()

                // Páginas públicas
                .requestMatchers("/", "/privacy", "/terms", "/registro", "/login").permitAll()

                // Formularios abiertos para pruebas
                .requestMatchers("/usuarios/**").permitAll()
                .requestMatchers("/roles/**").permitAll()
                .requestMatchers("/servicios/**").permitAll()
                .requestMatchers("/profesionales/**").permitAll()
                .requestMatchers("/clientes/**").permitAll()

                // Panel admin protegido
                .requestMatchers("/admin/**").hasAuthority("admin")

                // Todo lo demás requiere login
                .anyRequest().authenticated()
        );

        http.formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/admin/panel", true)
                .permitAll()
        );

        http.logout(logout -> logout
                .logoutSuccessUrl("/")
                .permitAll()
        );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
