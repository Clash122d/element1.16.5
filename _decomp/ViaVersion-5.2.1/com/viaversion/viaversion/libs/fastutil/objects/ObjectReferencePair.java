// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.fastutil.objects;

import com.viaversion.viaversion.libs.fastutil.Pair;

public interface ObjectReferencePair<K, V> extends Pair<K, V>
{
    default <K, V> ObjectReferencePair<K, V> of(final K left, final V right) {
        return new ObjectReferenceImmutablePair<K, V>(left, right);
    }
}
