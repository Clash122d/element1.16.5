// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class MappingException extends HibernateException
{
    public MappingException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public MappingException(final Throwable cause) {
        super(cause);
    }
    
    public MappingException(final String message) {
        super(message);
    }
}
