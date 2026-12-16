// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlStatementLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class SqlStatementLoggerInitiator implements StandardServiceInitiator<SqlStatementLogger>
{
    private static final String OLD_LOG_SLOW_QUERY = "hibernate.session.events.log.LOG_QUERIES_SLOWER_THAN_MS";
    public static final SqlStatementLoggerInitiator INSTANCE;
    
    @Override
    public SqlStatementLogger initiateService(final Map<String, Object> configValues, final ServiceRegistryImplementor registry) {
        final boolean showSQL = ConfigurationHelper.getBoolean("hibernate.show_sql", configValues);
        final boolean formatSQL = ConfigurationHelper.getBoolean("hibernate.format_sql", configValues);
        final boolean highlightSQL = ConfigurationHelper.getBoolean("hibernate.highlight_sql", configValues);
        long logSlowQuery = ConfigurationHelper.getLong("hibernate.log_slow_query", configValues, -2);
        if (logSlowQuery == -2L) {
            logSlowQuery = ConfigurationHelper.getLong("hibernate.session.events.log.LOG_QUERIES_SLOWER_THAN_MS", configValues, 0);
        }
        return new SqlStatementLogger(showSQL, formatSQL, highlightSQL, logSlowQuery);
    }
    
    @Override
    public Class<SqlStatementLogger> getServiceInitiated() {
        return SqlStatementLogger.class;
    }
    
    static {
        INSTANCE = new SqlStatementLoggerInitiator();
    }
}
