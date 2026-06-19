package cl.techstore.ms_envios_bs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MsEnviosBsApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsEnviosBsApplication.class, args);
	}

}
