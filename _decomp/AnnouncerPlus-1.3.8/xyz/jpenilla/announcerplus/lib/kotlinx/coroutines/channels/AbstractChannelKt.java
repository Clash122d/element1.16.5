// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\u001a#\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0000\u0010\u0014*\u0004\u0018\u00010\u0015H\u0082\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0016\u001a%\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0000\u0010\u0014*\u0006\u0012\u0002\b\u00030\u0017H\u0082\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0018\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u0016\u0010\b\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003\"\u0016\u0010\n\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0003\"\u0016\u0010\f\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\r\u0010\u0003\"\u000e\u0010\u000e\u001a\u00020\u000fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u000fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u000fX\u0080T¢\u0006\u0002\n\u0000*(\b\u0000\u0010\u0019\"\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u001c0\u001a2\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u001c0\u001a\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d" }, d2 = { "EMPTY", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "getEMPTY$annotations", "()V", "ENQUEUE_FAILED", "getENQUEUE_FAILED$annotations", "HANDLER_INVOKED", "getHANDLER_INVOKED$annotations", "OFFER_FAILED", "getOFFER_FAILED$annotations", "OFFER_SUCCESS", "getOFFER_SUCCESS$annotations", "POLL_FAILED", "getPOLL_FAILED$annotations", "RECEIVE_NULL_ON_CLOSE", "", "RECEIVE_RESULT", "RECEIVE_THROWS_ON_CLOSE", "toResult", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ValueOrClosed;", "E", "", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;", "(Lkotlinx/coroutines/channels/Closed;)Ljava/lang/Object;", "Handler", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class AbstractChannelKt
{
    public static final int RECEIVE_THROWS_ON_CLOSE = 0;
    public static final int RECEIVE_NULL_ON_CLOSE = 1;
    public static final int RECEIVE_RESULT = 2;
    @JvmField
    @NotNull
    public static final Symbol EMPTY;
    @JvmField
    @NotNull
    public static final Symbol OFFER_SUCCESS;
    @JvmField
    @NotNull
    public static final Symbol OFFER_FAILED;
    @JvmField
    @NotNull
    public static final Symbol POLL_FAILED;
    @JvmField
    @NotNull
    public static final Symbol ENQUEUE_FAILED;
    @JvmField
    @NotNull
    public static final Symbol HANDLER_INVOKED;
    
    private static final <E> Object toResult(final Object $this$toResult) {
        final int $i$f$toResult = 0;
        Object o;
        if ($this$toResult instanceof Closed) {
            final ValueOrClosed.Companion companion = ValueOrClosed.Companion;
            final Throwable cause$iv = ((Closed)$this$toResult).closeCause;
            final int n = 0;
            o = ValueOrClosed.constructor-impl(new ValueOrClosed.Closed(cause$iv));
        }
        else {
            final ValueOrClosed.Companion companion2 = ValueOrClosed.Companion;
            final Object value$iv = $this$toResult;
            final int n2 = 0;
            o = ValueOrClosed.constructor-impl(value$iv);
        }
        return o;
    }
    
    private static final <E> Object toResult(final Closed<?> $this$toResult) {
        final int $i$f$toResult = 0;
        final ValueOrClosed.Companion companion = ValueOrClosed.Companion;
        final Throwable cause$iv = $this$toResult.closeCause;
        final int n = 0;
        return ValueOrClosed.constructor-impl(new ValueOrClosed.Closed(cause$iv));
    }
    
    static {
        EMPTY = new Symbol("EMPTY");
        OFFER_SUCCESS = new Symbol("OFFER_SUCCESS");
        OFFER_FAILED = new Symbol("OFFER_FAILED");
        POLL_FAILED = new Symbol("POLL_FAILED");
        ENQUEUE_FAILED = new Symbol("ENQUEUE_FAILED");
        HANDLER_INVOKED = new Symbol("ON_CLOSE_HANDLER_INVOKED");
    }
}
