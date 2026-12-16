// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

public class PathException extends SemanticException
{
    public PathException(final String message) {
        super(message);
    }
    
    public PathException(final String message, final Exception cause) {
        super(message, cause);
    }
    
    public PathException(final String message, final String hql, final Exception cause) {
        super(message, hql, cause);
    }
}
