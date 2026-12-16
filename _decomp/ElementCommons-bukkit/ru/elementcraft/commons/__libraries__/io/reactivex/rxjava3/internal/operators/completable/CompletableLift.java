// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableOperator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableLift extends Completable
{
    final CompletableSource source;
    final CompletableOperator onLift;
    
    public CompletableLift(final CompletableSource source, final CompletableOperator onLift) {
        this.source = source;
        this.onLift = onLift;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        try {
            final CompletableObserver sw = this.onLift.apply(observer);
            this.source.subscribe(sw);
        }
        catch (final NullPointerException ex) {
            throw ex;
        }
        catch (final Throwable ex2) {
            Exceptions.throwIfFatal(ex2);
            RxJavaPlugins.onError(ex2);
        }
    }
}
