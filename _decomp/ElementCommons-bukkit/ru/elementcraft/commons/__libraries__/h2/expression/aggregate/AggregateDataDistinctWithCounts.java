// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.TreeMap;

final class AggregateDataDistinctWithCounts extends AggregateData
{
    private final boolean ignoreNulls;
    private final int maxDistinctCount;
    private TreeMap<Value, LongDataCounter> values;
    
    AggregateDataDistinctWithCounts(final boolean ignoreNulls, final int maxDistinctCount) {
        this.ignoreNulls = ignoreNulls;
        this.maxDistinctCount = maxDistinctCount;
    }
    
    @Override
    void add(final SessionLocal sessionLocal, final Value value) {
        if (this.ignoreNulls && value == ValueNull.INSTANCE) {
            return;
        }
        if (this.values == null) {
            this.values = new TreeMap<Value, LongDataCounter>(sessionLocal.getDatabase().getCompareMode());
        }
        LongDataCounter value2 = this.values.get(value);
        if (value2 == null) {
            if (this.values.size() >= this.maxDistinctCount) {
                return;
            }
            value2 = new LongDataCounter();
            this.values.put(value, value2);
        }
        final LongDataCounter longDataCounter = value2;
        ++longDataCounter.count;
    }
    
    @Override
    Value getValue(final SessionLocal sessionLocal) {
        return null;
    }
    
    TreeMap<Value, LongDataCounter> getValues() {
        return this.values;
    }
}
