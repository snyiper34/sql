package com.example.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.stream.Stream;

@RestController
public class InfoController {

    private static final Logger logger = LoggerFactory.getLogger(InfoController.class);


    @Value("${server.port}")
    private int serverPort;

    @GetMapping("/port")
    public int getPort() {
        logger.info("Was invoked method for get server port");
        logger.debug("Returning server port: {}", serverPort);
        return serverPort;
    }

    @GetMapping("/sum")
    public ResponseEntity<Integer> getParallelSum() {
        logger.info("Was invoked method for get parallel sum");
        long startTime = System.currentTimeMillis();

        int sum = Stream.iterate(1, a -> a + 1)
                .limit(1_000_000)
                .parallel()
                .reduce(0, Integer::sum);

        long endTime = System.currentTimeMillis();
        logger.debug("Sum calculated in {} ms", (endTime - startTime));

        return ResponseEntity.ok(sum);
    }
}