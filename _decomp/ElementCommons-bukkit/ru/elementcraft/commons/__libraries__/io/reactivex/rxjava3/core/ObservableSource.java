// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

@FunctionalInterface
public interface ObservableSource<T>
{
    void subscribe(@NonNull final Observer<? super T> observer);
}
