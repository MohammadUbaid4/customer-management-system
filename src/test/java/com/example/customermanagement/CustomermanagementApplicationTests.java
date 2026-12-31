
package com.example.customermanagement;

import com.example.customermanagement.entity.Customer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class CustomermanagementApplicationTests {

	@Autowired
	private RestTestClient restTestClient;

	private Customer createCustomer(String name, String email) {
		Customer customer = new Customer();
		customer.setName(name);
		customer.setEmail(email);
		return customer;
	}

	@Test
	void testCreateCustomer() {
		Customer customer = createCustomer("Ubaid", "ubaid@example.com");

		restTestClient.post()
				.uri("/api/customers")
				.headers(headers -> headers.setBasicAuth("user", "user123"))
				.body(customer)
				.exchange()
				.expectStatus().isOk()
				.expectBody()
				.jsonPath("$.name").isEqualTo("Ubaid")
				.jsonPath("$.email").isEqualTo("ubaid@example.com");
	}

	@Test
	void testGetAllCustomers() {
		Customer customer = createCustomer("Get All Test", "getall@example.com");

		restTestClient.post()
				.uri("/api/customers")
				.headers(headers -> headers.setBasicAuth("user", "user123"))
				.body(customer)
				.exchange()
				.expectStatus().isOk();

		restTestClient.get()
				.uri("/api/customers")
				.headers(headers -> headers.setBasicAuth("user", "user123"))
				.exchange()
				.expectStatus().isOk()
				.expectBody()
				.jsonPath("$[?(@.email == 'getall@example.com')]")
				.exists();
	}

	@Test
	void testGetCustomerById() {
		Customer customer = createCustomer("Ubaid", "getbyid@example.com");

		Long id = restTestClient.post()
				.uri("/api/customers")
				.headers(headers -> headers.setBasicAuth("user", "user123"))
				.body(customer)
				.exchange()
				.expectStatus().isOk()
				.expectBody(Customer.class)
				.returnResult()
				.getResponseBody()
				.getId();

		restTestClient.get()
				.uri("/api/customers/" + id)
				.headers(headers -> headers.setBasicAuth("user", "user123"))
				.exchange()
				.expectStatus().isOk()
				.expectBody()
				.jsonPath("$.name").isEqualTo("Ubaid");
	}

	@Test
	void testUpdateCustomer() {
		Customer customer = createCustomer("Ubaid", "update@example.com");

		Long id = restTestClient.post()
				.uri("/api/customers")
				.headers(headers -> headers.setBasicAuth("user", "user123"))
				.body(customer)
				.exchange()
				.expectStatus().isOk()
				.expectBody(Customer.class)
				.returnResult()
				.getResponseBody()
				.getId();

		Customer updatedCustomer =
				createCustomer("Updated Ubaid", "updated@example.com");

		restTestClient.put()
				.uri("/api/customers/" + id)
				.headers(headers -> headers.setBasicAuth("user", "user123"))
				.body(updatedCustomer)
				.exchange()
				.expectStatus().isOk()
				.expectBody()
				.jsonPath("$.name").isEqualTo("Updated Ubaid")
				.jsonPath("$.email").isEqualTo("updated@example.com");
	}

	@Test
	void testDeleteCustomer() {
		Customer customer = createCustomer("Ubaid", "delete@example.com");

		Long id = restTestClient.post()
				.uri("/api/customers")
				.headers(headers -> headers.setBasicAuth("user", "user123"))
				.body(customer)
				.exchange()
				.expectStatus().isOk()
				.expectBody(Customer.class)
				.returnResult()
				.getResponseBody()
				.getId();

		restTestClient.delete()
				.uri("/api/customers/" + id)
				.headers(headers -> headers.setBasicAuth("admin", "admin123"))
				.exchange()
				.expectStatus().isOk();

		restTestClient.get()
				.uri("/api/customers/" + id)
				.headers(headers -> headers.setBasicAuth("user", "user123"))
				.exchange()
				.expectStatus().isNotFound();
	}
}
