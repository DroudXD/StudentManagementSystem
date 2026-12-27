package com.example.student_service.config;

import com.example.student_service.client.CourseClient;

import org.springframework.cloud.client.loadbalancer.reactive.LoadBalancedExchangeFilterFunction;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class WebClientConfig {

    private final LoadBalancedExchangeFilterFunction filterFunction;

    // Approved addition for Zipkin trace propagation
    private final WebClient.Builder builder;

    public WebClientConfig(
            LoadBalancedExchangeFilterFunction filterFunction,
            WebClient.Builder builder) {

        this.filterFunction = filterFunction;
        this.builder = builder;
    }

    @Bean
    public WebClient courseWebClient() {

        return builder
                .baseUrl("http://course-service")
                .filter(filterFunction)
                .build();
    }

    @Bean
    public CourseClient courseClient() {

        WebClientAdapter adapter =
                WebClientAdapter.create(courseWebClient());

        HttpServiceProxyFactory factory =
                HttpServiceProxyFactory.builder()
                        .exchangeAdapter(adapter)
                        .build();

        return factory.createClient(CourseClient.class);
    }
}