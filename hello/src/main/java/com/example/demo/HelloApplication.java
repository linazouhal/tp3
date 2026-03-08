package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.demo.entities.Produit;
import com.example.demo.repositories.ProduitsRepository;

@SpringBootApplication
public class HelloApplication implements CommandLineRunner {

    @Autowired
    private ProduitsRepository produitsRepository;

    public static void main(String[] args) {
        SpringApplication.run(HelloApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
    	produitsRepository.save(new Produit(null, "TCL", 23.00));
    	produitsRepository.save(new Produit(null, "Samsung", 23.00));

        produitsRepository.findAll().forEach(p -> {
            System.out.println(p.toString());
        });
        System.out.println("***************************");
        Produit produit = produitsRepository.findById(5).get();
        System.out.println("Recherche par nom ***************************");
        produitsRepository.findByNomContains("TCL").forEach(p -> {
            System.out.println(p.toString());
        });
        System.out.println("produit trouvé: " + produit.toString());
        System.out.println("Recherche par prix ***************************");
        produitsRepository.findByPrix(10.00).forEach(p2 -> {
            System.out.println(p2.toString());
        });

        System.out.println("Recherche par double criteres ***************************");
        produitsRepository.findByNomContainsAndPrix("p", 10.00).forEach(p3 -> {
            System.out.println(p3.toString());
        });
        produitsRepository.deleteById(9);
        System.out.println("Produit id=9 supprimé !");
        
    }
}