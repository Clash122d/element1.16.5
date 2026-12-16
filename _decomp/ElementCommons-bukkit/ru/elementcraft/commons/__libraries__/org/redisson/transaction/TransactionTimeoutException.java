// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

public class TransactionTimeoutException extends TransactionException
{
    private static final long serialVersionUID = 7126673140273327142L;
    
    public TransactionTimeoutException(final String message) {
        super(message);
    }
}
