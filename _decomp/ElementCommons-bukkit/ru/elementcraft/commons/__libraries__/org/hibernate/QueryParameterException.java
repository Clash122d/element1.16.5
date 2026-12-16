// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class QueryParameterException extends QueryException
{
    public QueryParameterException(final String message) {
        super(message);
    }
    
    public QueryParameterException(final String message, final String queryString, final Exception cause) {
        super(message, queryString, cause);
    }
    
    public QueryParameterException(final String message, final String queryString) {
        super(message, queryString);
    }
    
    @Override
    protected QueryException generateQueryException(final String queryString) {
        return new QueryParameterException(super.getOriginalMessage(), queryString, this);
    }
}
