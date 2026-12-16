// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.sequences;

import kotlin.coroutines.intrinsics.IntrinsicsKt;
import java.util.Collection;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.SinceKotlin;
import kotlin.coroutines.RestrictsSuspension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B\t\b\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH¦@¢\u0006\u0002\u0010\fJ\u001c\u0010\t\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\t\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0086@¢\u0006\u0002\u0010\u0012¨\u0006\u0013" }, d2 = { "Lkotlin/sequences/SequenceScope;", "T", "", "<init>", "()V", "yield", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "yieldAll", "iterator", "", "(Ljava/util/Iterator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "elements", "", "(Ljava/lang/Iterable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sequence", "Lkotlin/sequences/Sequence;", "(Lkotlin/sequences/Sequence;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin-stdlib" })
@RestrictsSuspension
@SinceKotlin(version = "1.3")
public abstract class SequenceScope<T>
{
    @Nullable
    public abstract Object yield(final T p0, @NotNull final Continuation<? super Unit> p1);
    
    @Nullable
    public abstract Object yieldAll(@NotNull final Iterator<? extends T> p0, @NotNull final Continuation<? super Unit> p1);
    
    @Nullable
    public final Object yieldAll(@NotNull final Iterable<? extends T> elements, @NotNull final Continuation<? super Unit> $completion) {
        if (elements instanceof Collection && ((Collection)elements).isEmpty()) {
            return Unit.INSTANCE;
        }
        final Object yieldAll = this.yieldAll(elements.iterator(), $completion);
        if (yieldAll == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return yieldAll;
        }
        return Unit.INSTANCE;
    }
    
    @Nullable
    public final Object yieldAll(@NotNull final Sequence<? extends T> sequence, @NotNull final Continuation<? super Unit> $completion) {
        final Object yieldAll = this.yieldAll(sequence.iterator(), $completion);
        if (yieldAll == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return yieldAll;
        }
        return Unit.INSTANCE;
    }
}
