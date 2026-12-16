// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;

public class HibernateException extends PersistenceException
{
    public HibernateException(final String message) {
        super(message);
    }
    
    public HibernateException(final Throwable cause) {
        super(cause);
    }
    
    public HibernateException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
