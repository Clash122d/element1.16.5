// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;

public class SyntaxException extends QueryException
{
    public SyntaxException(final String message, final String queryString) {
        super(message, queryString);
    }
    
    public SyntaxException(final String message) {
        super(message);
    }
}
