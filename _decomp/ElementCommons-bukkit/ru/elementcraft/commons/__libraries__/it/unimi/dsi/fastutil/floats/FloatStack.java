// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Stack;

public interface FloatStack extends Stack<Float>
{
    void push(final float p0);
    
    float popFloat();
    
    float topFloat();
    
    float peekFloat(final int p0);
    
    @Deprecated
    default void push(final Float o) {
        this.push((float)o);
    }
    
    @Deprecated
    default Float pop() {
        return this.popFloat();
    }
    
    @Deprecated
    default Float top() {
        return this.topFloat();
    }
    
    @Deprecated
    default Float peek(final int i) {
        return this.peekFloat(i);
    }
}
