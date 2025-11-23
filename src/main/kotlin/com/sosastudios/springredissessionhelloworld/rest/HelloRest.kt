package com.sosastudios.springredissessionhelloworld.rest

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HelloRest {

	@GetMapping
	fun hello() = "Hello World!"
}