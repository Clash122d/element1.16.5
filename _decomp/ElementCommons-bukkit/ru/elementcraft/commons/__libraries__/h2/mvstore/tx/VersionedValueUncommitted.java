// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.tx;

import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;

class VersionedValueUncommitted<T> extends VersionedValueCommitted<T>
{
    private final long operationId;
    private final T committedValue;
    
    private VersionedValueUncommitted(final long operationId, final T t, final T committedValue) {
        super(t);
        assert operationId != 0L;
        this.operationId = operationId;
        this.committedValue = committedValue;
    }
    
    static <X> VersionedValue<X> getInstance(final long n, final X x, final X x2) {
        return new VersionedValueUncommitted<X>(n, x, x2);
    }
    
    @Override
    public boolean isCommitted() {
        return false;
    }
    
    @Override
    public long getOperationId() {
        return this.operationId;
    }
    
    @Override
    public T getCommittedValue() {
        return this.committedValue;
    }
    
    @Override
    public String toString() {
        return super.toString() + " " + TransactionStore.getTransactionId(this.operationId) + "/" + TransactionStore.getLogId(this.operationId) + " " + this.committedValue;
    }
}
