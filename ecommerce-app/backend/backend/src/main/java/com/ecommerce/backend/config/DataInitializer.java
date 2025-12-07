package com.ecommerce.backend.config;

import com.ecommerce.backend.model.Category;
import com.ecommerce.backend.model.Product;
import com.ecommerce.backend.repository.CategoryRepository;
import com.ecommerce.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    
    @Override
    public void run(String... args) {
        if (categoryRepository.count() == 0) {
            
            Category tennis = new Category(null, "Tennis", "Équipement et accessoires de tennis", "🎾");
            Category football = new Category(null, "Football", "Équipement et accessoires de football", "⚽");
            Category basketball = new Category(null, "Basketball", "Équipement et accessoires de basketball", "🏀");
            
            categoryRepository.saveAll(List.of(tennis, football, basketball));
            
            //produits pour tennis
            Product raquette1 = new Product(null, "Raquette Wilson Blade", 
                "Raquette de tennis professionnelle Wilson", 
                new BigDecimal("189.99"), 15, 
                "http://localhost:8082/images/Products/raquette-wilson.webp", 
                tennis, true);
            
            Product raquette2 = new Product(null, "Raquette Yonex", 
                "Raquette professionelle de tennis concu aux joueurs avancees", 
                new BigDecimal("169.99"), 50, 
                "http://localhost:8082/images/Products/raquette-yonex.webp", 
                tennis, true);

            Product raquette3 = new Product(null, "Raquette Head", 
                "Raquette de tennis professionnelle Head", 
                new BigDecimal("209.99"), 15, 
                "http://localhost:8082/images/Products/raquette-head.webp", 
                tennis, true);   

            Product raquette4 = new Product(null, "Raquette Babolat Pure Aero", 
                "Raquette de tennis professionnelle Babolat", 
                new BigDecimal("189.99"), 15, 
                "http://localhost:8082/images/Products/raquette-babolat.webp", 
                tennis, true);    
            
            Product chaussureTennis = new Product(null, "Chaussure de Tennis Asics", 
                "Chaussure de Tennis professionelle concu aux differents types de terrains", 
                new BigDecimal("149.99"), 15, 
                "http://localhost:8082/images/Products/chaussure-tennis.webp", 
                tennis, true);    
            
            // produits pour Football
            Product Maillot1 = new Product(null, "Maillot de football adidas", 
                "Maillot professionnelle de football", 
                new BigDecimal("89.99"), 30, 
                "http://localhost:8082/images/Products/maillot-adidas.webp", 
                football, true);

            Product Maillot2 = new Product(null, "Maillot de football LA", 
                "Maillot de football LA", 
                new BigDecimal("79.99"), 30, 
                "http://localhost:8082/images/Products/maillot-la.webp", 
                football, true);    
            
            Product chaussuresFoot1 = new Product(null, "Chaussures de football f50 adidas", 
                "Chaussures de football professionelle", 
                new BigDecimal("229.99"), 50, 
                "http://localhost:8082/images/Products/chaussure-f50.webp", 
                football, true);

            Product chaussuresFoot2 = new Product(null, "Chaussures de football nike Mbape", 
                "Chaussures de football professionelle utilise par Kylian Mbape", 
                new BigDecimal("259.99"), 50, 
                "http://localhost:8082/images/Products/chaussure-mbape.webp", 
                football, true);
                
            Product chaussuresFoot3 = new Product(null, "Chaussures de football adidas de Yamal", 
                "Chaussures de football professionelle utilise par Lamine Yamal", 
                new BigDecimal("229.99"), 50, 
                "http://localhost:8082/images/Products/adidas-lamine.webp", 
                football, true);
            
            // Créer des produits pour Basketball
            Product ballonBasket = new Product(null, "Ballon Molten", 
                "Ballon de basketball Molten professionelle", 
                new BigDecimal("79.99"), 25, 
                "http://localhost:8082/images/Products/ballon-basket.jpg", 
                basketball, true);

            Product casquette = new Product(null, "Casquette Lakers", 
                "Casquette de basketball Lakers", 
                new BigDecimal("39.99"), 25, 
                "http://localhost:8082/images/Products/casquette-lakers.jpg", 
                basketball, true);
            
            Product chaussureBasket1 = new Product(null, "Chaussure de Basket", 
                "Chaussure de Basketball professionelle", 
                new BigDecimal("129.99"), 25, 
                "http://localhost:8082/images/Products/chaussure-basket.webp", 
                basketball, true);
            
            Product chaussureBasket2 = new Product(null, "Chaussure de Basket", 
                "Chaussure de Basket pour enfant", 
                new BigDecimal("79.99"), 25, 
                "http://localhost:8082/images/Products/chaussure-enfant.avif", 
                basketball, true);
            
            Product chaussureBasket3 = new Product(null, "Chaussure de Basket Pro", 
                "Chaussure de Basket professionnelle", 
                new BigDecimal("139.99"), 25, 
                "http://localhost:8082/images/Products/chaussure-3.jpg", 
                basketball, true);
            
            productRepository.saveAll(List.of(
                raquette1, raquette2, raquette3, raquette4, chaussureTennis,
                chaussuresFoot1, chaussuresFoot2, chaussuresFoot3, Maillot1, Maillot2,
                ballonBasket, casquette, chaussureBasket1, chaussureBasket2, chaussureBasket3
            ));
            
            System.out.println("✅ " + productRepository.count() + " produits initialisés avec succès!");
        }
    }
}