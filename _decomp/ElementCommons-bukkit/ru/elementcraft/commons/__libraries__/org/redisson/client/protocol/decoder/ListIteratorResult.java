// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

public class ListIteratorResult<V>
{
    private final V element;
    private final long size;
    
    public ListIteratorResult(final V element, final long size) {
        this.element = element;
        this.size = size;
    }
    
    public V getElement() {
        return this.element;
    }
    
    public long getSize() {
        return this.size;
    }
}
