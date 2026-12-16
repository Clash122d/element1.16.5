// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.util.HasSQL;

public abstract class ExtTypeInfo implements HasSQL
{
    @Override
    public String toString() {
        return this.getSQL(1);
    }
}
