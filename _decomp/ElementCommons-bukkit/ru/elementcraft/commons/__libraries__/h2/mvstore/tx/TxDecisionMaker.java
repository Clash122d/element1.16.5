// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.tx;

import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import java.util.function.Function;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;

class TxDecisionMaker<K, V> extends MVMap.DecisionMaker<VersionedValue<V>>
{
    private final int mapId;
    protected K key;
    private V value;
    private final Transaction transaction;
    private long undoKey;
    private long lastOperationId;
    private Transaction blockingTransaction;
    private MVMap.Decision decision;
    private V lastValue;
    
    TxDecisionMaker(final int mapId, final Transaction transaction) {
        this.mapId = mapId;
        this.transaction = transaction;
    }
    
    void initialize(final K key, final V value) {
        this.key = key;
        this.value = value;
        this.decision = null;
        this.reset();
    }
    
    @Override
    public MVMap.Decision decide(final VersionedValue<V> versionedValue, final VersionedValue<V> versionedValue2) {
        assert this.decision == null;
        final long operationId;
        final int transactionId;
        if (versionedValue == null || (operationId = versionedValue.getOperationId()) == 0L || this.isThisTransaction(transactionId = TransactionStore.getTransactionId(operationId))) {
            this.logAndDecideToPut(versionedValue, (versionedValue == null) ? null : versionedValue.getCommittedValue());
        }
        else if (this.isCommitted(transactionId)) {
            final V currentValue = versionedValue.getCurrentValue();
            this.logAndDecideToPut((currentValue == null) ? null : VersionedValueCommitted.getInstance(currentValue), currentValue);
        }
        else if (this.getBlockingTransaction() != null) {
            this.lastValue = versionedValue.getCurrentValue();
            this.decision = MVMap.Decision.ABORT;
        }
        else if (this.isRepeatedOperation(operationId)) {
            final V committedValue = versionedValue.getCommittedValue();
            this.logAndDecideToPut((committedValue == null) ? null : VersionedValueCommitted.getInstance(committedValue), committedValue);
        }
        else {
            this.decision = MVMap.Decision.REPEAT;
        }
        return this.decision;
    }
    
    @Override
    public final void reset() {
        if (this.decision != MVMap.Decision.REPEAT) {
            this.lastOperationId = 0L;
            if (this.decision == MVMap.Decision.PUT) {
                this.transaction.logUndo();
            }
        }
        this.blockingTransaction = null;
        this.decision = null;
        this.lastValue = null;
    }
    
    public <T extends VersionedValue<V>> T selectValue(final T t, final T t2) {
        return (T)VersionedValueUncommitted.getInstance(this.undoKey, (V)this.getNewValue((VersionedValue<X>)t), this.lastValue);
    }
    
    V getNewValue(final VersionedValue<V> versionedValue) {
        return this.value;
    }
    
    MVMap.Decision logAndDecideToPut(final VersionedValue<V> versionedValue, final V lastValue) {
        this.undoKey = this.transaction.log(new Record<Object, Object>(this.mapId, this.key, versionedValue));
        this.lastValue = lastValue;
        return this.setDecision(MVMap.Decision.PUT);
    }
    
    final MVMap.Decision decideToAbort(final V lastValue) {
        this.lastValue = lastValue;
        return this.setDecision(MVMap.Decision.ABORT);
    }
    
    final boolean allowNonRepeatableRead() {
        return this.transaction.allowNonRepeatableRead();
    }
    
    final MVMap.Decision getDecision() {
        return this.decision;
    }
    
    final Transaction getBlockingTransaction() {
        return this.blockingTransaction;
    }
    
    final V getLastValue() {
        return this.lastValue;
    }
    
    final boolean isThisTransaction(final int n) {
        return n == this.transaction.transactionId;
    }
    
    final boolean isCommitted(final int bitIndex) {
        final TransactionStore store = this.transaction.store;
        Transaction transaction;
        boolean value;
        do {
            transaction = store.getTransaction(bitIndex);
            value = store.committingTransactions.get().get(bitIndex);
        } while (transaction != store.getTransaction(bitIndex));
        if (!value) {
            this.blockingTransaction = transaction;
        }
        return value;
    }
    
    final boolean isRepeatedOperation(final long lastOperationId) {
        if (lastOperationId == this.lastOperationId) {
            return true;
        }
        this.lastOperationId = lastOperationId;
        return false;
    }
    
    final MVMap.Decision setDecision(final MVMap.Decision decision) {
        return this.decision = decision;
    }
    
