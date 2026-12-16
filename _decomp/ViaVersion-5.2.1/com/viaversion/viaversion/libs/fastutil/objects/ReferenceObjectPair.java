// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.fastutil.objects;

import com.viaversion.viaversion.libs.fastutil.Pair;

public interface ReferenceObjectPair<K, V> extends Pair<K, V>
{
    default <K, V> ReferenceObjectPair<K, V> of(final K left, final V right) {
        return new ReferenceObjectImmutablePair<K, V>(left, right);
    }
}
