// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface ReferenceObjectPair<K, V> extends Pair<K, V>
{
    default <K, V> ReferenceObjectPair<K, V> of(final K left, final V right) {
        return new ReferenceObjectImmutablePair<K, V>(left, right);
    }
}
