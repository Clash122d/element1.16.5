// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.DelegatingBasicLogger;

public class QueryLogging_$logger extends DelegatingBasicLogger implements QueryLogging, BasicLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    private static final Locale LOCALE;
    
    public QueryLogging_$logger(final Logger log) {
        super(log);
    }
    
    protected Locale getLoggingLocale() {
        return QueryLogging_$logger.LOCALE;
    }
    
    @Override
    public final void namedQueryError(final String queryName, final HibernateException e) {
        super.log.logf(QueryLogging_$logger.FQCN, Logger.Level.ERROR, e, this.namedQueryError$str(), queryName);
    }
    
    protected String namedQueryError$str() {
        return "HHH90003001: Error in named query: %s";
    }
    
    @Override
    public final void unableToDetermineLockModeValue(final String hintName, final Object value) {
        super.log.logf(QueryLogging_$logger.FQCN, Logger.Level.INFO, null, this.unableToDetermineLockModeValue$str(), hintName, value);
    }
    
    protected String unableToDetermineLockModeValue$str() {
        return "HHH90003002: Unable to determine lock mode value : %s -> %s";
    }
    
    @Override
    public final void ignoringUnrecognizedQueryHint(final String hintName) {
        super.log.logf(QueryLogging_$logger.FQCN, Logger.Level.INFO, null, this.ignoringUnrecognizedQueryHint$str(), hintName);
    }
    
    protected String ignoringUnrecognizedQueryHint$str() {
        return "HHH90003003: Ignoring unrecognized query hint [%s]";
    }
    
    @Override
    public final void firstOrMaxResultsSpecifiedWithCollectionFetch() {
        super.log.logf(QueryLogging_$logger.FQCN, Logger.Level.WARN, null, this.firstOrMaxResultsSpecifiedWithCollectionFetch$str(), new Object[0]);
    }
    
    protected String firstOrMaxResultsSpecifiedWithCollectionFetch$str() {
        return "HHH90003004: firstResult/maxResults specified with collection fetch; applying in memory";
    }
    
    static {
        FQCN = QueryLogging_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
