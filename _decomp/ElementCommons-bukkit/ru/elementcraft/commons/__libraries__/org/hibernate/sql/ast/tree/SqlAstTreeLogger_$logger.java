// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.DelegatingBasicLogger;

public class SqlAstTreeLogger_$logger extends DelegatingBasicLogger implements SqlAstTreeLogger, BasicLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    private static final Locale LOCALE;
    
    public SqlAstTreeLogger_$logger(final Logger log) {
        super(log);
    }
    
    protected Locale getLoggingLocale() {
        return SqlAstTreeLogger_$logger.LOCALE;
    }
    
    static {
        FQCN = SqlAstTreeLogger_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
