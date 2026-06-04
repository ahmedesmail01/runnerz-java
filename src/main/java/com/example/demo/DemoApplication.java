package com.example.demo;

import com.example.demo.run.Location;
import com.example.demo.run.Run;
import com.example.demo.user.User;
import com.example.demo.user.UserRestClient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import com.example.demo.foo.bar.WelcomeMessage;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@SpringBootApplication
public class DemoApplication {
	private static final Logger log = LoggerFactory.getLogger(DemoApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);

		// var welcomeMessage = new WelcomeMessage();
		// System.out.println(welcomeMessage.getWelcomeMessage());

	}

	@Bean
	public org.springframework.web.client.RestClient.Builder restClientBuilder() {
		return org.springframework.web.client.RestClient.builder();
	}

	@Bean
	UserRestClient userHttpClient() {
		RestClient restClient = RestClient.create("https://jsonplaceholder.typicode.com/");
		HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(RestClientAdapter.create(restClient))
				.build();
		return factory.createClient(UserRestClient.class);
	}

	@Bean
	CommandLineRunner runner(UserRestClient client) {
		return args -> {
			try {
				List<User> users = client.findAll();
				System.out.println(users);
			} catch (Exception e) {
				log.warn("Could not fetch users from external API: " + e.getMessage());
				log.info("Printing mock users fallback due to network failure:");
				List<User> mockUsers = List.of(
						new User(1, "Leanne Graham", "Bret", "Sincere@april.biz", null, "1-770-736-8031 x56442",
								"hildegard.org", null),
						new User(2, "Ervin Howell", "Antonette", "Shanna@melissa.tv", null, "010-692-6593 x09125",
								"anastasia.net", null));
				System.out.println(mockUsers);
			}
		};
	}

}
