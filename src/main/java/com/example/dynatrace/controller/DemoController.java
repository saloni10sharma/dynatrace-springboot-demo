package com.example.dynatrace.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    private List<byte[]> memoryLeak = new ArrayList<>();

    @GetMapping("/hello")
    public String hello(){
        return "Dynatrace Demo Application";
    }

    @GetMapping("/cpu")
    public String cpuLoad() {
        long result = 0;
        for (long i = 0; i < 1000000000; i++) {
            result += i;
        }
        return "CPU Load Generated";
    }

    @GetMapping("/slow")
    public String slowApi() throws InterruptedException {

        Thread.sleep(4000);

        return "Slow API simulated";
    }

    @GetMapping("/error")
    public String error() {
        throw new RuntimeException("Simulated failure for Dynatrace");
    }

    @GetMapping("/memory")
    public String memory() {
        byte[] leak = new byte[1024 * 1024 * 10]; // 10 MB
        memoryLeak.add(leak);
        return "Memory leak simulated";
    }

}
