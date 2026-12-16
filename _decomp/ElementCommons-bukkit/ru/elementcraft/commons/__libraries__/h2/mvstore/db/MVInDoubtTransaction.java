// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.Transaction;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStore;
import ru.elementcraft.commons.__libraries__.h2.store.InDoubtTransaction;

final class MVInDoubtTransaction implements InDoubtTransaction
{
    private final MVStore store;
    private final Transaction transaction;
    private int state;
    
    MVInDoubtTransaction(final MVStore store, final Transaction transaction) {
        this.state = 0;
        this.store = store;
        this.transaction = transaction;
    }
    
    @Override
    public void setState(final int state) {
        if (state == 1) {
            this.transaction.commit();
        }
        else {
            this.transaction.rollback();
        }
        this.store.commit();
        this.state = state;
    }
    
    @Override
    public int getState() {
        return this.state;
    }
    
    @Override
    public String getTransactionName() {
        return this.transaction.getName();
    }
}
