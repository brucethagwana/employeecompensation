package com.bruce.thagwana.employeecompensation.employeedata;

import org.springframework.stereotype.Component;
import java.time.Instant;
import java.util.UUID;

@Component
public class EmployeeIdGenerator {

    /**
     * Generates a time-sortable business ID.
     * Format: EMP-<EpochMillis>-<RandomHex>
     * Example: PAI-1772370000000-A9F2
     */
    public String generateTimeSortableId() {
        long timestamp = Instant.now().toEpochMilli();
        // Take a short cryptographic random fragment to guarantee uniqueness within the same millisecond
        String randomSuffix = UUID.randomUUID().toString().substring(0, 4).toUpperCase();

        return String.format("PAI-%d-%s", timestamp, randomSuffix);
    }
}