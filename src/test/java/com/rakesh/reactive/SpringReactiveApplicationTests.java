package com.rakesh.reactive;

import com.rakesh.reactive.services.impl.FluxServicesImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.m2;
import org.junit.jupiter.api.Test;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import reactor.util.function.Tuple2;

import java.time.Duration;

@SpringBootTest
@Slf4j
//@RequiredArgsConstructor
class SpringReactiveApplicationTests {


	@Autowired
	private FluxServicesImpl fluxServices;

//	private static final Logger logger= LoggerFactory.getLogger(SpringReactiveApplicationTests.class);

	@Test
	void contextLoads() {
	}


	@Test
	void demoTest(){
		System.out.println("Testing demo...");
		Mono<String> m1= Mono
				.just("This is the demo for spring web flux")
				.log();

		m1.subscribe(System.out::println);
	}

	@Test
	void testZipMono(){

//		zip vs withZip
//		zip combines all the given mono into a new one.
//		While zipWith combine the another new mono with the current one.
//		-------------------------------------zip-------------------------------------
		Mono<String> m1 = Mono.just("This is the first mono");
		Mono<String> m2 = Mono.just("This is the second mono");

		Mono<Tuple2<String, String>> combinedMono = Mono
				.zip(m1, m2)
				.log();

		combinedMono.subscribe(data->{
			System.out.println(data.getT1());
			System.out.println(data.getT2());
		});
//		-------------------------------------zipWith-------------------------------------
		Mono<String> m3 = Mono.just("This is the third mono");
		Mono<Tuple2<String, String>> combinedMono2 = m1
				.zipWith(m3)
				.log();
		combinedMono2.subscribe(data->{
			System.out.println(data.getT1());
			System.out.println(data.getT2());
		});
	}

	@Test
	void testErrorMono(){

		Mono<Object> errorMono = Mono.error(new Exception("This is a exception"));

		Mono<Object> testingMono = Mono
				.just("Testing mono")
				.then(errorMono)
				.log();
		testingMono.subscribe(
				System.out::println
		);
	}

	@Test
	void testMapMono(){

		Mono<String> m1 = Mono.just("This is for testing the map method of mono.");
		Mono<String> mappedMono = m1.map(String::toUpperCase);
		mappedMono.subscribe(System.out::println);

		System.out.println("Testing flat map...");

		Mono<String[]> flatMapMono = m1.flatMap(value -> Mono.just(value.split(" ")));
		flatMapMono.subscribe(data->{
			for (String s: data){
				System.out.println(s);
			}
		});

		System.out.println("Testing flat map many...");

		Flux<String> flatMapMany = m1
				.flatMapMany(value -> Flux.just(value.split(" ")))
				.log();
		flatMapMany.subscribe(new Subscriber<String>() {
			@Override
			public void onSubscribe(Subscription subscription) {
				System.out.println("Subscribed...");
			}

			@Override
			public void onNext(String s) {
				System.out.println(s);
			}

			@Override
			public void onError(Throwable throwable) {
				System.out.println(throwable.getMessage());
			}

			@Override
			public void onComplete() {
				System.out.println("Completed...");
			}
		});

		flatMapMany
//				.doOnSubscribe(s -> System.out.println("Subscribed..."))
				.doOnNext(System.out::println)
				.doOnComplete(() -> System.out.println("Completed..."))
				.blockLast();

		System.out.println("Testing for compactWith() method...");

//		logger.info();

		Mono<String> m2 = Mono.just("Rakesh Roshan");
		Flux<String> concatFlux = m1
				.concatWith(m2);
//				.log();

		concatFlux.subscribe(System.out::println);
	}


	@Test
	void testDelayWithInMono() throws InterruptedException {

		Mono<String> m1 = Mono.just("Testing mono 1...");
		Mono<String> m2 = Mono.just("Testing mono 2...");

		Flux<String> stringFlux = m1
				.concatWith(m2)
				.delayElements(Duration.ofMillis(1000))
				.log();

		System.out.println(Thread.currentThread().getName()+ " is running...");

		stringFlux.subscribe(data->{
			System.out.println(data);
			System.out.println(Thread.currentThread().getName());
		});

		Thread.sleep(3000);

		System.out.println(Thread.currentThread().getName()+" is terminated...");


	}

	@Test
	void testFlux(){

		Flux<String> f1 = fluxServices.simpleFlux();

		f1.subscribe(System.out::println);

		Flux<String> f2 = fluxServices.listFlux();

		f2.subscribe(System.out::println);

	}

// Verify flux.
	@Test
	void verifyFlux(){

		Flux<Void> voidFlux = fluxServices.blankFlux();

		StepVerifier.create(voidFlux)
				.expectNextCount(0)
				.verifyComplete();

		Flux<String> filterFlux = fluxServices.filterFlux();

		StepVerifier.create(filterFlux)
				.expectNextCount(2)
				.verifyComplete();


	}

//	Filter method.

}
