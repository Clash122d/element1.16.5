// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Stack;

public interface ShortStack extends Stack<Short>
{
    void push(final short p0);
    
    short popShort();
    
    short topShort();
    
    short peekShort(final int p0);
    
    @Deprecated
    default void push(final Short o) {
        this.push((short)o);
    }
    
    @Deprecated
    default Short pop() {
        return this.popShort();
    }
    
    @Deprecated
    default Short top() {
        return this.topShort();
    }
    
    @Deprecated
    default Short peek(final int i) {
        return this.peekShort(i);
    }
}
