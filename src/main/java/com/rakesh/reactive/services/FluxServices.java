package com.rakesh.reactive.services;

import reactor.core.publisher.Flux;

public interface FluxServices {

    Flux<String> simpleFlux();

    Flux<String> listFlux();

    Flux<Void> blankFlux();

    Flux<String> filterFlux();

    Flux<String> transformFlux();



}
