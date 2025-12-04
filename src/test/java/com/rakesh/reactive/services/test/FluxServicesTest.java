package com.rakesh.reactive.services.test;

import com.rakesh.reactive.services.impl.FluxServicesImpl;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.DisabledIfEnvironmentVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class FluxServicesTest {


    @Autowired
    private FluxServicesImpl fluxServices;


    @BeforeAll
    static void setup(){
        System.out.println("Initial setup...");
    }


    @BeforeEach
    void testInitial(){
        System.out.println("Test setup...");
    }

    @AfterEach
    void testTearDown(){
        System.out.println("Closing test...");
    }

    @Test
    @DisplayName("Transform Tester")
    @Order(-1)
    void testTransform(){
        Flux<String> transformFlux = fluxServices.transformFlux();
        transformFlux.subscribe(System.out::println);
    }

    @Test
//    @Disabled("This is disabled for a short time...")
    @DisabledIfEnvironmentVariable(named = "Switch", matches = "Off")
    @Order(1)
    void testTransformWithLogs(){
        Flux<String> log = fluxServices.transformFlux().log();

        log.subscribe(System.out::println);
    }

    @AfterAll
    static void tearDown(){
        System.out.println("Closing...");
    }

}