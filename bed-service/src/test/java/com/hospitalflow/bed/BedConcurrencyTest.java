
package com.hospitalflow.bed;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BedConcurrencyTest {

    @Autowired
    private BedService bedService;

    @Autowired
    private BedRepository bedRepository;

    @Test
    void shouldAllocateOneBedToOnlyOneConcurrentRequest() throws Exception {

        String bedNumber = "TEST-" + UUID.randomUUID();

        bedRepository.save(new Bed(bedNumber, "CONCURRENCY_TEST"));

        int numberOfThreads = 10;

        ExecutorService executor =
                Executors.newFixedThreadPool(numberOfThreads);

        CountDownLatch ready = new CountDownLatch(numberOfThreads);
        CountDownLatch start = new CountDownLatch(1);

        List<Future<Boolean>> results = new ArrayList<>();

        try {
            for (int i = 0; i < numberOfThreads; i++) {

                results.add(executor.submit(() -> {
                    ready.countDown();
                    start.await();

                    try {
                        bedService.allocateBed("CONCURRENCY_TEST");
                        return true;
                    } catch (BedUnavailableException ex) {
                        return false;
                    }
                }));
            }

            assertTrue(ready.await(10, TimeUnit.SECONDS));

            // Release all threads at approximately the same time.
            start.countDown();

            int successfulAllocations = 0;

            for (Future<Boolean> result : results) {
                if (result.get(20, TimeUnit.SECONDS)) {
                    successfulAllocations++;
                }
            }

            assertEquals(1, successfulAllocations,
                    "Only one request should allocate the available bed");

            System.out.println(
                    "Successful allocations: " + successfulAllocations);
            System.out.println(
                    "Rejected requests: " + (numberOfThreads - successfulAllocations));

        } finally {
            start.countDown();
            executor.shutdownNow();

            bedRepository.findAll().stream()
                    .filter(bed -> bedNumber.equals(bed.getBedNumber()))
                    .findFirst()
                    .ifPresent(bedRepository::delete);
        }
    }
}

