//package org.example2.prometheus;
//
//import io.micrometer.prometheusmetrics.PrometheusMeterRegistry;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
///**
// * Кастомизация и Расширяемость Prometheus
// */
//@RestController
//@RequiredArgsConstructor
//public class MetricsController {
//
//    private final PrometheusMeterRegistry registry;
//
//    @GetMapping("/actuator/prometheus")
//    public String scrape() {
//        return registry.scrape();
//    }
//}
