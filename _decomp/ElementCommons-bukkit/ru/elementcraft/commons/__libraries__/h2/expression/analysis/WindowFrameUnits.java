// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.analysis;

public enum WindowFrameUnits
{
    ROWS, 
    RANGE, 
    GROUPS;
    
    public String getSQL() {
        return this.name();
    }
}
