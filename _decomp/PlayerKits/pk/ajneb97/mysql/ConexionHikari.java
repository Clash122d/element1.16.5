// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.mysql;

import pk.hikari.hikari.HikariConfig;
import pk.hikari.hikari.HikariDataSource;

public class ConexionHikari
{
    private HikariDataSource hikari;
    
    public ConexionHikari(final String ip, final int port, final String database, final String username, final String password) {
        final HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://" + ip + ":" + port + "/" + database);
        config.setUsername(username);
        config.setPassword(password);
        config.addDataSourceProperty("autoReconnect", "true");
        config.addDataSourceProperty("leakDetectionThreshold", "true");
        config.addDataSourceProperty("verifyServerCertificate", "false");
        config.addDataSourceProperty("useSSL", "false");
        config.setConnectionTimeout(5000L);
        this.hikari = new HikariDataSource(config);
    }
    
    public HikariDataSource getHikari() {
        return this.hikari;
    }
    
    public void desactivar() {
        if (this.hikari != null) {
            this.hikari.close();
        }
    }
}
