package com.example.movies;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// import org.springframework.web.bind.annotation.RestController;
// import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;

@SpringBootApplication
// @SpringBootApplication(exclude = {MongoAutoConfiguration.class, MongoDataAutoConfiguration.class})
/* Really old inquiry on StackOverflow somehow helped: 
https://stackoverflow.com/questions/34414367/mongo-tries-to-connect-automatically-to-port-27017localhost/34415014#34415014
https://stackoverflow.com/questions/28747909/how-to-disable-spring-data-mongodb-autoconfiguration-in-spring-boot
https://stackoverflow.com/questions/35415308/exception-in-monitor-thread-while-connecting-to-server-localhost27017-while-acc

All required me to exclude the Mongo AutoConfig classes shown above.
 */
/*
 * Wait... when I rebooted VSCode, it worked without the exception...? What the h-
 * Maybe it was the Network Access part on Mongo...? I didn't whitelist my own IP.
 * Or it might be because I chose Reload Project on the pom file instead of the Java Project...?
 * At this point I don't even know. If it works, it works.
 * Either way, I'm using an older version of spring-dotenv. You won't need to add the env. prefix on versions 3.0.0 and above.
 */
//@RestController	// Class is a RestAPI controller
public class MoviesApplication {

	public static void main(String[] args) {
		SpringApplication.run(MoviesApplication.class, args);
	}

	// @GetMapping("/root")
	// public String apiRoot() {
	// 	return "Hello World!";
	// }
	

}
