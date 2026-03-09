package com.varyon.api.config;

import com.varyon.api.product.Product;
import com.varyon.api.product.ProductRepository;
import com.varyon.api.product.StoreType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.List;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    @Bean
    @Profile("dev")
    public CommandLineRunner seedData(ProductRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                log.info("Database already seeded, skipping.");
                return;
            }

            log.info("Seeding database with initial products...");

            repository.saveAll(List.of(
                Product.builder()
                    .name("Smartphone Samsung Galaxy A55")
                    .store(StoreType.AMAZON)
                    .storeLabel("amazon")
                    .link("https://amzn.to/example1")
                    .image("https://placehold.co/200x200/fce7f3/333?text=Smartphone")
                    .alt("Smartphone Samsung Galaxy A55")
                    .description(List.of(
                        "Tela Super AMOLED 6.6\" FHD+",
                        "Bateria 5000mAh com carregamento rápido",
                        "Câmera tripla 50MP + 12MP + 5MP"
                    ))
                    .youtubeIds(List.of("AZkEf0M0UGc", "dQw4w9WgXcQ"))
                    .tags(List.of("smartphone", "samsung", "celular", "android"))
                    .category("Eletrônicos")
                    .build(),

                Product.builder()
                    .name("Carro RC Offroad 4x4")
                    .store(StoreType.MERCADO)
                    .storeLabel("mercado livre")
                    .link("https://mercadolivre.com.br/example2")
                    .image("https://placehold.co/200x200/f0f0f0/333?text=RC+Car")
                    .alt("Carro RC Offroad 4x4")
                    .description(List.of(
                        "Controle remoto com alcance 50m",
                        "Suspensão ajustável 4x4",
                        "Bateria recarregável inclusa"
                    ))
                    .youtubeIds(List.of("dQw4w9WgXcQ"))
                    .tags(List.of("brinquedo", "rc", "carro", "offroad"))
                    .category("Brinquedos")
                    .build(),

                Product.builder()
                    .name("Auriculares Bluetooth Pro")
                    .store(StoreType.AMAZON)
                    .storeLabel("amazon")
                    .link("https://amzn.to/example3")
                    .image("https://placehold.co/200x200/e0f2fe/333?text=Auriculares")
                    .alt("Auriculares Bluetooth Pro")
                    .description(List.of(
                        "Cancelamento ativo de ruído",
                        "Autonomia 30h com case",
                        "Conexão multipoint (2 dispositivos)"
                    ))
                    .youtubeIds(List.of("AZkEf0M0UGc"))
                    .tags(List.of("auriculares", "fone", "bluetooth", "audio"))
                    .category("Eletrônicos")
                    .build(),

                Product.builder()
                    .name("Tablet Xiaomi Pad 6")
                    .store(StoreType.MERCADO)
                    .storeLabel("mercado livre")
                    .link("https://mercadolivre.com.br/example4")
                    .image("https://placehold.co/200x200/dcfce7/333?text=Tablet")
                    .alt("Tablet Xiaomi Pad 6")
                    .description(List.of(
                        "Tela 11\" 2.8K 144Hz",
                        "Processador Snapdragon 870",
                        "8GB RAM + 256GB armazenamento"
                    ))
                    .youtubeIds(List.of("dQw4w9WgXcQ", "AZkEf0M0UGc"))
                    .tags(List.of("tablet", "xiaomi", "android", "tela grande"))
                    .category("Eletrônicos")
                    .build()
            ));

            log.info("Seeded {} products.", repository.count());
        };
    }
}
