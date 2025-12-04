package com.rakesh.reactive.services.impl;

import com.rakesh.reactive.services.FluxServices;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.function.Function;

@Service
//@NoArgsConstructor
//@AllArgsConstructor
//@RequiredArgsConstructor

public class FluxServicesImpl implements FluxServices {
    @Override

    public Flux<String> simpleFlux() {
        return Flux.just("Rakesh","Roshan","Ravi").log();
    }

    @Override
    public Flux<String> listFlux() {
        List<String> fruitsList= List.of("Mango","Apple","Banana","Grapes");

        return Flux.fromIterable(fruitsList);
    }

    @Override
    public Flux<Void> blankFlux() {
        return Flux.empty();
    }

    @Override
    public Flux<String> filterFlux() {
        List<String> fruitsList= List.of("Mango","Apple","Banana","Grapes");

//        Flux.fromIterable(fruitsList);

        return Flux
                .fromIterable(fruitsList)
                .filter(item->item.length()>5);

    }

    @Override
    public Flux<String> transformFlux() {
        Function<Flux<String>,Flux<String>> funInterface= name-> name
                .map(String::toUpperCase)
                .filter(s->s.length()>5);
        return listFlux().transform(funInterface);
    }

}
