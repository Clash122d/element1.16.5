// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.log;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.Serializable;

public class IncubationLogger_$logger implements IncubationLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    protected final Logger log;
    private static final Locale LOCALE;
    
    public IncubationLogger_$logger(final Logger log) {
        this.log = log;
    }
    
    protected Locale getLoggingLocale() {
        return IncubationLogger_$logger.LOCALE;
    }
    
    @Override
    public final void incubatingSetting(final String settingName) {
        this.log.logf(IncubationLogger_$logger.FQCN, Logger.Level.WARN, null, this.incubatingSetting$str(), settingName);
    }
    
    protected String incubatingSetting$str() {
        return "HHH90006001: Encountered incubating setting [%s].  See javadoc on corresponding `org.hibernate.cfg.AvailableSettings` constant for details.";
    }
    
    static {
        FQCN = IncubationLogger_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
