package com.travelsphere;

import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.theme.Theme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Theme("travelsphere")
public class TravelSphereApplication implements AppShellConfigurator {
    public static void main(String[] args) {
        SpringApplication.run(TravelSphereApplication.class, args);
    }
}
