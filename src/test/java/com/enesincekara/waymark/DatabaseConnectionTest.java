package com.enesincekara.waymark;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
public class DatabaseConnectionTest {

    @Test
    void connectsToWaymarkDatabaseWithPostgis(@Autowired DataSource dataSource) throws SQLException{
        try(Connection connection = dataSource.getConnection()) {
            PreparedStatement statement =connection.prepareStatement(
                    "select current_database(), postgis_full_version()"
            );

            ResultSet resultSet = statement.executeQuery();
            assertThat(resultSet.next()).isTrue();
            assertThat(resultSet.getString(1)).isEqualTo("waymark");
            assertThat(resultSet.getString(2)).contains("POSTGIS=");
        }
    }
}
