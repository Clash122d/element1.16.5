// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function3;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a2\u0010\u0004\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00050\u00072\u0006\u0010\b\u001a\u0002H\u0006H\u0087\u0002¢\u0006\u0002\u0010\t\"\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0003*r\b\u0002\u0010\n\"5\b\u0001\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b¢\u0006\u0002\b\u000e25\b\u0001\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b¢\u0006\u0002\b\u000e¨\u0006\u000f" }, d2 = { "UNDEFINED_RESULT", "Lxyz/jpenilla/announcerplus/lib/kotlin/Result;", "", "Ljava/lang/Object;", "invoke", "R", "T", "Lxyz/jpenilla/announcerplus/lib/kotlin/DeepRecursiveFunction;", "value", "(Lkotlin/DeepRecursiveFunction;Ljava/lang/Object;)Ljava/lang/Object;", "DeepRecursiveFunctionBlock", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function3;", "Lxyz/jpenilla/announcerplus/lib/kotlin/DeepRecursiveScope;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
public final class DeepRecursiveKt
{
    @NotNull
    private static final Object UNDEFINED_RESULT;
    
    @SinceKotlin(version = "1.7")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class })
    public static final <T, R> R invoke(@NotNull final DeepRecursiveFunction<T, R> $this$invoke, final T value) {
        Intrinsics.checkNotNullParameter($this$invoke, "<this>");
        return new DeepRecursiveScopeImpl<Object, R>((Function3<? super DeepRecursiveScope<T, R>, ? super T, ? super Continuation<? super R>, ?>)$this$invoke.getBlock$kotlin_stdlib(), (T)value).runCallLoop();
    }
    
    static {
        final Result.Companion companion = Result.Companion;
        UNDEFINED_RESULT = Result.constructor-impl(IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED());
    }
}
