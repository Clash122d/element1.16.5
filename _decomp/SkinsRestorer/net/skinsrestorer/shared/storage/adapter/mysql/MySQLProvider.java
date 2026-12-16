// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.adapter.mysql;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Connection;
import net.skinsrestorer.shared.plugin.SRPlugin;
import net.skinsrestorer.shadow.ijannotations.Language;
import java.sql.SQLException;
import net.skinsrestorer.shadow.mariadb.pool.Pools;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shared.config.DatabaseConfig;
import net.skinsrestorer.shadow.mariadb.pool.Pool;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.log.SRLogger;

public class MySQLProvider
{
    private final SRLogger logger;
    private final SettingsManager settings;
    private Pool pool;
    
    public void initPool() throws SQLException {
        final String host = this.settings.getProperty(DatabaseConfig.MYSQL_HOST);
        final String username = this.settings.getProperty(DatabaseConfig.MYSQL_USERNAME);
        final String password = this.settings.getProperty(DatabaseConfig.MYSQL_PASSWORD);
        final String database = this.settings.getProperty(DatabaseConfig.MYSQL_DATABASE);
        final int port = this.settings.getProperty(DatabaseConfig.MYSQL_PORT);
        final int maxPoolSize = this.settings.getProperty(DatabaseConfig.MYSQL_MAX_POOL_SIZE);
        final String options = this.settings.getProperty(DatabaseConfig.MYSQL_CONNECTION_OPTIONS);
        final Configuration configuration = Configuration.parse("jdbc:mysql://" + (Object)host + ":" + port + "/" + (Object)database + "?permitMysqlScheme&maxPoolSize=" + maxPoolSize + "&" + (Object)options);
        this.pool = Pools.retrievePool(configuration.clone(username, password));
    }
    
    public void execute(@Language("sql") final String query, final Object... vars) {
        try (final Connection connection = this.pool.getPoolConnection().getConnection();
             final PreparedStatement ps = connection.prepareStatement(query)) {
            this.fillPreparedStatement(ps, vars);
            ps.execute();
        }
        catch (final SQLException e) {
            if (e.getErrorCode() == 1060) {
                return;
            }
            this.logger.warning("MySQL error: " + (Object)e.getMessage(), e);
            if (SRPlugin.isUnitTest()) {
                throw new AssertionError((Object)e);
            }
        }
    }
    
    public ResultSet query(@Language("sql") final String query, final Object... vars) throws SQLException {
        try (final Connection connection = this.pool.getPoolConnection().getConnection();
             final PreparedStatement ps = connection.prepareStatement(query)) {
            this.fillPreparedStatement(ps, vars);
            return ps.executeQuery();
        }
    }
    
    private void fillPreparedStatement(final PreparedStatement ps, final Object... vars) throws SQLException {
        int i = 0;
        for (final Object obj : vars) {
            ++i;
            try {
                ps.setObject(i, obj);
            }
            catch (final SQLException e) {
                throw new SQLException("Error while setting prepared statement variable #" + i + " (" + obj + "): " + (Object)e.getMessage());
            }
        }
    }
    
    @Inject
    public MySQLProvider(final SRLogger logger, final SettingsManager settings) {
        this.logger = logger;
        this.settings = settings;
    }
}
