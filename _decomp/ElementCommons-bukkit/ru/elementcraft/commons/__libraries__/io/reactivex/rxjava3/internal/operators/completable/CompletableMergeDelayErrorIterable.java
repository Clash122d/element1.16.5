// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableMergeDelayErrorIterable extends Completable
{
    final Iterable<? extends CompletableSource> sources;
    
    public CompletableMergeDelayErrorIterable(final Iterable<? extends CompletableSource> sources) {
        this.sources = sources;
    }
    
    public void subscribeActual(final CompletableObserver observer) {
        final CompositeDisposable set = new CompositeDisposable();
        observer.onSubscribe(set);
        Iterator<? extends CompletableSource> iterator;
        try {
            iterator = Objects.requireNonNull(this.sources.iterator(), "The source iterator returned is null");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            observer.onError(e);
            return;
        }
        final AtomicInteger wip = new AtomicInteger(1);
        final AtomicThrowable errors = new AtomicThrowable();
        set.add(new CompletableMergeArrayDelayError.TryTerminateAndReportDisposable(errors));
        while (!set.isDisposed()) {
            Label_0212: {
                boolean b;
                try {
                    b = iterator.hasNext();
                }
                catch (final Throwable e2) {
                    Exceptions.throwIfFatal(e2);
                    errors.tryAddThrowableOrReport(e2);
                    break Label_0212;
                }
                if (b) {
                    if (set.isDisposed()) {
                        return;
                    }
                    CompletableSource c;
                    try {
                        c = Objects.requireNonNull((CompletableSource)iterator.next(), "The iterator returned a null CompletableSource");
                    }
                    catch (final Throwable e3) {
                        Exceptions.throwIfFatal(e3);
                        errors.tryAddThrowableOrReport(e3);
                        break Label_0212;
                    }
                    if (set.isDisposed()) {
                        return;
                    }
                    wip.getAndIncrement();
                    c.subscribe(new CompletableMergeArrayDelayError.MergeInnerCompletableObserver(observer, set, errors, wip));
                    continue;
                }
            }
            if (wip.decrementAndGet() == 0) {
                errors.tryTerminateConsumer(observer);
            }
        }
    }
}
