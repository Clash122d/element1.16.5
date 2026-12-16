// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

final class AggregateDataCount extends AggregateData
{
    private final boolean all;
    private long count;
    
    AggregateDataCount(final boolean all) {
        this.all = all;
    }
    
    @Override
    void add(final SessionLocal sessionLocal, final Value value) {
        if (this.all || value != ValueNull.INSTANCE) {
            ++this.count;
        }
    }
    
    @Override
    Value getValue(final SessionLocal sessionLocal) {
        return ValueBigint.get(this.count);
    }
}
