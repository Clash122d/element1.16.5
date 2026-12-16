// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.sequences;

import xyz.jpenilla.announcerplus.lib.kotlin.collections.EmptyIterator;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\b\u00c2\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0096\u0002J\u0010\u0010\n\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/EmptySequence;", "Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/DropTakeSequence;", "()V", "drop", "n", "", "iterator", "", "take", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
final class EmptySequence implements Sequence, DropTakeSequence
{
    @NotNull
    public static final EmptySequence INSTANCE;
    
    private EmptySequence() {
    }
    
    @NotNull
    @Override
    public Iterator iterator() {
        return EmptyIterator.INSTANCE;
    }
    
    @NotNull
    @Override
    public EmptySequence drop(final int n) {
        return EmptySequence.INSTANCE;
    }
    
    @NotNull
    @Override
    public EmptySequence take(final int n) {
        return EmptySequence.INSTANCE;
    }
    
    static {
        INSTANCE = new EmptySequence();
    }
}
