// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

import java.math.BigDecimal;

public abstract class JSONTarget<R>
{
    public abstract void startObject();
    
    public abstract void endObject();
    
    public abstract void startArray();
    
    public abstract void endArray();
    
    public abstract void member(final String p0);
    
    public abstract void valueNull();
    
    public abstract void valueFalse();
    
    public abstract void valueTrue();
    
    public abstract void valueNumber(final BigDecimal p0);
    
    public abstract void valueString(final String p0);
    
    public abstract boolean isPropertyExpected();
    
    public abstract boolean isValueSeparatorExpected();
    
    public abstract R getResult();
}
