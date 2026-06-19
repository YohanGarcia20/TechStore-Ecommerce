package cl.techstore.ms_productos_bs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MsProductosBsApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsProductosBsApplication.class, args);
	}

}
