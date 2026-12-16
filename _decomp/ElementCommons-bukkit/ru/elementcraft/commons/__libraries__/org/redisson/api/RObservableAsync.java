// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public interface RObservableAsync
{
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
    
    RFuture<Void> removeListenerAsync(final int p0);
}
