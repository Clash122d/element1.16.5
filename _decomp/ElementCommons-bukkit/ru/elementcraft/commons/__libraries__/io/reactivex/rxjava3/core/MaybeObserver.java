// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;

public interface MaybeObserver<T>
{
    void onSubscribe(@NonNull final Disposable d);
    
    void onSuccess(@NonNull final T t);
    
    void onError(@NonNull final Throwable e);
    
    void onComplete();
}
