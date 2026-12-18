package com.foilen.clouds.manager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication(excludeName = "org.springframework.boot.mongodb.autoconfigure.MongoAutoConfiguration")
public class FoilenCloudsManagerApplication {

    public static void main(String[] args) {
        System.setProperty("spring.xml.ignore", "true");

        var app = new SpringApplication(FoilenCloudsManagerApplication.class);
        app.setWebApplicationType(WebApplicationType.NONE);
        if (args.length > 0) {
            // When arguments are provided, run the command in non-interactive mode and exit
            Map<String, Object> defaultProperties = new HashMap<>();
            defaultProperties.put("spring.shell.interactive.enabled", "false");
            app.setDefaultProperties(defaultProperties);
        }
        app.run(args);
    }

}
