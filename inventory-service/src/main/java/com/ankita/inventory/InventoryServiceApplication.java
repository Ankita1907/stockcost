package com.ankita.inventory;

import java.util.TimeZone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        // Run the JVM in UTC. Servers should store and process time in UTC and convert only for display.
        // (Also fixes: Postgres rejects Windows' legacy zone name "Asia/Calcutta" when the app connects.)
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        SpringApplication.run(InventoryServiceApplication.class, args);
    }
}
