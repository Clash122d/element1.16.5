// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.reactivestreams;

public interface Subscription
{
    void request(final long p0);
    
    void cancel();
}
