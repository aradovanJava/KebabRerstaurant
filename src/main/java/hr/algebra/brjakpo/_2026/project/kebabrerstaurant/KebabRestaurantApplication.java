package hr.algebra.brjakpo._2026.project.kebabrerstaurant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class KebabRestaurantApplication {

    public static String API_KEY = "";

    public static void main(String[] args) {
        String api_key = args[0];
        API_KEY = api_key;
        SpringApplication.run(KebabRestaurantApplication.class, args);
    }

}
