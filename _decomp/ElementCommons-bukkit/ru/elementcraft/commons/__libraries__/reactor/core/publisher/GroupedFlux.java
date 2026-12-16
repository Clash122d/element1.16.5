// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.NonNull;

public abstract class GroupedFlux<K, V> extends Flux<V>
{
    @NonNull
    public abstract K key();
}
