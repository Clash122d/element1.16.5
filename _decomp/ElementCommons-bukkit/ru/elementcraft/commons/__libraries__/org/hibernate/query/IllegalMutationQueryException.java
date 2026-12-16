// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

public class IllegalMutationQueryException extends IllegalQueryOperationException
{
    public IllegalMutationQueryException(final String message) {
        super(message);
    }
    
    public IllegalMutationQueryException(final String message, final String queryString) {
        super(message, queryString, null);
    }
}
