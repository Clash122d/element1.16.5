// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public class QueryTimeoutException extends PersistenceException
{
    Query query;
    
    public QueryTimeoutException() {
    }
    
    public QueryTimeoutException(final String message) {
        super(message);
    }
    
    public QueryTimeoutException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public QueryTimeoutException(final Throwable cause) {
        super(cause);
    }
    
    public QueryTimeoutException(final Query query) {
        this.query = query;
    }
    
    public QueryTimeoutException(final String message, final Throwable cause, final Query query) {
        super(message, cause);
        this.query = query;
    }
    
    public Query getQuery() {
        return this.query;
    }
}
