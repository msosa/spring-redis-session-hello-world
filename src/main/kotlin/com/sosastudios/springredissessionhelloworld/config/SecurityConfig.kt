package com.sosastudios.springredissessionhelloworld.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.web.server.ServerHttpSecurity
import org.springframework.security.web.server.SecurityWebFilterChain

@Configuration
class SecurityConfig {
	@Bean
	fun configureMine(
		httpSecurity: ServerHttpSecurity,
	): SecurityWebFilterChain {
		httpSecurity.authorizeExchange {
			it.anyExchange().authenticated()
		}.oauth2Login {}
		return httpSecurity.build()
	}
}

