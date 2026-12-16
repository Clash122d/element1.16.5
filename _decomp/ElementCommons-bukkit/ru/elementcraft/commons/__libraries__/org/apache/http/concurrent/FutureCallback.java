// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.concurrent;

public interface FutureCallback<T>
{
    void completed(final T p0);
    
    void failed(final Exception p0);
    
    void cancelled();
}
