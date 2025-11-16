package com.example.monolithic.monolithic_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MonolithicAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(MonolithicAppApplication.class, args);


		 System.out.println("\n" +
                "========================================\n" +
                "  APPLICATION MONOLITHIQUE DÉMARRÉE    \n" +
                "========================================\n" +
    
                "  Product API   : http://localhost:8080/api/products\n" +
                "  ⚠️  ATTENTION : Stockage en MÉMOIRE  \n" +
                "  Les données seront PERDUES au redémarrage\n" +
                "========================================\n");
    }
}
	
