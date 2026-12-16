// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import java.util.List;

public class StateLevel
{
    private final long size;
    private final List<Object> parts;
    
    public StateLevel(final long size, final List<Object> parts) {
        this.size = size;
        this.parts = parts;
    }
    
    public boolean isFull() {
        return this.size == this.parts.size();
    }
    
    public long getSize() {
        return this.size;
    }
    
    public List<Object> getParts() {
        return this.parts;
    }
    
    @Override
    public String toString() {
        return "StateLevel [size=" + this.size + ", parts=" + this.parts + "]";
    }
}
