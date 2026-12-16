// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.tx;

import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;

final class RollbackDecisionMaker extends MVMap.DecisionMaker<Record<?, ?>>
{
    private final TransactionStore store;
    private final long transactionId;
    private final long toLogId;
    private final TransactionStore.RollbackListener listener;
    private MVMap.Decision decision;
    
    RollbackDecisionMaker(final TransactionStore store, final long transactionId, final long toLogId, final TransactionStore.RollbackListener listener) {
        this.store = store;
        this.transactionId = transactionId;
        this.toLogId = toLogId;
        this.listener = listener;
    }
    
    @Override
    public MVMap.Decision decide(final Record record, final Record record2) {
        assert this.decision == null;
        if (record == null) {
            this.decision = MVMap.Decision.ABORT;
        }
        else {
            final VersionedValue<V> oldValue = record.oldValue;
            final long operationId;
            if (oldValue == null || (operationId = oldValue.getOperationId()) == 0L || (TransactionStore.getTransactionId(operationId) == this.transactionId && TransactionStore.getLogId(operationId) < this.toLogId)) {
                final MVMap<Object, VersionedValue<Object>> openMap = this.store.openMap(record.mapId);
                if (openMap != null && !openMap.isClosed()) {
                    final K key = record.key;
                    this.listener.onRollback(openMap, key, openMap.operate(key, (VersionedValue)oldValue, MVMap.DecisionMaker.DEFAULT), (VersionedValue<Object>)oldValue);
                }
            }
            this.decision = MVMap.Decision.REMOVE;
        }
        return this.decision;
    }
    
    @Override
    public void reset() {
        this.decision = null;
    }
    
    @Override
    public String toString() {
        return "rollback-" + this.transactionId;
    }
}
