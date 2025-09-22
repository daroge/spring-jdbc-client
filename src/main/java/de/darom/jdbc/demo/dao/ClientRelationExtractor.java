package de.darom.jdbc.demo.dao;

import de.darom.jdbc.demo.domain.Client;
import de.darom.jdbc.demo.domain.Oder;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

public class ClientRelationExtractor implements ResultSetExtractor<Client> {

    @Override
    public Client extractData(ResultSet rs) throws SQLException, DataAccessException {

        Client client = null;

        while (rs.next()) {

            if (client == null) {
                client = Client.builder()
                        .clientId(rs.getInt("client_id"))
                        .name(rs.getString("name"))
                        .oders(new ArrayList<Oder>()).build();
            }
            var oder = Oder.builder()
                    .articleNumber(rs.getInt("article_number"))
                    .clientId(client.getClientId())
                    .createdAt(Timestamp.valueOf(rs.getString("created_at")).toInstant())
                    .build();
            client.addOder(oder);
        }
        return client;
    }
}
