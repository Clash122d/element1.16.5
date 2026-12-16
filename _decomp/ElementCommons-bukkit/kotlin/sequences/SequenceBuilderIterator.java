// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.sequences;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.CoroutineContext;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import java.util.Iterator;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0013\u001a\u00020\u0014H\u0096\u0002J\u000e\u0010\u0015\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0016J\r\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010\u001cJ\u001c\u0010\u001d\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096@¢\u0006\u0002\u0010\u001fJ\u001b\u0010 \u001a\u00020\u00052\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\"H\u0016¢\u0006\u0002\u0010#R\u0012\u0010\b\u001a\u00060\tj\u0002`\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010$\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006(" }, d2 = { "Lkotlin/sequences/SequenceBuilderIterator;", "T", "Lkotlin/sequences/SequenceScope;", "", "Lkotlin/coroutines/Continuation;", "", "<init>", "()V", "state", "", "Lkotlin/sequences/State;", "nextValue", "Ljava/lang/Object;", "nextIterator", "nextStep", "getNextStep", "()Lkotlin/coroutines/Continuation;", "setNextStep", "(Lkotlin/coroutines/Continuation;)V", "hasNext", "", "next", "()Ljava/lang/Object;", "nextNotReady", "exceptionalState", "", "yield", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "yieldAll", "iterator", "(Ljava/util/Iterator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeWith", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "kotlin-stdlib" })
final class SequenceBuilderIterator<T> extends SequenceScope<T> implements Iterator<T>, Continuation<Unit>, KMappedMarker
{
    private int state;
    @Nullable
    private T nextValue;
    @Nullable
    private Iterator<? extends T> nextIterator;
    @Nullable
    private Continuation<? super Unit> nextStep;
    
    public SequenceBuilderIterator() {
    }
    
    @Nullable
    public final Continuation<Unit> getNextStep() {
        return (Continuation<Unit>)this.nextStep;
    }
    
    public final void setNextStep(@Nullable final Continuation<? super Unit> <set-?>) {
        this.nextStep = <set-?>;
    }
    
    @Override
    public boolean hasNext() {
        while (true) {
            switch (this.state) {
                case 0: {
                    break;
                }
                case 1: {
                    final Iterator<? extends T> nextIterator = this.nextIterator;
                    Intrinsics.checkNotNull(nextIterator);
                    if (nextIterator.hasNext()) {
                        this.state = 2;
                        return true;
                    }
                    this.nextIterator = null;
                    break;
                }
                case 4: {
                    return false;
                }
                case 2:
                case 3: {
                    return true;
                }
                default: {
                    throw this.exceptionalState();
                }
            }
            this.state = 5;
            final Continuation<? super Unit> nextStep = this.nextStep;
            Intrinsics.checkNotNull(nextStep);
            final Continuation step = nextStep;
            this.nextStep = null;
            final Continuation continuation = step;
            final Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        }
    }
    
    @Override
    public T next() {
        switch (this.state) {
            case 0:
            case 1: {
                return this.nextNotReady();
            }
            case 2: {
                this.state = 1;
                final Iterator<? extends T> nextIterator = this.nextIterator;
                Intrinsics.checkNotNull(nextIterator);
                return (T)nextIterator.next();
            }
            case 3: {
                this.state = 0;
                final Object result = this.nextValue;
                this.nextValue = null;
                return (T)result;
            }
            default: {
                throw this.exceptionalState();
            }
        }
    }
    
    private final T nextNotReady() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        return this.next();
    }
    
    private final Throwable exceptionalState() {
        return switch (this.state) {
            case 4 -> new NoSuchElementException();
            case 5 -> new IllegalStateException("Iterator has failed.");
            default -> new IllegalStateException("Unexpected state of the iterator: " + this.state);
        };
    }
    
    @Nullable
    @Override
    public Object yield(final T value, @NotNull final Continuation<? super Unit> $completion) {
        this.nextValue = value;
        this.state = 3;
        final Continuation c = $completion;
        final int n = 0;
        this.nextStep = c;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (coroutine_SUSPENDED == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        if (coroutine_SUSPENDED == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return coroutine_SUSPENDED;
        }
        return Unit.INSTANCE;
    }
    
    @Nullable
    @Override
    public Object yieldAll(@NotNull final Iterator<? extends T> iterator, @NotNull final Continuation<? super Unit> $completion) {
        if (!iterator.hasNext()) {
            return Unit.INSTANCE;
        }
        this.nextIterator = iterator;
        this.state = 2;
        final Continuation c = $completion;
        final int n = 0;
        this.nextStep = c;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (coroutine_SUSPENDED == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        if (coroutine_SUSPENDED == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return coroutine_SUSPENDED;
        }
        return Unit.INSTANCE;
    }
    
    @Override
    public void resumeWith(@NotNull final Object result) {
        ResultKt.throwOnFailure(result);
        this.state = 4;
    }
    
    @NotNull
    @Override
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
