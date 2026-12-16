// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.flowables;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public abstract class GroupedFlowable<K, T> extends Flowable<T>
{
    final K key;
    
    protected GroupedFlowable(@Nullable final K key) {
        this.key = key;
    }
    
    @Nullable
    public K getKey() {
        return this.key;
    }
}
