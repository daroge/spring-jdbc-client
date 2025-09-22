package de.darom.jdbc.demo.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;

@Getter
@Builder
@AllArgsConstructor
public class Oder {

    private int articleNumber;
    private int clientId;
    private Instant createdAt;
}
