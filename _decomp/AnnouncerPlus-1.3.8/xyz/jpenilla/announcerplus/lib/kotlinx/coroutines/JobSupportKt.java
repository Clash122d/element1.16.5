// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016*\u0004\u0018\u00010\u0016H\u0000\u001a\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u0004\u0018\u00010\u0016H\u0000\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u0016\u0010\b\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003\"\u0016\u0010\u000b\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003\"\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0010\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0003\"\u0016\u0010\u0012\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0013\u0010\u0003\"\u000e\u0010\u0014\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018" }, d2 = { "COMPLETING_ALREADY", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "getCOMPLETING_ALREADY$annotations", "()V", "COMPLETING_RETRY", "getCOMPLETING_RETRY$annotations", "COMPLETING_WAITING_CHILDREN", "getCOMPLETING_WAITING_CHILDREN$annotations", "EMPTY_ACTIVE", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Empty;", "getEMPTY_ACTIVE$annotations", "EMPTY_NEW", "getEMPTY_NEW$annotations", "FALSE", "", "RETRY", "SEALED", "getSEALED$annotations", "TOO_LATE_TO_CANCEL", "getTOO_LATE_TO_CANCEL$annotations", "TRUE", "boxIncomplete", "", "unboxState", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class JobSupportKt
{
    private static final Symbol COMPLETING_ALREADY;
    @JvmField
    @NotNull
    public static final Symbol COMPLETING_WAITING_CHILDREN;
    private static final Symbol COMPLETING_RETRY;
    private static final Symbol TOO_LATE_TO_CANCEL;
    private static final int RETRY = -1;
    private static final int FALSE = 0;
    private static final int TRUE = 1;
    private static final Symbol SEALED;
    private static final Empty EMPTY_NEW;
    private static final Empty EMPTY_ACTIVE;
    
    @Nullable
    public static final Object boxIncomplete(@Nullable final Object $this$boxIncomplete) {
        return ($this$boxIncomplete instanceof Incomplete) ? new IncompleteStateBox((Incomplete)$this$boxIncomplete) : $this$boxIncomplete;
    }
    
    @Nullable
    public static final Object unboxState(@Nullable final Object $this$unboxState) {
        Object o = $this$unboxState;
        if (!($this$unboxState instanceof IncompleteStateBox)) {
            o = null;
        }
        final IncompleteStateBox incompleteStateBox = (IncompleteStateBox)o;
        Object state;
        if (incompleteStateBox == null || (state = incompleteStateBox.state) == null) {
            state = $this$unboxState;
        }
        return state;
    }
    
    static {
        COMPLETING_ALREADY = new Symbol("COMPLETING_ALREADY");
        COMPLETING_WAITING_CHILDREN = new Symbol("COMPLETING_WAITING_CHILDREN");
        COMPLETING_RETRY = new Symbol("COMPLETING_RETRY");
        TOO_LATE_TO_CANCEL = new Symbol("TOO_LATE_TO_CANCEL");
        SEALED = new Symbol("SEALED");
        EMPTY_NEW = new Empty(false);
        EMPTY_ACTIVE = new Empty(true);
    }
}
