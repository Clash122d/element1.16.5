// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Collections;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import java.util.ArrayList;
import java.util.TreeSet;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

final class AggregateDataCollecting extends AggregateData implements Iterable<Value>
{
    private final boolean distinct;
    private final boolean orderedWithOrder;
    private final NullCollectionMode nullCollectionMode;
    Collection<Value> values;
    private Value shared;
    
    AggregateDataCollecting(final boolean distinct, final boolean orderedWithOrder, final NullCollectionMode nullCollectionMode) {
        this.distinct = distinct;
        this.orderedWithOrder = orderedWithOrder;
        this.nullCollectionMode = nullCollectionMode;
    }
    
    @Override
    void add(final SessionLocal sessionLocal, final Value value) {
        if (this.nullCollectionMode == NullCollectionMode.IGNORED && this.isNull(value)) {
            return;
        }
        Collection<Value> values = this.values;
        if (values == null) {
            if (this.distinct) {
                Object o = sessionLocal.getDatabase().getCompareMode();
                if (this.orderedWithOrder) {
                    o = Comparator.comparing(value2 -> ((ValueRow)value2).getList()[0], (Comparator<? super Object>)o);
                }
                values = new TreeSet<Value>((Comparator<? super Value>)o);
            }
            else {
                values = new ArrayList<Value>();
            }
            this.values = values;
        }
        if (this.nullCollectionMode == NullCollectionMode.EXCLUDED && this.isNull(value)) {
            return;
        }
        values.add(value);
    }
    
    private boolean isNull(final Value value) {
        return (this.orderedWithOrder ? ((ValueRow)value).getList()[0] : value) == ValueNull.INSTANCE;
    }
    
    @Override
    Value getValue(final SessionLocal sessionLocal) {
        return null;
    }
    
    int getCount() {
        return (this.values != null) ? this.values.size() : 0;
    }
    
    Value[] getArray() {
        final Collection<Value> values = this.values;
        if (values == null) {
            return null;
        }
        return values.toArray(Value.EMPTY_VALUES);
    }
    
    @Override
    public Iterator<Value> iterator() {
        return (this.values != null) ? this.values.iterator() : Collections.emptyIterator();
    }
    
    void setSharedArgument(final Value shared) {
        if (this.shared == null) {
            this.shared = shared;
        }
        else if (!this.shared.equals(shared)) {
            throw DbException.get(90008, "Inverse distribution function argument", this.shared.getTraceSQL() + "<>" + shared.getTraceSQL());
        }
    }
    
    Value getSharedArgument() {
        return this.shared;
    }
    
    enum NullCollectionMode
    {
        IGNORED, 
        EXCLUDED, 
        USED_OR_IMPOSSIBLE;
    }
}
