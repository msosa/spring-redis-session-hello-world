package com.sosastudios.springredissessionhelloworld

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SpringRedisSessionHelloWorldApplication

fun main(args: Array<String>) {
	runApplication<SpringRedisSessionHelloWorldApplication>(*args)
}
