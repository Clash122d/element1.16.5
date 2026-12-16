// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.CancellableKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012'\u0010\u0004\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\n\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000bJ\b\u0010\r\u001a\u00020\bH\u0014R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/LazyStandaloneCoroutine;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/StandaloneCoroutine;", "parentContext", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)V", "continuation", "onStart", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class LazyStandaloneCoroutine extends StandaloneCoroutine
{
    private final Continuation<Unit> continuation;
    
    @Override
    protected void onStart() {
        CancellableKt.startCoroutineCancellable(this.continuation, this);
    }
    
    public LazyStandaloneCoroutine(@NotNull final CoroutineContext parentContext, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ?> block) {
        super(parentContext, false);
        this.continuation = IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted((Function2<? super LazyStandaloneCoroutine, ? super Continuation<? super Object>, ?>)block, this, (Continuation<? super Object>)this);
    }
}
