package cl.techstore.ms_productos_bff;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MsProductosBffApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsProductosBffApplication.class, args);
	}

}
