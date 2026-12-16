// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Stack;

public interface BooleanStack extends Stack<Boolean>
{
    void push(final boolean p0);
    
    boolean popBoolean();
    
    boolean topBoolean();
    
    boolean peekBoolean(final int p0);
    
    @Deprecated
    default void push(final Boolean o) {
        this.push((boolean)o);
    }
    
    @Deprecated
    default Boolean pop() {
        return this.popBoolean();
    }
    
    @Deprecated
    default Boolean top() {
        return this.topBoolean();
    }
    
    @Deprecated
    default Boolean peek(final int i) {
        return this.peekBoolean(i);
    }
}
