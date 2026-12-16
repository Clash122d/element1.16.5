// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.log;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.DelegatingBasicLogger;

public class ConnectionAccessLogger_$logger extends DelegatingBasicLogger implements ConnectionAccessLogger, BasicLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    private static final Locale LOCALE;
    
    public ConnectionAccessLogger_$logger(final Logger log) {
        super(log);
    }
    
    protected Locale getLoggingLocale() {
        return ConnectionAccessLogger_$logger.LOCALE;
    }
    
    @Override
    public final void informConnectionLocalTransactionForNonJtaDdl(final JdbcConnectionAccess jdbcConnectionAccess) {
        super.log.logf(ConnectionAccessLogger_$logger.FQCN, Logger.Level.INFO, null, this.informConnectionLocalTransactionForNonJtaDdl$str(), jdbcConnectionAccess);
    }
    
    protected String informConnectionLocalTransactionForNonJtaDdl$str() {
        return "HHH10001501: Connection obtained from JdbcConnectionAccess [%s] for (non-JTA) DDL execution was not in auto-commit mode; the Connection 'local transaction' will be committed and the Connection will be set into auto-commit mode.";
    }
    
    static {
        FQCN = ConnectionAccessLogger_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
