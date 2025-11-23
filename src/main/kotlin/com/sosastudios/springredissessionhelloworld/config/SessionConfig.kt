package com.sosastudios.springredissessionhelloworld.config

import org.slf4j.LoggerFactory
import org.springframework.beans.factory.BeanClassLoaderAware
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer
import org.springframework.data.redis.serializer.RedisSerializer
import org.springframework.security.jackson.SecurityJacksonModules
import tools.jackson.databind.json.JsonMapper

@Configuration
class SessionConfig : BeanClassLoaderAware {

	private val logger = LoggerFactory.getLogger(SessionConfig::class.java)
	private lateinit var loader: ClassLoader

	@Bean
	fun springSessionDefaultRedisSerializer(): RedisSerializer<Any> {
		return GenericJacksonJsonRedisSerializer(objectMapper())
	}

	private fun objectMapper(): JsonMapper {
		val modules = SecurityJacksonModules.getModules(loader)

		logger.info("Using SecurityJackson2Modules: {}", modules)
		return JsonMapper
			.builder()
			.addModules(modules)
			.build()
	}

	override fun setBeanClassLoader(classLoader: ClassLoader) {
		this.loader = classLoader
	}

}