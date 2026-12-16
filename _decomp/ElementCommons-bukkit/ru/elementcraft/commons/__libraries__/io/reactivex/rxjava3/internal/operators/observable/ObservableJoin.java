// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractObservableWithUpstream<TLeft, R>
{
    final ObservableSource<? extends TRight> other;
    final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> leftEnd;
    final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd;
    final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector;
    
    public ObservableJoin(final ObservableSource<TLeft> source, final ObservableSource<? extends TRight> other, final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd, final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector) {
        super(source);
        this.other = other;
        this.leftEnd = leftEnd;
        this.rightEnd = rightEnd;
        this.resultSelector = resultSelector;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super R> observer) {
        final JoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> parent = new JoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R>(observer, this.leftEnd, this.rightEnd, this.resultSelector);
        observer.onSubscribe(parent);
        final ObservableGroupJoin.LeftRightObserver left = new ObservableGroupJoin.LeftRightObserver(parent, true);
        parent.disposables.add(left);
        final ObservableGroupJoin.LeftRightObserver right = new ObservableGroupJoin.LeftRightObserver(parent, false);
        parent.disposables.add(right);
        this.source.subscribe(left);
        this.other.subscribe(right);
    }
    
    static final class JoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Disposable, ObservableGroupJoin.JoinSupport
    {
        private static final long serialVersionUID = -6071216598687999801L;
        final Observer<? super R> downstream;
        final SpscLinkedArrayQueue<Object> queue;
        final CompositeDisposable disposables;
        final Map<Integer, TLeft> lefts;
        final Map<Integer, TRight> rights;
        final AtomicReference<Throwable> error;
        final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> leftEnd;
        final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd;
        final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector;
        final AtomicInteger active;
        int leftIndex;
        int rightIndex;
        volatile boolean cancelled;
        static final Integer LEFT_VALUE;
        static final Integer RIGHT_VALUE;
        static final Integer LEFT_CLOSE;
        static final Integer RIGHT_CLOSE;
        
        JoinDisposable(final Observer<? super R> actual, final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd, final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector) {
            this.downstream = actual;
            this.disposables = new CompositeDisposable();
            this.queue = new SpscLinkedArrayQueue<Object>(Observable.bufferSize());
            this.lefts = new LinkedHashMap<Integer, TLeft>();
            this.rights = new LinkedHashMap<Integer, TRight>();
            this.error = new AtomicReference<Throwable>();
            this.leftEnd = leftEnd;
            this.rightEnd = rightEnd;
            this.resultSelector = resultSelector;
            this.active = new AtomicInteger(2);
        }
        
        @Override
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.cancelAll();
                if (this.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        void cancelAll() {
            this.disposables.dispose();
        }
        
        void errorAll(final Observer<?> a) {
            final Throwable ex = ExceptionHelper.terminate(this.error);
            this.lefts.clear();
            this.rights.clear();
            a.onError(ex);
        }
        
        void fail(final Throwable exc, final Observer<?> a, final SpscLinkedArrayQueue<?> q) {
            Exceptions.throwIfFatal(exc);
            ExceptionHelper.addThrowable(this.error, exc);
            q.clear();
            this.cancelAll();
            this.errorAll(a);
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final SpscLinkedArrayQueue<Object> q = this.queue;
            final Observer<? super R> a = this.downstream;
            while (!this.cancelled) {
                Throwable ex = this.error.get();
                if (ex != null) {
                    q.clear();
                    this.cancelAll();
                    this.errorAll(a);
                    return;
                }
                final boolean d = this.active.get() == 0;
                final Integer mode = q.poll();
                final boolean empty = mode == null;
                if (d && empty) {
                    this.lefts.clear();
                    this.rights.clear();
                    this.disposables.dispose();
                    a.onComplete();
                    return;
                }
                if (empty) {
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    final Object val = q.poll();
                    if (mode == JoinDisposable.LEFT_VALUE) {
                        final TLeft left = (TLeft)val;
                        final int idx = this.leftIndex++;
                        this.lefts.put(idx, left);
                        ObservableSource<TLeftEnd> p;
                        try {
                            p = Objects.requireNonNull((ObservableSource<TLeftEnd>)this.leftEnd.apply(left), "The leftEnd returned a null ObservableSource");
                        }
                        catch (final Throwable exc) {
                            this.fail(exc, a, q);
                            return;
                        }
                        final ObservableGroupJoin.LeftRightEndObserver end = new ObservableGroupJoin.LeftRightEndObserver(this, true, idx);
                        this.disposables.add(end);
                        p.subscribe(end);
                        ex = this.error.get();
                        if (ex != null) {
                            q.clear();
                            this.cancelAll();
                            this.errorAll(a);
                            return;
                        }
                        for (final TRight right : this.rights.values()) {
                            R w;
                            try {
                                w = Objects.requireNonNull((R)this.resultSelector.apply((Object)left, (Object)right), "The resultSelector returned a null value");
                            }
                            catch (final Throwable exc2) {
                                this.fail(exc2, a, q);
                                return;
                            }
                            a.onNext(w);
                        }
                    }
                    else if (mode == JoinDisposable.RIGHT_VALUE) {
                        final TRight right2 = (TRight)val;
                        final int idx = this.rightIndex++;
                        this.rights.put(idx, right2);
                        ObservableSource<TRightEnd> p2;
                        try {
                            p2 = Objects.requireNonNull((ObservableSource<TRightEnd>)this.rightEnd.apply(right2), "The rightEnd returned a null ObservableSource");
                        }
                        catch (final Throwable exc) {
                            this.fail(exc, a, q);
                            return;
                        }
                        final ObservableGroupJoin.LeftRightEndObserver end = new ObservableGroupJoin.LeftRightEndObserver(this, false, idx);
                        this.disposables.add(end);
                        p2.subscribe(end);
                        ex = this.error.get();
                        if (ex != null) {
                            q.clear();
                            this.cancelAll();
                            this.errorAll(a);
                            return;
                        }
                        for (final TLeft left2 : this.lefts.values()) {
                            R w;
                            try {
                                w = Objects.requireNonNull((R)this.resultSelector.apply((Object)left2, (Object)right2), "The resultSelector returned a null value");
                            }
                            catch (final Throwable exc2) {
                                this.fail(exc2, a, q);
                                return;
                            }
                            a.onNext(w);
                        }
                    }
                    else if (mode == JoinDisposable.LEFT_CLOSE) {
                        final ObservableGroupJoin.LeftRightEndObserver end2 = (ObservableGroupJoin.LeftRightEndObserver)val;
                        this.lefts.remove(end2.index);
                        this.disposables.remove(end2);
                    }
                    else {
                        final ObservableGroupJoin.LeftRightEndObserver end2 = (ObservableGroupJoin.LeftRightEndObserver)val;
                        this.rights.remove(end2.index);
                        this.disposables.remove(end2);
                    }
                }
            }
            q.clear();
        }
        
        @Override
        public void innerError(final Throwable ex) {
            if (ExceptionHelper.addThrowable(this.error, ex)) {
                this.active.decrementAndGet();
                this.drain();
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
        
        @Override
        public void innerComplete(final ObservableGroupJoin.LeftRightObserver sender) {
            this.disposables.delete(sender);
            this.active.decrementAndGet();
            this.drain();
        }
        
        @Override
        public void innerValue(final boolean isLeft, final Object o) {
            synchronized (this) {
                this.queue.offer(isLeft ? JoinDisposable.LEFT_VALUE : JoinDisposable.RIGHT_VALUE, o);
            }
            this.drain();
        }
        
        @Override
        public void innerClose(final boolean isLeft, final ObservableGroupJoin.LeftRightEndObserver index) {
            synchronized (this) {
                this.queue.offer(isLeft ? JoinDisposable.LEFT_CLOSE : JoinDisposable.RIGHT_CLOSE, index);
            }
            this.drain();
        }
        
        @Override
        public void innerCloseError(final Throwable ex) {
            if (ExceptionHelper.addThrowable(this.error, ex)) {
                this.drain();
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
        
        static {
            LEFT_VALUE = 1;
            RIGHT_VALUE = 2;
            LEFT_CLOSE = 3;
            RIGHT_CLOSE = 4;
        }
    }
}
