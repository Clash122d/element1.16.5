// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.value.Value;

public interface ResultTarget
{
    void addRow(final Value... p0);
    
    long getRowCount();
    
    void limitsWereApplied();
}
