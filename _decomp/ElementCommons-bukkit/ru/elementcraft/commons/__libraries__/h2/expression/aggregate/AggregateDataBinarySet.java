// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

abstract class AggregateDataBinarySet extends AggregateData
{
    abstract void add(final SessionLocal p0, final Value p1, final Value p2);
    
    @Override
    final void add(final SessionLocal sessionLocal, final Value value) {
        throw DbException.getInternalError();
    }
}
