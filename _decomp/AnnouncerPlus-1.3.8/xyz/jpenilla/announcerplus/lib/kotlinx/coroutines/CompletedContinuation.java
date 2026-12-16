// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BZ\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012%\b\u0002\u0010\u0005\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J&\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J`\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042%\b\u0002\u0010\u0005\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\u001a\u0010\u001d\u001a\u00020\u000b2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001f2\u0006\u0010\n\u001a\u00020\u0007J\t\u0010 \u001a\u00020!H\u00d6\u0001R\u0012\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\f\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R-\u0010\u0005\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\"" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedContinuation;", "", "result", "cancelHandler", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancelHandler;", "onCancellation", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "cause", "", "idempotentResume", "cancelCause", "(Ljava/lang/Object;Lkotlinx/coroutines/CancelHandler;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Ljava/lang/Throwable;)V", "cancelled", "", "getCancelled", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "invokeHandlers", "cont", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl;", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class CompletedContinuation
{
    @JvmField
    @Nullable
    public final Object result;
    @JvmField
    @Nullable
    public final CancelHandler cancelHandler;
    @JvmField
    @Nullable
    public final Function1<Throwable, Unit> onCancellation;
    @JvmField
    @Nullable
    public final Object idempotentResume;
    @JvmField
    @Nullable
    public final Throwable cancelCause;
    
    public final boolean getCancelled() {
        return this.cancelCause != null;
    }
    
    public final void invokeHandlers(@NotNull final CancellableContinuationImpl<?> cont, @NotNull final Throwable cause) {
        final CancelHandler cancelHandler = this.cancelHandler;
        if (cancelHandler != null) {
            final CancelHandler it = cancelHandler;
            final int n = 0;
            cont.callCancelHandler(it, cause);
        }
        final Function1<Throwable, Unit> onCancellation = this.onCancellation;
        if (onCancellation != null) {
            final Function1 it2 = onCancellation;
            final int n2 = 0;
            cont.callOnCancellation(it2, cause);
        }
    }
    
    public CompletedContinuation(@Nullable final Object result, @Nullable final CancelHandler cancelHandler, @Nullable final Function1<? super Throwable, Unit> onCancellation, @Nullable final Object idempotentResume, @Nullable final Throwable cancelCause) {
        this.result = result;
        this.cancelHandler = cancelHandler;
        this.onCancellation = (Function1<Throwable, Unit>)onCancellation;
        this.idempotentResume = idempotentResume;
        this.cancelCause = cancelCause;
    }
    
    @Nullable
    public final Object component1() {
        return this.result;
    }
    
    @Nullable
    public final CancelHandler component2() {
        return this.cancelHandler;
    }
    
    @Nullable
    public final Function1<Throwable, Unit> component3() {
        return this.onCancellation;
    }
    
    @Nullable
    public final Object component4() {
        return this.idempotentResume;
    }
    
    @Nullable
    public final Throwable component5() {
        return this.cancelCause;
    }
    
    @NotNull
    public final CompletedContinuation copy(@Nullable final Object result, @Nullable final CancelHandler cancelHandler, @Nullable final Function1<? super Throwable, Unit> onCancellation, @Nullable final Object idempotentResume, @Nullable final Throwable cancelCause) {
        return new CompletedContinuation(result, cancelHandler, onCancellation, idempotentResume, cancelCause);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "CompletedContinuation(result=" + this.result + ", cancelHandler=" + this.cancelHandler + ", onCancellation=" + this.onCancellation + ", idempotentResume=" + this.idempotentResume + ", cancelCause=" + this.cancelCause + ")";
    }
    
    @Override
    public int hashCode() {
        final Object result = this.result;
        final int n = ((result != null) ? result.hashCode() : 0) * 31;
        final CancelHandler cancelHandler = this.cancelHandler;
        final int n2 = (n + ((cancelHandler != null) ? cancelHandler.hashCode() : 0)) * 31;
        final Function1<Throwable, Unit> onCancellation = this.onCancellation;
        final int n3 = (n2 + ((onCancellation != null) ? onCancellation.hashCode() : 0)) * 31;
        final Object idempotentResume = this.idempotentResume;
        final int n4 = (n3 + ((idempotentResume != null) ? idempotentResume.hashCode() : 0)) * 31;
        final Throwable cancelCause = this.cancelCause;
        return n4 + ((cancelCause != null) ? cancelCause.hashCode() : 0);
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof CompletedContinuation) {
                final CompletedContinuation completedContinuation = (CompletedContinuation)o;
                if (Intrinsics.areEqual(this.result, completedContinuation.result) && Intrinsics.areEqual(this.cancelHandler, completedContinuation.cancelHandler) && Intrinsics.areEqual(this.onCancellation, completedContinuation.onCancellation) && Intrinsics.areEqual(this.idempotentResume, completedContinuation.idempotentResume) && Intrinsics.areEqual(this.cancelCause, completedContinuation.cancelCause)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
