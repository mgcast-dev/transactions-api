package org.example.model;

import java.math.BigDecimal;
import java.util.UUID;
import java.time.Instant;

public record Account (UUID id, String ownerName, BigDecimal balance, String currency, Instant createdAt){
}
