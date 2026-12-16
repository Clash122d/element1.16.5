// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.sequences;

import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.IndexedValue;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\u0005J\u0015\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0007H\u0096\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/IndexingSequence;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue;", "sequence", "(Lkotlin/sequences/Sequence;)V", "iterator", "", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
public final class IndexingSequence<T> implements Sequence<IndexedValue<? extends T>>
{
    @NotNull
    private final Sequence<T> sequence;
    
    public IndexingSequence(@NotNull final Sequence<? extends T> sequence) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.sequence = (Sequence<T>)sequence;
    }
    
    @NotNull
    @Override
    public Iterator<IndexedValue<T>> iterator() {
        return (Iterator<IndexedValue<T>>)new IndexingSequence$iterator.IndexingSequence$iterator$1(this);
    }
}
