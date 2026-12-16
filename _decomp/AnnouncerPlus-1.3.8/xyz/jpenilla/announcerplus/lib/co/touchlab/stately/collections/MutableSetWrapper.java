// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.collections;

import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMutableSet;
import java.util.Set;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0012
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010#
                                                   \u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\u0010\u0005R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0080\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007"\u0004\b\b\u0010\u0005¨\u0006	""" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/MutableSetWrapper;", "E", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/MutableCollectionWrapper;", "", "set", "(Ljava/util/Set;)V", "getSet$stately_concurrent_collections", "()Ljava/util/Set;", "setSet$stately_concurrent_collections", "stately-concurrent-collections" })
public final class MutableSetWrapper<E> extends MutableCollectionWrapper<E> implements Set<E>, KMutableSet
{
    @NotNull
    private Set<E> set;
    
    public MutableSetWrapper(@NotNull final Set<E> set) {
        Intrinsics.checkNotNullParameter(set, "set");
        super(set);
        this.set = set;
    }
    
    @NotNull
    public final Set<E> getSet$stately_concurrent_collections() {
        return this.set;
    }
    
    public final void setSet$stately_concurrent_collections(@NotNull final Set<E> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.set = <set-?>;
    }
}
