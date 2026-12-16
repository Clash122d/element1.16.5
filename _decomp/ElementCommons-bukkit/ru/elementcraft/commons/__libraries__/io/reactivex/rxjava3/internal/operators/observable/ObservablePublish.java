// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.HasUpstreamObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observables.ConnectableObservable;

public final class ObservablePublish<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T>
{
    final ObservableSource<T> source;
    final AtomicReference<PublishConnection<T>> current;
    
    public ObservablePublish(final ObservableSource<T> source) {
        this.source = source;
        this.current = new AtomicReference<PublishConnection<T>>();
    }
    
    @Override
    public void connect(final Consumer<? super Disposable> connection) {
        boolean doConnect = false;
        PublishConnection<T> conn;
        while (true) {
            conn = this.current.get();
            if (conn != null && !conn.isDisposed()) {
                break;
            }
            final PublishConnection<T> fresh = new PublishConnection<T>(this.current);
            if (!this.current.compareAndSet(conn, fresh)) {
                continue;
            }
            conn = fresh;
            break;
        }
        doConnect = (!conn.connect.get() && conn.connect.compareAndSet(false, true));
        try {
            connection.accept(conn);
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            throw ExceptionHelper.wrapOrThrow(ex);
        }
        if (doConnect) {
            this.source.subscribe(conn);
        }
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        PublishConnection<T> conn;
        while (true) {
            conn = this.current.get();
            if (conn != null) {
                break;
            }
            final PublishConnection<T> fresh = new PublishConnection<T>(this.current);
            if (!this.current.compareAndSet(conn, fresh)) {
                continue;
            }
            conn = fresh;
            break;
        }
        final InnerDisposable<T> inner = new InnerDisposable<T>(observer, conn);
        observer.onSubscribe(inner);
        if (conn.add(inner)) {
            if (inner.isDisposed()) {
                conn.remove(inner);
            }
            return;
        }
        final Throwable error = conn.error;
        if (error != null) {
            observer.onError(error);
        }
        else {
            observer.onComplete();
        }
    }
    
    @Override
    public void reset() {
        final PublishConnection<T> conn = this.current.get();
        if (conn != null && conn.isDisposed()) {
            this.current.compareAndSet(conn, null);
        }
    }
    
    @Override
    public ObservableSource<T> source() {
        return this.source;
    }
    
    static final class PublishConnection<T> extends AtomicReference<InnerDisposable<T>[]> implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -3251430252873581268L;
        final AtomicBoolean connect;
        final AtomicReference<PublishConnection<T>> current;
        final AtomicReference<Disposable> upstream;
        static final InnerDisposable[] EMPTY;
        static final InnerDisposable[] TERMINATED;
        Throwable error;
        
        PublishConnection(final AtomicReference<PublishConnection<T>> current) {
            this.connect = new AtomicBoolean();
            this.current = current;
            this.upstream = new AtomicReference<Disposable>();
            this.lazySet(PublishConnection.EMPTY);
        }
        
        @Override
        public void dispose() {
            this.getAndSet(PublishConnection.TERMINATED);
            this.current.compareAndSet(this, null);
            DisposableHelper.dispose(this.upstream);
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == PublishConnection.TERMINATED;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this.upstream, d);
        }
        
        @Override
        public void onNext(final T t) {
            for (final InnerDisposable<T> inner : this.get()) {
                inner.downstream.onNext(t);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.upstream.get() != DisposableHelper.DISPOSED) {
                this.error = e;
                this.upstream.lazySet(DisposableHelper.DISPOSED);
                for (final InnerDisposable<T> inner : this.getAndSet(PublishConnection.TERMINATED)) {
                    inner.downstream.onError(e);
                }
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            this.upstream.lazySet(DisposableHelper.DISPOSED);
            for (final InnerDisposable<T> inner : this.getAndSet(PublishConnection.TERMINATED)) {
                inner.downstream.onComplete();
            }
        }
        
        public boolean add(final InnerDisposable<T> inner) {
            while (true) {
                final InnerDisposable<T>[] a = this.get();
                if (a == PublishConnection.TERMINATED) {
                    return false;
                }
                final int n = a.length;
                final InnerDisposable<T>[] b = new InnerDisposable[n + 1];
                System.arraycopy(a, 0, b, 0, n);
                b[n] = inner;
                if (this.compareAndSet(a, b)) {
                    return true;
                }
            }
        }
        
        public void remove(final InnerDisposable<T> inner) {
            while (true) {
                final InnerDisposable<T>[] a = this.get();
                final int n = a.length;
                if (n == 0) {
                    return;
                }
                int j = -1;
                for (int i = 0; i < n; ++i) {
                    if (a[i] == inner) {
                        j = i;
                        break;
                    }
                }
                if (j < 0) {
                    return;
                }
                InnerDisposable<T>[] b = PublishConnection.EMPTY;
                if (n != 1) {
                    b = new InnerDisposable[n - 1];
                    System.arraycopy(a, 0, b, 0, j);
                    System.arraycopy(a, j + 1, b, j, n - j - 1);
                }
                if (this.compareAndSet(a, b)) {
                    return;
                }
            }
        }
        
        static {
            EMPTY = new InnerDisposable[0];
            TERMINATED = new InnerDisposable[0];
        }
    }
    
    static final class InnerDisposable<T> extends AtomicReference<PublishConnection<T>> implements Disposable
    {
        private static final long serialVersionUID = 7463222674719692880L;
        final Observer<? super T> downstream;
        
        InnerDisposable(final Observer<? super T> downstream, final PublishConnection<T> parent) {
            this.downstream = downstream;
            this.lazySet(parent);
        }
        
        @Override
        public void dispose() {
            final PublishConnection<T> p = this.getAndSet(null);
            if (p != null) {
                p.remove(this);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == null;
        }
    }
}
