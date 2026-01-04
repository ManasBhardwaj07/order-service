package com.manas.microservices.order;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
@Import(TestcontainersConfiguration.class)
@SpringBootTest
class OrderServiceApplicationTests {

	@Container
	static MySQLContainer<?> mySQLContainer =
			new MySQLContainer<>("mysql:8.0.44")
					.withDatabaseName("order_service")
					.withUsername("root")
					.withPassword("mysql");

	@Test
	void contextLoads() {
		// If this fails, your Spring context or DB wiring is broken.
	}
}
