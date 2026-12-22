@SpringBootApplication
public class CarApiApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(CarApiApplication.class, args);
	}

	@Override
	protected SpringApplicationBuilder configure(
			SpringApplicationBuilder application) {
		return application.sources(CarApiApplication.class);
	}
}