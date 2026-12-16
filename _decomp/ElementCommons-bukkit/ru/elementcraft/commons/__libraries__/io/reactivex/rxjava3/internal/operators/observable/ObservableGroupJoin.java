// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects.UnicastSubject;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractObservableWithUpstream<TLeft, R>
{
    final ObservableSource<? extends TRight> other;
    final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> leftEnd;
    final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd;
    final BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> resultSelector;
    
    public ObservableGroupJoin(final ObservableSource<TLeft> source, final ObservableSource<? extends TRight> other, final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd, final BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> resultSelector) {
        super(source);
        this.other = other;
        this.leftEnd = leftEnd;
        this.rightEnd = rightEnd;
        this.resultSelector = resultSelector;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super R> observer) {
        final GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> parent = new GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R>(observer, this.leftEnd, this.rightEnd, this.resultSelector);
        observer.onSubscribe(parent);
        final LeftRightObserver left = new LeftRightObserver(parent, true);
        parent.disposables.add(left);
        final LeftRightObserver right = new LeftRightObserver(parent, false);
        parent.disposables.add(right);
        this.source.subscribe(left);
        this.other.subscribe(right);
    }
    
    static final class GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Disposable, JoinSupport
    {
        private static final long serialVersionUID = -6071216598687999801L;
        final Observer<? super R> downstream;
        final SpscLinkedArrayQueue<Object> queue;
        final CompositeDisposable disposables;
        final Map<Integer, UnicastSubject<TRight>> lefts;
        final Map<Integer, TRight> rights;
        final AtomicReference<Throwable> error;
        final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> leftEnd;
        final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd;
        final BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> resultSelector;
        final AtomicInteger active;
        int leftIndex;
        int rightIndex;
        volatile boolean cancelled;
        static final Integer LEFT_VALUE;
        static final Integer RIGHT_VALUE;
        static final Integer LEFT_CLOSE;
        static final Integer RIGHT_CLOSE;
        
        GroupJoinDisposable(final Observer<? super R> actual, final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd, final BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> resultSelector) {
            this.downstream = actual;
            this.disposables = new CompositeDisposable();
            this.queue = new SpscLinkedArrayQueue<Object>(Observable.bufferSize());
            this.lefts = new LinkedHashMap<Integer, UnicastSubject<TRight>>();
            this.rights = new LinkedHashMap<Integer, TRight>();
            this.error = new AtomicReference<Throwable>();
            this.leftEnd = leftEnd;
            this.rightEnd = rightEnd;
            this.resultSelector = resultSelector;
            this.active = new AtomicInteger(2);
        }
        
        @Override
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.cancelAll();
            if (this.getAndIncrement() == 0) {
                this.queue.clear();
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
            for (final UnicastSubject<TRight> up : this.lefts.values()) {
                up.onError(ex);
            }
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
                    for (final UnicastSubject<?> up : this.lefts.values()) {
                        up.onComplete();
                    }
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
                    if (mode == GroupJoinDisposable.LEFT_VALUE) {
                        final TLeft left = (TLeft)val;
                        final UnicastSubject<TRight> up2 = UnicastSubject.create();
                        final int idx = this.leftIndex++;
                        this.lefts.put(idx, up2);
                        ObservableSource<TLeftEnd> p;
                        try {
                            p = Objects.requireNonNull((ObservableSource<TLeftEnd>)this.leftEnd.apply(left), "The leftEnd returned a null ObservableSource");
                        }
                        catch (final Throwable exc) {
                            this.fail(exc, a, q);
                            return;
                        }
                        final LeftRightEndObserver end = new LeftRightEndObserver(this, true, idx);
                        this.disposables.add(end);
                        p.subscribe(end);
                        ex = this.error.get();
                        if (ex != null) {
                            q.clear();
                            this.cancelAll();
                            this.errorAll(a);
                            return;
                        }
                        R w;
                        try {
                            w = Objects.requireNonNull((R)this.resultSelector.apply(left, up2), "The resultSelector returned a null value");
                        }
                        catch (final Throwable exc2) {
                            this.fail(exc2, a, q);
                            return;
                        }
                        a.onNext(w);
                        for (final TRight right : this.rights.values()) {
                            up2.onNext(right);
                        }
                    }
                    else if (mode == GroupJoinDisposable.RIGHT_VALUE) {
                        final TRight right2 = (TRight)val;
                        final int idx2 = this.rightIndex++;
                        this.rights.put(idx2, right2);
                        ObservableSource<TRightEnd> p2;
                        try {
                            p2 = Objects.requireNonNull((ObservableSource<TRightEnd>)this.rightEnd.apply(right2), "The rightEnd returned a null ObservableSource");
                        }
                        catch (final Throwable exc3) {
                            this.fail(exc3, a, q);
                            return;
                        }
                        final LeftRightEndObserver end2 = new LeftRightEndObserver(this, false, idx2);
                        this.disposables.add(end2);
                        p2.subscribe(end2);
                        ex = this.error.get();
                        if (ex != null) {
                            q.clear();
                            this.cancelAll();
                            this.errorAll(a);
                            return;
                        }
                        for (final UnicastSubject<TRight> up3 : this.lefts.values()) {
                            up3.onNext(right2);
                        }
                    }
                    else if (mode == GroupJoinDisposable.LEFT_CLOSE) {
                        final LeftRightEndObserver end3 = (LeftRightEndObserver)val;
                        final UnicastSubject<TRight> up2 = this.lefts.remove(end3.index);
                        this.disposables.remove(end3);
                        if (up2 == null) {
                            continue;
                        }
                        up2.onComplete();
                    }
                    else {
                        final LeftRightEndObserver end3 = (LeftRightEndObserver)val;
                        this.rights.remove(end3.index);
                        this.disposables.remove(end3);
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
        public void innerComplete(final LeftRightObserver sender) {
            this.disposables.delete(sender);
            this.active.decrementAndGet();
            this.drain();
        }
        
        @Override
        public void innerValue(final boolean isLeft, final Object o) {
            synchronized (this) {
                this.queue.offer(isLeft ? GroupJoinDisposable.LEFT_VALUE : GroupJoinDisposable.RIGHT_VALUE, o);
            }
            this.drain();
        }
        
        @Override
        public void innerClose(final boolean isLeft, final LeftRightEndObserver index) {
            synchronized (this) {
                this.queue.offer(isLeft ? GroupJoinDisposable.LEFT_CLOSE : GroupJoinDisposable.RIGHT_CLOSE, index);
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
    
    static final class LeftRightObserver extends AtomicReference<Disposable> implements Observer<Object>, Disposable
    {
        private static final long serialVersionUID = 1883890389173668373L;
        final JoinSupport parent;
        final boolean isLeft;
        
        LeftRightObserver(final JoinSupport parent, final boolean isLeft) {
            this.parent = parent;
            this.isLeft = isLeft;
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onNext(final Object t) {
            this.parent.innerValue(this.isLeft, t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(t);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerComplete(this);
        }
    }
    
    static final class LeftRightEndObserver extends AtomicReference<Disposable> implements Observer<Object>, Disposable
    {
        private static final long serialVersionUID = 1883890389173668373L;
        final JoinSupport parent;
        final boolean isLeft;
        final int index;
        
        LeftRightEndObserver(final JoinSupport parent, final boolean isLeft, final int index) {
            this.parent = parent;
            this.isLeft = isLeft;
            this.index = index;
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onNext(final Object t) {
            if (DisposableHelper.dispose(this)) {
                this.parent.innerClose(this.isLeft, this);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerCloseError(t);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerClose(this.isLeft, this);
        }
    }
    
    interface JoinSupport
    {
        void innerError(final Throwable ex);
        
        void innerComplete(final LeftRightObserver sender);
        
        void innerValue(final boolean isLeft, final Object o);
        
        void innerClose(final boolean isLeft, final LeftRightEndObserver index);
        
        void innerCloseError(final Throwable ex);
    }
}
