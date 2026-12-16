// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.models;

public class PendingTransaction
{
    private final TransactionType type;
    private final int amount;
    
    public PendingTransaction(final TransactionType type, final int amount) {
        this.type = type;
        this.amount = amount;
    }
    
    public TransactionType getType() {
        return this.type;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public enum TransactionType
    {
        OFFSET, 
        SET;
    }
}
