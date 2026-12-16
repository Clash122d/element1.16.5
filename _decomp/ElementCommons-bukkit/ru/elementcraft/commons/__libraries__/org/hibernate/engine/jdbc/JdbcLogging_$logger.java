// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.DelegatingBasicLogger;

public class JdbcLogging_$logger extends DelegatingBasicLogger implements JdbcLogging, BasicLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    private static final Locale LOCALE;
    
    public JdbcLogging_$logger(final Logger log) {
        super(log);
    }
    
    protected Locale getLoggingLocale() {
        return JdbcLogging_$logger.LOCALE;
    }
    
    @Override
    public final void unexpectedRowCounts(final String tableName, final int expected, final int actual) {
        super.log.logf(JdbcLogging_$logger.FQCN, Logger.Level.WARN, null, this.unexpectedRowCounts$str(), tableName, expected, actual);
    }
    
    protected String unexpectedRowCounts$str() {
        return "HHH100001: JDBC driver did not return the expected number of row counts (%s) - expected %s, but received %s";
    }
    
    static {
        FQCN = JdbcLogging_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
