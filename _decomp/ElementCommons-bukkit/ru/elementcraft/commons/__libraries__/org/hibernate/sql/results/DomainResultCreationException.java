// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class DomainResultCreationException extends HibernateException
{
    public DomainResultCreationException(final String message) {
        super(message);
    }
    
    public DomainResultCreationException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
