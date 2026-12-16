// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

abstract class AggregateData
{
    abstract void add(final SessionLocal p0, final Value p1);
    
    abstract Value getValue(final SessionLocal p0);
}
