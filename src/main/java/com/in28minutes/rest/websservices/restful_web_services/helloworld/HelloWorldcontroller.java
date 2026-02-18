package com.in28minutes.rest.websservices.restful_web_services.helloworld;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HelloWorldcontroller {
	@RequestMapping(method = RequestMethod.GET,path="/hello-world")
	public String hellowWorld() {
		return "Hello World";
	}
}


