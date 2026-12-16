// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.transaction;

import org.springframework.transaction.support.SmartTransactionObject;

public class RedissonTransactionObject implements SmartTransactionObject
{
    private boolean isRollbackOnly;
    private RedissonTransactionHolder transactionHolder;
    
    public RedissonTransactionHolder getTransactionHolder() {
        return this.transactionHolder;
    }
    
    public void setTransactionHolder(final RedissonTransactionHolder transaction) {
        this.transactionHolder = transaction;
    }
    
    public void setRollbackOnly(final boolean isRollbackOnly) {
        this.isRollbackOnly = isRollbackOnly;
    }
    
    public boolean isRollbackOnly() {
        return this.isRollbackOnly;
    }
    
    public void flush() {
    }
}
