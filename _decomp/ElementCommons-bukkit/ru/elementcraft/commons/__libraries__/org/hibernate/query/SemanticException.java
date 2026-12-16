// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;

public class SemanticException extends QueryException
{
    @Deprecated(since = "6.3")
    public SemanticException(final String message) {
        super(message);
    }
    
    @Deprecated(since = "6.3")
    public SemanticException(final String message, final Exception cause) {
        super(message, cause);
    }
    
    public SemanticException(final String message, final String queryString) {
        super(message, queryString);
    }
    
    public SemanticException(final String message, final String queryString, final Exception cause) {
        super(message, queryString, cause);
    }
}
