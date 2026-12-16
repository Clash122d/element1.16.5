// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class QueryTypeMismatchException extends HibernateException
{
    public QueryTypeMismatchException(final String message) {
        super(message);
    }
    
    public QueryTypeMismatchException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
