// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

public class IllegalSelectQueryException extends IllegalQueryOperationException
{
    public IllegalSelectQueryException(final String message) {
        super(message);
    }
    
    public IllegalSelectQueryException(final String message, final String queryString) {
        super(message, queryString, null);
    }
}
