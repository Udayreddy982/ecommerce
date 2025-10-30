package org.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class Payment {

	@Autowired
	private RestTemplate restTemplate;
	
	public Payment() {
		// TODO Auto-generated constructor stub
		System.out.println("Payment Construcotr");
	}
}
