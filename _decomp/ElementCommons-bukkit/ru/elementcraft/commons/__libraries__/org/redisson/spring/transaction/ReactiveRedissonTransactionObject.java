// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.transaction;

import org.springframework.transaction.support.SmartTransactionObject;

public class ReactiveRedissonTransactionObject implements SmartTransactionObject
{
    private ReactiveRedissonResourceHolder resourceHolder;
    
    public ReactiveRedissonResourceHolder getResourceHolder() {
        return this.resourceHolder;
    }
    
    public void setResourceHolder(final ReactiveRedissonResourceHolder resourceHolder) {
        this.resourceHolder = resourceHolder;
    }
    
    public boolean isRollbackOnly() {
        return this.resourceHolder != null && this.resourceHolder.isRollbackOnly();
    }
    
    public void flush() {
    }
}
