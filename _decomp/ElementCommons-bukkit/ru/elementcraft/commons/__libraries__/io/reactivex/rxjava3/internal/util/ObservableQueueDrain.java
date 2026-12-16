// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;

public interface ObservableQueueDrain<T, U>
{
    boolean cancelled();
    
    boolean done();
    
    Throwable error();
    
    boolean enter();
    
    int leave(final int m);
    
    void accept(final Observer<? super U> a, final T v);
}
