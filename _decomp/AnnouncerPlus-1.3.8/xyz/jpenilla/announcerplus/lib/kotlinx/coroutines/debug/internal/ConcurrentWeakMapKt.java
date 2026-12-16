// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.debug.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\"\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0000\n\u0000\u001a\b\u0010\b\u001a\u00020\tH\u0002\u001a\u000e\u0010\n\u001a\u00020\u0003*\u0004\u0018\u00010\u000bH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "MAGIC", "", "MARKED_NULL", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/Marked;", "MARKED_TRUE", "MIN_CAPACITY", "REHASH", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "noImpl", "", "mark", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class ConcurrentWeakMapKt
{
    private static final int MAGIC = -1640531527;
    private static final int MIN_CAPACITY = 16;
    private static final Symbol REHASH;
    private static final Marked MARKED_NULL;
    private static final Marked MARKED_TRUE;
    
    private static final Marked mark(final Object $this$mark) {
        return ($this$mark == null) ? ConcurrentWeakMapKt.MARKED_NULL : (Intrinsics.areEqual($this$mark, true) ? ConcurrentWeakMapKt.MARKED_TRUE : new Marked($this$mark));
    }
    
    private static final Void noImpl() {
        throw new UnsupportedOperationException("not implemented");
    }
    
    static {
        REHASH = new Symbol("REHASH");
        MARKED_NULL = new Marked(null);
        MARKED_TRUE = new Marked(true);
    }
}
