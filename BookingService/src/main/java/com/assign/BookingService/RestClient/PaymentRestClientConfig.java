package com.assign.BookingService.RestClient;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class PaymentRestClientConfig {

	@Bean
	public RestClient restclient()
	{
		return RestClient.builder().baseUrl("http://localhost:8084").build();
	}
}
