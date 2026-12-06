
package ca.uqo.pret;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.junit.jupiter.api.Test;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.Status;
import org.springframework.boot.actuate.jdbc.DataSourceHealthIndicator;

class HealthCheckTest {

    @Test
    void doitRetournerUpSiPostgresqlFonctionne() throws Exception {

        DataSource dataSource = mock(DataSource.class);
        Connection connection = mock(Connection.class);
        DatabaseMetaData metadata = mock(DatabaseMetaData.class);

        when(dataSource.getConnection()).thenReturn(connection);
        when(connection.getMetaData()).thenReturn(metadata);
        when(metadata.getDatabaseProductName())
                .thenReturn("PostgreSQL");
        when(connection.isValid(anyInt())).thenReturn(true);

        DataSourceHealthIndicator indicateur =
                new DataSourceHealthIndicator(dataSource);

        Health resultat = indicateur.health();

        assertEquals(Status.UP, resultat.getStatus());
        verify(connection, atLeastOnce()).close();
    }

    @Test
    void doitRetournerDownSiPostgresqlEstIndisponible()
            throws Exception {

        DataSource dataSource = mock(DataSource.class);

        when(dataSource.getConnection())
                .thenThrow(new SQLException("PostgreSQL indisponible"));

        DataSourceHealthIndicator indicateur =
                new DataSourceHealthIndicator(dataSource);

        Health resultat = indicateur.health();

        assertEquals(Status.DOWN, resultat.getStatus());
    }
}
