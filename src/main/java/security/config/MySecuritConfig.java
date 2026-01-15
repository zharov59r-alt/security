package security.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class MySecuritConfig  {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests((authorize) -> authorize
                        .requestMatchers("/").hasAnyRole("EMPLOYEE", "HR", "MANAGER")
                        .requestMatchers("/hr_info").hasRole("HR")
                        .requestMatchers("/manager_info").hasRole("MANAGER")
                        .anyRequest().authenticated())
                .formLogin(withDefaults());

        return http.build();
    }

    @Autowired
    private DataSource dataSource;


    @Bean
    public UserDetailsService userDetailsService() {

        JdbcUserDetailsManager users = new JdbcUserDetailsManager(dataSource);

        return users;
    }

/*
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();
        manager.createUser(User.withUsername("employee")
                .password(encoder.encode("employee"))
                .roles("EMPLOYEE")
                .build());
        manager.createUser(User.withUsername("hr")
                .password(encoder.encode("hr"))
                .roles("HR")
                .build());
        manager.createUser(User.withUsername("manager")
                .password(encoder.encode("manager"))
                .roles("MANAGER", "HR")
                .build());
        return manager;
    }
*/

}
