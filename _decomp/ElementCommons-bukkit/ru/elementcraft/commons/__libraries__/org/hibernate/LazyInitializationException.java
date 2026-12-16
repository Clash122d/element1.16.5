// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class LazyInitializationException extends HibernateException
{
    private static final CoreMessageLogger LOG;
    
    public LazyInitializationException(final String message) {
        super(message);
        LazyInitializationException.LOG.trace(message, this);
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, LazyInitializationException.class.getName());
    }
}
