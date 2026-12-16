// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class SqlScriptException extends HibernateException
{
    public SqlScriptException(final String message) {
        super(message);
    }
    
    public SqlScriptException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
