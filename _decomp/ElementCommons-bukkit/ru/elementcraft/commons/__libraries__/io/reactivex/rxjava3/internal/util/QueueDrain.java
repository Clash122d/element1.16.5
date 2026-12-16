// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;

public interface QueueDrain<T, U>
{
    boolean cancelled();
    
    boolean done();
    
    Throwable error();
    
    boolean enter();
    
    long requested();
    
    long produced(final long n);
    
    int leave(final int m);
    
    boolean accept(final Subscriber<? super U> a, final T v);
}
