// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.tx;

import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;

final class CommitDecisionMaker<V> extends MVMap.DecisionMaker<VersionedValue<V>>
{
    private long undoKey;
    private MVMap.Decision decision;
    
    void setUndoKey(final long undoKey) {
        this.undoKey = undoKey;
        this.reset();
    }
    
    @Override
    public MVMap.Decision decide(final VersionedValue<V> versionedValue, final VersionedValue<V> versionedValue2) {
        assert this.decision == null;
        if (versionedValue == null || versionedValue.getOperationId() != this.undoKey) {
            this.decision = MVMap.Decision.ABORT;
        }
        else if (versionedValue.getCurrentValue() == null) {
            this.decision = MVMap.Decision.REMOVE;
        }
        else {
            this.decision = MVMap.Decision.PUT;
        }
        return this.decision;
    }
    
    public <T extends VersionedValue<V>> T selectValue(final T t, final T t2) {
        assert this.decision == MVMap.Decision.PUT;
        assert t != null;
        return (T)VersionedValueCommitted.getInstance(t.getCurrentValue());
    }
    
    @Override
    public void reset() {
        this.decision = null;
    }
    
    @Override
    public String toString() {
        return "commit " + TransactionStore.getTransactionId(this.undoKey);
    }
}
