package com.example.demo.config;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class ReactiveLoggingAspect {

    private final ObjectMapper objectMapper;

    @Around("execution(* com.example.demo..*(..))")
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {

        String requestId = UUID.randomUUID().toString();

        long start = System.nanoTime();

        MethodSignature signature =
                (MethodSignature) joinPoint.getSignature();

        String method =
                signature.getDeclaringType().getSimpleName()
                        + "." + signature.getName();

        Map<String, Object> parameters =
                getParameters(signature, joinPoint.getArgs());

        log.info("""
                
                =========================================================
                RequestId : {}
                Method    : {}
                Parameters:
                {}
                =========================================================
                """,
                requestId,
                method,
                pretty(parameters));

        Object result = joinPoint.proceed();

        if (result instanceof Mono<?> mono) {

        	this.printMono(mono, requestId, start, method);

        }

        if (result instanceof Flux<?> flux) {

            this.printFlux(flux, requestId, start, method);

        }

        return result;
    }
    
    private Mono<?> printMono (Mono<?> mono, String requestId, long start, String method){
    	 return mono

                 .doOnSubscribe(subscription ->
                         log.info("[{}] START {}", requestId, method))

                 .doOnNext(response ->
                         log.info("""
                                 
                                 =========================================================
                                 RequestId : {}
                                 Method    : {}
                                 Response:
                                 {}
                                 =========================================================
                                 """,
                                 requestId,
                                 method,
                                 pretty(response)))

                 .doOnError(error ->
                         log.error("""
                                 
                                 =========================================================
                                 RequestId : {}
                                 Method    : {}
                                 ERROR      : {}
                                 =========================================================
                                 """,
                                 requestId,
                                 method,
                                 error.getMessage(),
                                 error))

                 .doFinally(signal -> {

                     long duration =
                             TimeUnit.NANOSECONDS.toMillis(
                                     System.nanoTime() - start);

                     log.info("""
                             
                             =========================================================
                             RequestId : {}
                             Method    : {}
                             Signal    : {}
                             Duration  : {} ms
                             =========================================================
                             """,
                             requestId,
                             method,
                             signal,
                             duration);

                 });
    }
    
    private Flux<?> printFlux (Flux<?> flux, String requestId, long start, String method){
    	return flux

                .doOnSubscribe(subscription ->
                        log.info("[{}] START {}", requestId, method))

                .doOnNext(item ->
                        log.info("[{}] ITEM : {}",
                                requestId,
                                pretty(item)))

                .doOnError(error ->
                        log.error("[{}] ERROR : {}",
                                requestId,
                                error.getMessage(),
                                error))

                .doFinally(signal -> {

                    long duration =
                            TimeUnit.NANOSECONDS.toMillis(
                                    System.nanoTime() - start);

                    log.info("[{}] FINISH [{}] {} ms",
                            requestId,
                            signal,
                            duration);

                });
    }

    private Map<String, Object> getParameters(
            MethodSignature signature,
            Object[] args) {

        String[] names = signature.getParameterNames();

        Map<String, Object> map = new LinkedHashMap<>();

        for (int i = 0; i < names.length; i++) {

            map.put(names[i], args[i]);

        }

        return map;
    }

    private String pretty(Object object) {

        try {

            return objectMapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(object);

        } catch (JsonProcessingException e) {

            return String.valueOf(object);

        }

    }

}