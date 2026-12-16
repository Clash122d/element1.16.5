// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Cancellable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;

public interface FlowableEmitter<T> extends Emitter<T>
{
    void setDisposable(@Nullable final Disposable d);
    
    void setCancellable(@Nullable final Cancellable c);
    
    long requested();
    
    boolean isCancelled();
    
    @NonNull
    FlowableEmitter<T> serialize();
    
    boolean tryOnError(@NonNull final Throwable t);
}
