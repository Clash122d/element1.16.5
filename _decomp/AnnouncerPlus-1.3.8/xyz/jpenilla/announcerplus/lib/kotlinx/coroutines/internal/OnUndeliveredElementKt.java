// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineExceptionHandlerKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u0004*\u0018\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u00030\u0001j\b\u0012\u0004\u0012\u0002H\u0004`\u00052\u0006\u0010\u0006\u001a\u0002H\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\u0010\t\u001a=\u0010\n\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004*\u0018\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u00030\u0001j\b\u0012\u0004\u0012\u0002H\u0004`\u00052\u0006\u0010\u0006\u001a\u0002H\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\u0010\u000b\u001aC\u0010\f\u001a\u0004\u0018\u00010\r\"\u0004\b\u0000\u0010\u0004*\u0018\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u00030\u0001j\b\u0012\u0004\u0012\u0002H\u0004`\u00052\u0006\u0010\u0006\u001a\u0002H\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0002\u0010\u000f**\b\u0000\u0010\u0010\u001a\u0004\b\u0000\u0010\u0004\"\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u00030\u00012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0011" }, d2 = { "bindCancellationFun", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OnUndeliveredElement;", "element", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)Lkotlin/jvm/functions/Function1;", "callUndeliveredElement", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", "callUndeliveredElementCatchingException", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/UndeliveredElementException;", "undeliveredElementException", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlinx/coroutines/internal/UndeliveredElementException;)Lkotlinx/coroutines/internal/UndeliveredElementException;", "OnUndeliveredElement", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class OnUndeliveredElementKt
{
    @Nullable
    public static final <E> UndeliveredElementException callUndeliveredElementCatchingException(@NotNull final Function1<? super E, Unit> $this$callUndeliveredElementCatchingException, final E element, @Nullable final UndeliveredElementException undeliveredElementException) {
        try {
            $this$callUndeliveredElementCatchingException.invoke(element);
        }
        catch (final Throwable ex) {
            if (undeliveredElementException == null || undeliveredElementException.getCause() == ex) {
                return new UndeliveredElementException("Exception in undelivered element handler for " + element, ex);
            }
            final Throwable $this$addSuppressedThrowable$iv = undeliveredElementException;
            final int $i$f$addSuppressedThrowable = 0;
            ExceptionsKt__ExceptionsKt.addSuppressed($this$addSuppressedThrowable$iv, ex);
        }
        return undeliveredElementException;
    }
    
    public static final <E> void callUndeliveredElement(@NotNull final Function1<? super E, Unit> $this$callUndeliveredElement, final E element, @NotNull final CoroutineContext context) {
        final UndeliveredElementException callUndeliveredElementCatchingException = callUndeliveredElementCatchingException($this$callUndeliveredElement, element, null);
        if (callUndeliveredElementCatchingException != null) {
            final UndeliveredElementException ex = callUndeliveredElementCatchingException;
            final int n = 0;
            CoroutineExceptionHandlerKt.handleCoroutineException(context, ex);
        }
    }
    
    @NotNull
    public static final <E> Function1<Throwable, Unit> bindCancellationFun(@NotNull final Function1<? super E, Unit> $this$bindCancellationFun, final E element, @NotNull final CoroutineContext context) {
        return (Function1<Throwable, Unit>)new OnUndeliveredElementKt$bindCancellationFun.OnUndeliveredElementKt$bindCancellationFun$1((Function1)$this$bindCancellationFun, (Object)element, context);
    }
}
