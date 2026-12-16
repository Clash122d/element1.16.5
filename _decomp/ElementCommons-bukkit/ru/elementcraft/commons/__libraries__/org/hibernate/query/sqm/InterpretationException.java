// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;

public class InterpretationException extends QueryException
{
    public InterpretationException(final String query, final String message) {
        super("Error interpreting query [" + message, query);
    }
    
    public InterpretationException(final String query, final Exception cause) {
        super("Error interpreting query [" + cause.getMessage(), query, cause);
    }
    
    @Deprecated(since = "6.3", forRemoval = true)
    public InterpretationException(final String message) {
        super("Error interpreting query [" + message);
    }
}
