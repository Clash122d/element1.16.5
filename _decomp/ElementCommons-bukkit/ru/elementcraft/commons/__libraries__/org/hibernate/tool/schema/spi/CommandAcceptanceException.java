// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class CommandAcceptanceException extends HibernateException
{
    public CommandAcceptanceException(final String message) {
        super(message);
    }
    
    public CommandAcceptanceException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
