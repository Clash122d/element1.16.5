// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class JndiException extends HibernateException
{
    public JndiException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public JndiException(final String message) {
        super(message);
    }
}
