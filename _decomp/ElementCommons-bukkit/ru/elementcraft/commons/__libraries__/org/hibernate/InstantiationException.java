// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class InstantiationException extends HibernateException
{
    private final Class<?> clazz;
    
    public InstantiationException(final String message, final Class<?> clazz, final Throwable cause) {
        super(message, cause);
        this.clazz = clazz;
    }
    
    public InstantiationException(final String message, final Class<?> clazz) {
        this(message, clazz, null);
    }
    
    public InstantiationException(final String message, final Class<?> clazz, final Exception cause) {
        super(message, cause);
        this.clazz = clazz;
    }
    
    public Class<?> getUninstantiatableClass() {
        return this.clazz;
    }
    
    @Override
    public String getMessage() {
        final String message = super.getMessage() + " '" + this.clazz.getName();
        final Throwable cause = this.getCause();
        return (cause != null) ? (message + " due to: " + cause.getMessage()) : message;
    }
}
