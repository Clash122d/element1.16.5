// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableError<T> extends Flowable<T>
{
    final Supplier<? extends Throwable> errorSupplier;
    
    public FlowableError(final Supplier<? extends Throwable> errorSupplier) {
        this.errorSupplier = errorSupplier;
    }
    
    public void subscribeActual(final Subscriber<? super T> s) {
        Throwable error;
        try {
            error = ExceptionHelper.nullCheck((Throwable)this.errorSupplier.get(), "Callable returned a null Throwable.");
        }
        catch (final Throwable t) {
            Exceptions.throwIfFatal(t);
            error = t;
        }
        EmptySubscription.error(error, s);
    }
}
