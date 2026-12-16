// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.sequences;

import kotlin.collections.EmptyIterator;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c2\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0096\u0002J\u0010\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\f" }, d2 = { "Lkotlin/sequences/EmptySequence;", "Lkotlin/sequences/Sequence;", "", "Lkotlin/sequences/DropTakeSequence;", "<init>", "()V", "iterator", "", "drop", "n", "", "take", "kotlin-stdlib" })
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
