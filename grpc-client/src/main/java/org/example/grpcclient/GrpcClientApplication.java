package org.example.grpcclient;

import org.example.grpcclient.service.GrpcClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GrpcClientApplication implements CommandLineRunner {
	@Autowired
	private GrpcClientService grpcClientService;

	public static void main(String[] args) {
		SpringApplication.run(GrpcClientApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		String greetMessage = grpcClientService.receiveGreeting("김경민");
		System.out.println(greetMessage);
	}
}
