// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observables;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public abstract class GroupedObservable<K, T> extends Observable<T>
{
    final K key;
    
    protected GroupedObservable(@Nullable final K key) {
        this.key = key;
    }
    
    @Nullable
    public K getKey() {
        return this.key;
    }
}
