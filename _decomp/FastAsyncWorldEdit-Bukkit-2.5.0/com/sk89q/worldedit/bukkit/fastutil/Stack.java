// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil;

public interface Stack<K>
{
    void push(final K p0);
    
    K pop();
    
    boolean isEmpty();
    
    default K top() {
        return this.peek(0);
    }
    
    default K peek(final int i) {
        throw new UnsupportedOperationException();
    }
}
