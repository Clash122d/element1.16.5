// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.DelegatingBasicLogger;

public class BytecodeInterceptorLogging_$logger extends DelegatingBasicLogger implements BytecodeInterceptorLogging, BasicLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    private static final Locale LOCALE;
    
    public BytecodeInterceptorLogging_$logger(final Logger log) {
        super(log);
    }
    
    protected Locale getLoggingLocale() {
        return BytecodeInterceptorLogging_$logger.LOCALE;
    }
    
    @Override
    public final void lazyGroupIgnoredForToOne(final String ownerName, final String attributeName, final String requestedLazyGroup) {
        super.log.logf(BytecodeInterceptorLogging_$logger.FQCN, Logger.Level.WARN, null, this.lazyGroupIgnoredForToOne$str(), ownerName, attributeName, requestedLazyGroup);
    }
    
    protected String lazyGroupIgnoredForToOne$str() {
        return "HHH90005901: `%s#%s` was mapped with explicit lazy-group (`%s`).  Hibernate will ignore the lazy-group - this is generally not a good idea for to-one associations as it would lead to 2 separate SQL selects to initialize the association.  This is expected to be improved in future versions of Hibernate";
    }
    
    static {
        FQCN = BytecodeInterceptorLogging_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
