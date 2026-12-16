// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

public interface Emitter<T>
{
    void onNext(@NonNull final T value);
    
    void onError(@NonNull final Throwable error);
    
    void onComplete();
}