    @Override
    public final String toString() {
        return "txdm " + this.transaction.transactionId;
    }
    
    public static final class PutIfAbsentDecisionMaker<K, V> extends TxDecisionMaker<K, V>
    {
        private final Function<K, V> oldValueSupplier;
        
        PutIfAbsentDecisionMaker(final int n, final Transaction transaction, final Function<K, V> oldValueSupplier) {
            super(n, transaction);
            this.oldValueSupplier = oldValueSupplier;
        }
        
        @Override
        public MVMap.Decision decide(final VersionedValue<V> versionedValue, final VersionedValue<V> versionedValue2) {
            assert this.getDecision() == null;
            if (versionedValue == null) {
                final V valueInSnapshot = this.getValueInSnapshot();
                if (valueInSnapshot != null) {
                    return this.decideToAbort(valueInSnapshot);
                }
                return this.logAndDecideToPut(null, null);
            }
            else {
                final long operationId = versionedValue.getOperationId();
                final int transactionId;
                if (operationId == 0L || this.isThisTransaction(transactionId = TransactionStore.getTransactionId(operationId))) {
                    if (versionedValue.getCurrentValue() != null) {
                        return this.decideToAbort(versionedValue.getCurrentValue());
                    }
                    if (operationId == 0L) {
                        final V valueInSnapshot2 = this.getValueInSnapshot();
                        if (valueInSnapshot2 != null) {
                            return this.decideToAbort(valueInSnapshot2);
                        }
                    }
                    return this.logAndDecideToPut(versionedValue, versionedValue.getCommittedValue());
                }
                else if (this.isCommitted(transactionId)) {
                    if (versionedValue.getCurrentValue() != null) {
                        return this.decideToAbort(versionedValue.getCurrentValue());
                    }
                    final V valueInSnapshot3 = this.getValueInSnapshot();
                    if (valueInSnapshot3 != null) {
                        return this.decideToAbort(valueInSnapshot3);
                    }
                    return this.logAndDecideToPut(null, null);
                }
                else {
                    if (this.getBlockingTransaction() != null) {
                        return this.decideToAbort(versionedValue.getCurrentValue());
                    }
                    if (!this.isRepeatedOperation(operationId)) {
                        return this.setDecision(MVMap.Decision.REPEAT);
                    }
                    final V committedValue = versionedValue.getCommittedValue();
                    if (committedValue != null) {
                        return this.decideToAbort(committedValue);
                    }
                    return this.logAndDecideToPut(null, null);
                }
            }
        }
        
        private V getValueInSnapshot() {
            return this.allowNonRepeatableRead() ? null : this.oldValueSupplier.apply(this.key);
        }
    }
    
    public static class LockDecisionMaker<K, V> extends TxDecisionMaker<K, V>
    {
        LockDecisionMaker(final int n, final Transaction transaction) {
            super(n, transaction);
        }
        
        @Override
        public MVMap.Decision decide(final VersionedValue<V> versionedValue, final VersionedValue<V> versionedValue2) {
            MVMap.Decision decision = super.decide(versionedValue, versionedValue2);
            if (versionedValue == null) {
                assert decision == MVMap.Decision.PUT;
                decision = this.setDecision(MVMap.Decision.REMOVE);
            }
            return decision;
        }
        
        @Override
        V getNewValue(final VersionedValue<V> versionedValue) {
            return (versionedValue == null) ? null : versionedValue.getCurrentValue();
        }
    }
    
    public static final class RepeatableReadLockDecisionMaker<K, V> extends LockDecisionMaker<K, V>
    {
        private final DataType<VersionedValue<V>> valueType;
        private final Function<K, V> snapshotValueSupplier;
        
        RepeatableReadLockDecisionMaker(final int n, final Transaction transaction, final DataType<VersionedValue<V>> valueType, final Function<K, V> snapshotValueSupplier) {
            super(n, transaction);
            this.valueType = valueType;
            this.snapshotValueSupplier = snapshotValueSupplier;
        }
        
        @Override
        MVMap.Decision logAndDecideToPut(final VersionedValue<V> versionedValue, final V v) {
            final V apply = this.snapshotValueSupplier.apply(this.key);
            if (apply != null && (versionedValue == null || this.valueType.compare(VersionedValueCommitted.getInstance(apply), versionedValue) != 0)) {
                throw DataUtils.newMVStoreException(105, "", new Object[0]);
            }
            return super.logAndDecideToPut(versionedValue, v);
        }
    }
}
