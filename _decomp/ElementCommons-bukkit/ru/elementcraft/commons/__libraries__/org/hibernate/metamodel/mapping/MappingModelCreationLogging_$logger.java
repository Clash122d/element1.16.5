// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.DelegatingBasicLogger;

public class MappingModelCreationLogging_$logger extends DelegatingBasicLogger implements MappingModelCreationLogging, BasicLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    private static final Locale LOCALE;
    
    public MappingModelCreationLogging_$logger(final Logger log) {
        super(log);
    }
    
    protected Locale getLoggingLocale() {
        return MappingModelCreationLogging_$logger.LOCALE;
    }
    
    static {
        FQCN = MappingModelCreationLogging_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
