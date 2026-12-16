// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.transaction;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransactionReactive;
import org.springframework.transaction.support.ResourceHolderSupport;

public class ReactiveRedissonResourceHolder extends ResourceHolderSupport
{
    private RTransactionReactive transaction;
    
    public RTransactionReactive getTransaction() {
        return this.transaction;
    }
    
    public void setTransaction(final RTransactionReactive transaction) {
        this.transaction = transaction;
    }
}
