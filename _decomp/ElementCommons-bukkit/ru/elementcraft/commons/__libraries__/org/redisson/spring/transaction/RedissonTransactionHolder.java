// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.transaction;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransaction;

public class RedissonTransactionHolder
{
    private RTransaction transaction;
    
    public RTransaction getTransaction() {
        return this.transaction;
    }
    
    public void setTransaction(final RTransaction transaction) {
        this.transaction = transaction;
    }
}
