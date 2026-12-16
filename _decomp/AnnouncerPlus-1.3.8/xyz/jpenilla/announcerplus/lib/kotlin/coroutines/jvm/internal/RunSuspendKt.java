// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.ContinuationKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\u00020\u00012\u001c\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007" }, d2 = { "runSuspend", "", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;)V", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
public final class RunSuspendKt
{
    @SinceKotlin(version = "1.3")
    public static final void runSuspend(@NotNull final Function1<? super Continuation<? super Unit>, ?> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final RunSuspend run = new RunSuspend();
        ContinuationKt.startCoroutine((Function1<? super Continuation<? super Object>, ?>)block, (Continuation<? super Object>)run);
        run.await();
    }
}
