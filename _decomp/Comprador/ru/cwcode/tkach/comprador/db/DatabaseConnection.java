// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.db;

import java.sql.SQLException;
import java.sql.Connection;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.OpenOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.Properties;
import java.nio.file.Path;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariDataSource;

public class DatabaseConnection
{
    private final HikariDataSource dataSource;
    
    public DatabaseConnection(final Path hikariConfig) {
        try {
            final Properties props = new Properties();
            if (hikariConfig != null && Files.exists(hikariConfig, new LinkOption[0]) && Files.size(hikariConfig) != 0L) {
                try (final InputStream is = Files.newInputStream(hikariConfig, new OpenOption[0])) {
                    props.load(is);
                }
            }
            else {
                Files.createDirectories(hikariConfig.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
                props.setProperty("jdbcUrl", "jdbc:mariadb://localhost:3306/db");
                props.setProperty("username", "root");
                props.setProperty("password", "11111111");
                props.setProperty("driverClassName", "ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Driver");
                props.setProperty("maximumPoolSize", "10");
                props.setProperty("minimumIdle", "5");
                props.setProperty("connectionTimeout", "30000");
                props.setProperty("idleTimeout", "600000");
                props.setProperty("maxLifetime", "1800000");
                props.setProperty("dataSource.cachePrepStmts", "true");
                props.setProperty("dataSource.prepStmtCacheSize", "250");
                props.setProperty("dataSource.prepStmtCacheSqlLimit", "2048");
                props.setProperty("dataSource.useServerPrepStmts", "true");
                try (final OutputStream os = Files.newOutputStream(hikariConfig, new OpenOption[0])) {
                    props.store(os, "Default HikariCP Configuration");
                }
            }
            final HikariConfig configuration = new HikariConfig(props);
            this.dataSource = new HikariDataSource(configuration);
        }
        catch (final IOException e) {
            throw new RuntimeException("Error reading hikari config file", e);
        }
    }
    
    public Connection getConnection() throws SQLException {
        return this.dataSource.getConnection();
    }
}
