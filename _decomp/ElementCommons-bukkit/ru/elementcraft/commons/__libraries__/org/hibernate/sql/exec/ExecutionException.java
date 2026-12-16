// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateError;

public class ExecutionException extends HibernateError
{
    public ExecutionException(final String message) {
        this(message, null);
    }
    
    public ExecutionException(final String message, final Throwable cause) {
        super("A problem occurred in the SQL executor : " + message, cause);
    }
}
