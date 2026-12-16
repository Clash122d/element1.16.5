// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.reactivestreams;

public interface Publisher<T>
{
    void subscribe(final Subscriber<? super T> p0);
}
