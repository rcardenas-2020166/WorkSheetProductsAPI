package com.rodrigocardenas.umg.apiprogramacion.client;

import java.util.Map;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductApiClient {

	private final RestTemplate restTemplate;

	public ProductApiClient(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}

    public void demoCalls() {
        String base = "http://localhost:8081/api/products";

		try {
			System.out.println("[HTTP] GET products");
			String list = restTemplate.getForObject(base, String.class);
			System.out.println("[HTTP] Response: " + list);

			System.out.println("[HTTP] POST create product");
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			String body = "{\"name\":\"Keyboard\",\"price\":99.9,\"active\":\"Y\"}";
			HttpEntity<String> req = new HttpEntity<>(body, headers);
			ResponseEntity<Map<String, Object>> resp = restTemplate.exchange(
					base,
					HttpMethod.POST,
					req,
					new ParameterizedTypeReference<Map<String, Object>>() {}
			);
			Map<String, Object> created = resp.getBody();
			System.out.println("[HTTP] Created: " + created);

			Object id = created.get("product_id");

			System.out.println("[HTTP] GET by id " + id);
			String byId = restTemplate.getForObject(base + "/" + id, String.class);
			System.out.println("[HTTP] Product: " + byId);
		} catch (Exception e) {
			System.out.println("[HTTP] Error en cliente de productos: " + e.getMessage());
		}
	}
}





