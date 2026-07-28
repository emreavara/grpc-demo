package com.avara.grpc;

import static org.yaml.snakeyaml.nodes.Tag.STR;

import com.avara.grpc.service.StockClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class GrpcApplication implements CommandLineRunner {

	private final StockClientService stockClientService;

	public static void main(String[] args) {
		SpringApplication.run(GrpcApplication.class, args);
	}

	public void run(String... args) throws Exception {
		System.out.println("Response: " + stockClientService.getStockPrice("CHF"));
	}
}
