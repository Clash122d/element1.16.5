// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public interface ResultExternal
{
    void reset();
    
    Value[] next();
    
    int addRow(final Value[] p0);
    
    int addRows(final Collection<Value[]> p0);
    
    void close();
    
    int removeRow(final Value[] p0);
    
    boolean contains(final Value[] p0);
    
    ResultExternal createShallowCopy();
}
