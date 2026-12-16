// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Stack;

public interface ByteStack extends Stack<Byte>
{
    void push(final byte p0);
    
    byte popByte();
    
    byte topByte();
    
    byte peekByte(final int p0);
    
    @Deprecated
    default void push(final Byte o) {
        this.push((byte)o);
    }
    
    @Deprecated
    default Byte pop() {
        return this.popByte();
    }
    
    @Deprecated
    default Byte top() {
        return this.topByte();
    }
    
    @Deprecated
    default Byte peek(final int i) {
        return this.peekByte(i);
    }
}
