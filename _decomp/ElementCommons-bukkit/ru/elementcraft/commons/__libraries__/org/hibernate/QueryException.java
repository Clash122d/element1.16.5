// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class QueryException extends HibernateException
{
    private final String queryString;
    
    @Deprecated(since = "6.3")
    public QueryException(final String message) {
        this(message, null, null);
    }
    
    @Deprecated(since = "6.3")
    public QueryException(final String message, final Exception cause) {
        this(message, null, cause);
    }
    
    public QueryException(final String message, final String queryString) {
        this(message, queryString, null);
    }
    
    public QueryException(final String message, final String queryString, final Exception cause) {
        super(message, cause);
        this.queryString = queryString;
    }
    
    @Deprecated(since = "6.3")
    public QueryException(final Exception cause) {
        this("A query exception occurred", null, cause);
    }
    
    public String getQueryString() {
        return this.queryString;
    }
    
    @Override
    public String getMessage() {
        String msg = this.getOriginalMessage();
        if (this.queryString != null) {
            msg = msg + " [" + this.queryString;
        }
        return msg;
    }
    
    protected final String getOriginalMessage() {
        return super.getMessage();
    }
    
    @Deprecated(since = "6.2", forRemoval = true)
    public final QueryException wrapWithQueryString(final String queryString) {
        if (this.getQueryString() != null) {
            return this;
        }
        return this.generateQueryException(queryString);
    }
    
    protected QueryException generateQueryException(final String queryString) {
        return new QueryException(this.getOriginalMessage(), queryString, this);
    }
}
