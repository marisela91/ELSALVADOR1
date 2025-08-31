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

        // Consulta para obtener usuario y clave
        users.setUsersByUsernameQuery(
                "SELECT email, clave, 1 as enabled FROM Usuario WHERE email = ?"
        );

        // Consulta para obtener roles del usuario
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
                // Archivos estáticos libres
                .requestMatchers("/assets/**", "/css/**", "/js/**").permitAll()

                // Páginas públicas
                .requestMatchers("/", "/privacy", "/terms", "/registro").permitAll()

                // Rutas abiertas para pruebas (sin login)
                .requestMatchers("/usuarios/**").permitAll()
                .requestMatchers("/roles/**").permitAll()
                .requestMatchers("/servicios/**").permitAll()

                // Rutas protegidas por rol (cuando quieras activar seguridad)
                .requestMatchers("/admin/**").hasAuthority("admin")
                .requestMatchers("/profesionales/**").hasAnyAuthority("admin", "profesional")
                .requestMatchers("/clientes/**").hasAnyAuthority("admin", "cliente")

                // Todo lo demás requiere autenticación
                .anyRequest().authenticated()
        );

        // Configuración del login
        http.formLogin(form -> form
                .loginPage("/login")
                .permitAll()
        );

        // Logout accesible a todos
        http.logout(logout -> logout.permitAll());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
