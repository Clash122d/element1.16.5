// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public interface ParameterInterface
{
    void setValue(final Value p0, final boolean p1);
    
    Value getParamValue();
    
    void checkSet() throws DbException;
    
    boolean isValueSet();
    
    TypeInfo getType();
    
    int getNullable();
}
