// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;

public class IllegalQueryOperationException extends QueryException
{
    public IllegalQueryOperationException(final String message) {
        super(message);
    }
    
    public IllegalQueryOperationException(final String message, final String queryString, final Exception cause) {
        super(message, queryString, cause);
    }
}
