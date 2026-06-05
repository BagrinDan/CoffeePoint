package com.example.demo.service.proxy;


import com.example.demo.service.factory.CoffeeServiceImpl;
import com.example.demo.service.factory.factories.CoffeeFlyweight;
import com.example.demo.service.factory.CoffeeService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class CoffeeConfig {

    @Bean
    public CoffeeServiceImpl coffeeServiceImpl(CoffeeFlyweight producer) {
        return new CoffeeServiceImpl(producer); // Реальный объект
    }

    @Bean
    @Primary
    public CoffeeService coffeeService(CoffeeServiceImpl coffeeServiceImpl) {
        return new ProxyCoffee(coffeeServiceImpl);
    }
}
