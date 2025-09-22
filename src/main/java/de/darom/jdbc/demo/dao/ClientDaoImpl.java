package de.darom.jdbc.demo.dao;

import de.darom.jdbc.demo.domain.Client;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class ClientDaoImpl implements ClientDao {

    private final JdbcClient jdbcClient;

    @Override
    public Client getClientById(int clientId) {
        String FIND_BY_ID = """
                 select * from client c join oder o on c.client_id = o.client_id
                 where c.client_id = :id ;
                """;
        return jdbcClient.sql(FIND_BY_ID)
                .param("id", clientId)
                .query(new ClientRelationExtractor());
    }

    @Override
    public ClientOderCount getClientWithTheHighestOderCount() {
        String FIND_CLIENT_WITH_HIGHEST_ODER = """
                select name, totalOder from (select c.name, count(c.client_id) as totalOder,
                row_number() over (order by count(c.client_id) desc) as rank
                from client c join oder o on c.client_id = o.client_id
                group by c.name ) sub
                where "rank" = 1
                """;
        return jdbcClient.sql(FIND_CLIENT_WITH_HIGHEST_ODER)
                .query(ClientOderCount.class).single();
    }
}
