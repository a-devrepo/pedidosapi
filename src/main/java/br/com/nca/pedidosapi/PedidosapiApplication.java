package br.com.nca.pedidosapi;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableRabbit
public class PedidosapiApplication {

	public static void main(String[] args) {
		SpringApplication.run(PedidosapiApplication.class, args);
	}

}
