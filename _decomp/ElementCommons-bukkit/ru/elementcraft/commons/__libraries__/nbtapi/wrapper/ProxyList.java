// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.wrapper;

public interface ProxyList<T extends NBTProxy> extends Iterable<T>
{
    T addCompound();
    
    int size();
    
    boolean isEmpty();
    
    T get(final int p0);
    
    void remove(final int p0);
}
