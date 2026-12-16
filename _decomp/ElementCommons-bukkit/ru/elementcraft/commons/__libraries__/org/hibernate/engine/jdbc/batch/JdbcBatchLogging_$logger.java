// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.DelegatingBasicLogger;

public class JdbcBatchLogging_$logger extends DelegatingBasicLogger implements JdbcBatchLogging, BasicLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    private static final Locale LOCALE;
    
    public JdbcBatchLogging_$logger(final Logger log) {
        super(log);
    }
    
    protected Locale getLoggingLocale() {
        return JdbcBatchLogging_$logger.LOCALE;
    }
    
    @Override
    public final void unableToReleaseBatchStatement() {
        super.log.logf(JdbcBatchLogging_$logger.FQCN, Logger.Level.WARN, null, this.unableToReleaseBatchStatement$str(), new Object[0]);
    }
    
    protected String unableToReleaseBatchStatement$str() {
        return "HHH100502: Unable to release batch statement...";
    }
    
    @Override
    public final void batchContainedStatementsOnRelease() {
        super.log.logf(JdbcBatchLogging_$logger.FQCN, Logger.Level.INFO, null, this.batchContainedStatementsOnRelease$str(), new Object[0]);
    }
    
    protected String batchContainedStatementsOnRelease$str() {
        return "HHH100503: On release of batch it still contained JDBC statements";
    }
    
    static {
        FQCN = JdbcBatchLogging_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
