// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.time.ExperimentalTime;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.ExperimentalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DelayKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00004\n\u0000\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\u0010\u001a\u0002H\u0011\"\u0004\b\u0000\u0010\u00112\u001f\b\u0004\u0010\u0012\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0086H\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\u0017\u001aK\u0010\u0018\u001a\u00020\u0015\"\u0004\b\u0000\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u00110\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u001c\u0010\u001b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H\u0007\u00f8\u0001\u0000\u00f8\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001c\u0010\u0006\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\u0005\"\u0016\u0010\t\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003\"\u0016\u0010\u000b\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003\"\u0016\u0010\r\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000f\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f" }, d2 = { "ALREADY_SELECTED", "", "getALREADY_SELECTED$annotations", "()V", "getALREADY_SELECTED", "()Ljava/lang/Object;", "NOT_SELECTED", "getNOT_SELECTED$annotations", "getNOT_SELECTED", "RESUMED", "getRESUMED$annotations", "UNDECIDED", "getUNDECIDED$annotations", "selectOpSequenceNumber", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SeqNumber;", "getSelectOpSequenceNumber$annotations", "select", "R", "builder", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilder;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onTimeout", "timeout", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/Duration;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "onTimeout-0lHKgQg", "(Lkotlinx/coroutines/selects/SelectBuilder;DLkotlin/jvm/functions/Function1;)V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class SelectKt
{
    @NotNull
    private static final Object NOT_SELECTED;
    @NotNull
    private static final Object ALREADY_SELECTED;
    private static final Object UNDECIDED;
    private static final Object RESUMED;
    private static final SeqNumber selectOpSequenceNumber;
    
    @ExperimentalCoroutinesApi
    @ExperimentalTime
    public static final <R> void onTimeout-0lHKgQg(@NotNull final SelectBuilder<? super R> $this$onTimeout, final double timeout, @NotNull final Function1<? super Continuation<? super R>, ?> block) {
        $this$onTimeout.onTimeout(DelayKt.toDelayMillis-LRDsOJo(timeout), block);
    }
    
    @Nullable
    public static final <R> Object select(@NotNull final Function1<? super SelectBuilder<? super R>, Unit> builder, @NotNull final Continuation<? super R> $completion) {
        final int $i$f$select = 0;
        final Continuation uCont = $completion;
        final int n = 0;
        final SelectBuilderImpl scope = new SelectBuilderImpl(uCont);
        try {
            builder.invoke(scope);
        }
        catch (final Throwable e) {
            scope.handleBuilderException(e);
        }
        final Object result = scope.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    @Nullable
    private static final Object select$$forInline(@NotNull final Function1 builder, @NotNull final Continuation frame) {
        final int $i$f$select = 0;
        InlineMarker.mark(0);
        final Continuation uCont = frame;
        final int n = 0;
        final SelectBuilderImpl scope = new SelectBuilderImpl(uCont);
        try {
            builder.invoke(scope);
        }
        catch (final Throwable e) {
            scope.handleBuilderException(e);
        }
        final Object result = scope.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(frame);
        }
        InlineMarker.mark(1);
        return result;
    }
    
    @NotNull
    public static final Object getNOT_SELECTED() {
        return SelectKt.NOT_SELECTED;
    }
    
    @NotNull
    public static final Object getALREADY_SELECTED() {
        return SelectKt.ALREADY_SELECTED;
    }
    
    static {
        NOT_SELECTED = new Symbol("NOT_SELECTED");
        ALREADY_SELECTED = new Symbol("ALREADY_SELECTED");
        UNDECIDED = new Symbol("UNDECIDED");
        RESUMED = new Symbol("RESUMED");
        selectOpSequenceNumber = new SeqNumber();
    }
}
