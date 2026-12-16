// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Cancellable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

public interface MaybeEmitter<T>
{
    void onSuccess(@NonNull final T t);
    
    void onError(@NonNull final Throwable t);
    
    void onComplete();
    
    void setDisposable(@Nullable final Disposable d);
    
    void setCancellable(@Nullable final Cancellable c);
    
    boolean isDisposed();
    
    boolean tryOnError(@NonNull final Throwable t);
}
