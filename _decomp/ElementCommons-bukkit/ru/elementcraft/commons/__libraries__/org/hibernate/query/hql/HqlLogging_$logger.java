// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.DelegatingBasicLogger;

public class HqlLogging_$logger extends DelegatingBasicLogger implements HqlLogging, BasicLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    private static final Locale LOCALE;
    
    public HqlLogging_$logger(final Logger log) {
        super(log);
    }
    
    protected Locale getLoggingLocale() {
        return HqlLogging_$logger.LOCALE;
    }
    
    @Override
    public final void namedQueryError(final String queryName, final HibernateException e) {
        super.log.logf(HqlLogging_$logger.FQCN, Logger.Level.ERROR, e, this.namedQueryError$str(), queryName);
    }
    
    protected String namedQueryError$str() {
        return "HHH90003501: Error in named query: %s";
    }
    
    static {
        FQCN = HqlLogging_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
