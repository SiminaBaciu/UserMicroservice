package main.config;

import main.service.CustomUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.Collections;

@Configuration
@EnableWebSecurity
public class SecSecurityConfig {
    @Autowired
    private JwtAuthEntryPoint authEntryPoint;
    @Autowired
    private CustomUserService customUserService;

    public SecSecurityConfig() {
    }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setPasswordEncoder(passwordEncoder());
        provider.setUserDetailsService(customUserService);
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager() {
        return new ProviderManager(Collections.singletonList(daoAuthenticationProvider()));
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .cors().and()
                .csrf().disable()
                .exceptionHandling()
                .authenticationEntryPoint(authEntryPoint)
                .and()
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .authorizeRequests()
                .antMatchers("/auth/**").permitAll()
                .antMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                .antMatchers(HttpMethod.POST, "/animal-secured/getAllAnimalsUser").hasAnyRole("USER","ADMIN")
                .antMatchers(HttpMethod.POST, "/animal-secured/{id}").hasAnyRole("USER","ADMIN")
                .antMatchers(HttpMethod.POST, "/animal-secured/search").hasAnyRole("USER","ADMIN")
                .antMatchers(HttpMethod.POST, "/animal-secured/sortByColor").hasAnyRole("USER","ADMIN")
                .antMatchers(HttpMethod.POST, "/animal-secured/getOldestAnimal").hasAnyRole("USER","ADMIN")
                .antMatchers(HttpMethod.POST, "/animal-secured/checkBreed").hasAnyRole("USER","ADMIN")

                .antMatchers(HttpMethod.POST, "/animal-secured").hasRole("ADMIN")
                .antMatchers(HttpMethod.POST, "/animal-secured/update").hasRole("ADMIN")
                .antMatchers(HttpMethod.POST, "/animal-secured/delete").hasRole("ADMIN")
                .antMatchers(HttpMethod.POST, "/animal-secured/getAllAnimals").hasRole("ADMIN")

                .antMatchers("/notifications/**").permitAll()
                .antMatchers("/adoption-secured/**").permitAll()

                .anyRequest().authenticated();


        http.addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public AuthenticationSuccessHandler myAuthenticationSuccessHandler() {
        return new MySimpleUrlAuthenticationSuccessHandler();
    }
    @Bean
    public JwtAuthFilter jwtAuthenticationFilter() {
        return new JwtAuthFilter();
    }
}
