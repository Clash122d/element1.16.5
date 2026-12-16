// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.Serializable;

public class DialectLogging_$logger implements DialectLogging, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    protected final Logger log;
    private static final Locale LOCALE;
    
    public DialectLogging_$logger(final Logger log) {
        this.log = log;
    }
    
    protected Locale getLoggingLocale() {
        return DialectLogging_$logger.LOCALE;
    }
    
    @Override
    public final void usingDialect(final Dialect dialect) {
        this.log.logf(DialectLogging_$logger.FQCN, Logger.Level.DEBUG, null, this.usingDialect$str(), dialect);
    }
    
    protected String usingDialect$str() {
        return "HHH035001: Using dialect: %s";
    }
    
    static {
        FQCN = DialectLogging_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
