// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.DelegatingBasicLogger;

public class SqlExecLogger_$logger extends DelegatingBasicLogger implements SqlExecLogger, BasicLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    private static final Locale LOCALE;
    
    public SqlExecLogger_$logger(final Logger log) {
        super(log);
    }
    
    protected Locale getLoggingLocale() {
        return SqlExecLogger_$logger.LOCALE;
    }
    
    static {
        FQCN = SqlExecLogger_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
