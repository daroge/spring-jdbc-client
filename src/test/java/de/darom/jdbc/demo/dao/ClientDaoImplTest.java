package de.darom.jdbc.demo.dao;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@JdbcTest
@Testcontainers
@Import({ContainerConfiguration.class, ClientDaoImpl.class})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ClientDaoImplTest {

    @Autowired
    private ClientDao clientDao;

    @ParameterizedTest
    @CsvSource({"1427, Schmidt, 2"})
    void test_getClientById(int id, String name, int count) {
        var client = clientDao.getClientById(id);
        assertThat(client.getName()).isEqualTo(name);
        assertThat(client.getOders().size()).isEqualTo(count);
    }

    @ParameterizedTest
    @CsvSource({"Becker, 3"})
    void test_getClientWithTheHighestOderCount(String name, int count) {
        var clientCount = this.clientDao.getClientWithTheHighestOderCount();
        assertThat(clientCount.name()).isEqualTo(name);
        assertThat(clientCount.totalOder()).isEqualTo(count);
    }
}