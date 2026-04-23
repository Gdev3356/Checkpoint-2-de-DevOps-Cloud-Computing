package com.checkpoint2.cloudcomputing.config;

import com.checkpoint2.cloudcomputing.models.Produto;
import com.checkpoint2.cloudcomputing.repositories.ProdutoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(ProdutoRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Produto(null, "Notebook Dell", 4500.00, 10));
                repository.save(new Produto(null, "Mouse Logitech", 150.00, 50));
                repository.save(new Produto(null, "Teclado Mecânico", 320.00, 30));
                repository.save(new Produto(null, "Monitor 24\"", 1200.00, 15));
                repository.save(new Produto(null, "Headset Gamer", 280.00, 25));
                System.out.println(">>> Dados fictícios carregados com sucesso!");
            }
        };
    }
}

