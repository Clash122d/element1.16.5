// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

public interface SimpleQueue<T>
{
    boolean offer(@NonNull final T value);
    
    boolean offer(@NonNull final T v1, @NonNull final T v2);
    
    @Nullable
    T poll() throws Throwable;
    
    boolean isEmpty();
    
    void clear();
}
