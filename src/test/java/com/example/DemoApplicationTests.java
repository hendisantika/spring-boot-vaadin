package com.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class DemoApplicationTests {

    @Autowired
    private CustomerService customerService;

    @Test
    void contextLoads() {
        assertThat(customerService).isNotNull();
    }

    @Test
    void findAllReturnsSeededCustomers() {
        assertThat(customerService.findAll())
                .hasSize(5)
                .extracting(Customer::getFirstName)
                .contains("Naruto", "Sasuke");
    }

}
