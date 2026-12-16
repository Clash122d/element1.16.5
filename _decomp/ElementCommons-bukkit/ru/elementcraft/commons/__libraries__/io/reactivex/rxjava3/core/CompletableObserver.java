// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;

public interface CompletableObserver
{
    void onSubscribe(@NonNull final Disposable d);
    
    void onComplete();
    
    void onError(@NonNull final Throwable e);
}
