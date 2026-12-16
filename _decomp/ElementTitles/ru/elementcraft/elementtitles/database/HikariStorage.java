// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.database;

import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariDataSource;

public class HikariStorage implements Storage
{
    private static final int threads = 5;
    private final HikariDataSource dataSource;
    private final StorageExecutor executor;
    private final StorageExecutor asyncExecutor;
    
    public HikariStorage(final String host, final String username, final String password, final String db, final String port) {
        final HikariConfig config = new HikariConfig();
        config.setDriverClassName("com.mysql.jdbc.Driver");
        config.setJdbcUrl("jdbc:mysql://" + host + ":" + port + "/" + db + "?useUnicode=true&allowPublicKeyRetrieval=true&characterEncoding=utf8&useSSL=false");
        config.setUsername(username);
        config.setPassword(password);
        config.setMaximumPoolSize(5);
        config.setMinimumIdle(0);
        config.setIdleTimeout(30000L);
        config.setMaxLifetime(30000L);
        config.addDataSourceProperty("cachePrepStmts", (Object)"true");
        config.addDataSourceProperty("prepStmtCacheSize", (Object)"250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", (Object)"2048");
        config.addDataSourceProperty("useServerPrepStmts", (Object)true);
        config.addDataSourceProperty("cacheResultSetMetadata", (Object)true);
        this.dataSource = new HikariDataSource(config);
        this.executor = new HikariStorageExecutor(this);
        this.asyncExecutor = new AsyncHikariStorageExecutor(5, this);
    }
    
    HikariDataSource getDataSource() {
        return this.dataSource;
    }
    
    @Override
    public StorageExecutor executor() {
        return this.executor;
    }
    
    @Override
    public StorageExecutor asyncExecutor() {
        return this.asyncExecutor;
    }
    
    @Override
    public boolean isClosed() {
        return this.dataSource.isClosed();
    }
    
    @Override
    public void close() {
        if (this.isClosed()) {
            return;
        }
        this.dataSource.close();
    }
}
