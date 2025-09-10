package inicio;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.core.userdetails.MapReactiveUserDetailsService;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.server.SecurityWebFilterChain;

import Service.UserDetailService;

@Configuration
@EnableWebFluxSecurity
@EnableReactiveMethodSecurity
public class SecurityConfig {
	
	private UserDetailService detailService;
	
	public SecurityConfig(UserDetailService detailService) {
		this.detailService = detailService;
	}

	@Bean
	public ReactiveUserDetailsService users() throws Exception{
		
		return user -> detailService.findByUsername(user);
	}
	
	@Bean
	public SecurityWebFilterChain filter(ServerHttpSecurity http) throws Exception {
		
		http.csrf(c -> c.disable())
		.authorizeExchange(auth -> 
			
			auth.pathMatchers(HttpMethod.POST,"/up").hasAnyRole("ADMIN")
			.pathMatchers(HttpMethod.DELETE,"/erase/**").hasAnyRole("ADMIN","OPERATOR")
			.pathMatchers("/products/**").authenticated()
			.anyExchange().permitAll()
					
		)
		.httpBasic(Customizer.withDefaults());
		return http.build();
	}

}
