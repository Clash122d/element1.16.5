// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

public interface CacheWithNotNullValues<K, V>
{
    @NotNull
    V computeIfAbsent(final K p0, @NotNull final Function0<? extends V> p1);
}
