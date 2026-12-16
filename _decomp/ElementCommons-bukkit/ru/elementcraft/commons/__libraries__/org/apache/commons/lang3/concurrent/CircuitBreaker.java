// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

public interface CircuitBreaker<T>
{
    boolean checkState();
    
    void close();
    
    boolean incrementAndCheckState(final T p0);
    
    boolean isClosed();
    
    boolean isOpen();
    
    void open();
}
