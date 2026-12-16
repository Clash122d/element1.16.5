// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class SqlTreeCreationException extends HibernateException
{
    public SqlTreeCreationException(final String message) {
        super(message);
    }
    
    public SqlTreeCreationException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
