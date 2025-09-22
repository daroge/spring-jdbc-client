package de.darom.jdbc.demo.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class Client {

    private int clientId;
    private String name;
    private String location;
    private List<Oder> oders;

    public void addOder(Oder oder) {
        this.oders.add(oder);
    }
}
