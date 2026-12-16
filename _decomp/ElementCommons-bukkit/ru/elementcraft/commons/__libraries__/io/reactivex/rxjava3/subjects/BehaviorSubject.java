// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AppendOnlyLinkedArrayList;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.atomic.AtomicReference;

public final class BehaviorSubject<T> extends Subject<T>
{
    final AtomicReference<Object> value;
    final AtomicReference<BehaviorDisposable<T>[]> observers;
    static final BehaviorDisposable[] EMPTY;
    static final BehaviorDisposable[] TERMINATED;
    final ReadWriteLock lock;
    final Lock readLock;
    final Lock writeLock;
    final AtomicReference<Throwable> terminalEvent;
    long index;
    
    @CheckReturnValue
    @NonNull
    public static <T> BehaviorSubject<T> create() {
        return new BehaviorSubject<T>(null);
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> BehaviorSubject<T> createDefault(final T defaultValue) {
        Objects.requireNonNull(defaultValue, "defaultValue is null");
        return new BehaviorSubject<T>(defaultValue);
    }
    
    BehaviorSubject(final T defaultValue) {
        this.lock = new ReentrantReadWriteLock();
        this.readLock = this.lock.readLock();
        this.writeLock = this.lock.writeLock();
        this.observers = new AtomicReference<BehaviorDisposable<T>[]>(BehaviorSubject.EMPTY);
        this.value = new AtomicReference<Object>(defaultValue);
        this.terminalEvent = new AtomicReference<Throwable>();
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        final BehaviorDisposable<T> bs = new BehaviorDisposable<T>(observer, this);
        observer.onSubscribe(bs);
        if (this.add(bs)) {
            if (bs.cancelled) {
                this.remove(bs);
            }
            else {
                bs.emitFirst();
            }
        }
        else {
            final Throwable ex = this.terminalEvent.get();
            if (ex == ExceptionHelper.TERMINATED) {
                observer.onComplete();
            }
            else {
                observer.onError(ex);
            }
        }
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        if (this.terminalEvent.get() != null) {
            d.dispose();
        }
    }
    
    @Override
    public void onNext(final T t) {
        ExceptionHelper.nullCheck(t, "onNext called with a null value.");
        if (this.terminalEvent.get() != null) {
            return;
        }
        final Object o = NotificationLite.next(t);
        this.setCurrent(o);
        for (final BehaviorDisposable<T> bs : this.observers.get()) {
            bs.emitNext(o, this.index);
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        ExceptionHelper.nullCheck(t, "onError called with a null Throwable.");
        if (!this.terminalEvent.compareAndSet(null, t)) {
            RxJavaPlugins.onError(t);
            return;
        }
        final Object o = NotificationLite.error(t);
        for (final BehaviorDisposable<T> bs : this.terminate(o)) {
            bs.emitNext(o, this.index);
        }
    }
    
    @Override
    public void onComplete() {
        if (!this.terminalEvent.compareAndSet(null, ExceptionHelper.TERMINATED)) {
            return;
        }
        final Object o = NotificationLite.complete();
        for (final BehaviorDisposable<T> bs : this.terminate(o)) {
            bs.emitNext(o, this.index);
        }
    }
    
    @CheckReturnValue
    @Override
    public boolean hasObservers() {
        return this.observers.get().length != 0;
    }
    
    @CheckReturnValue
    int subscriberCount() {
        return this.observers.get().length;
    }
    
    @CheckReturnValue
    @Nullable
    @Override
    public Throwable getThrowable() {
        final Object o = this.value.get();
        if (NotificationLite.isError(o)) {
            return NotificationLite.getError(o);
        }
        return null;
    }
    
    @CheckReturnValue
    @Nullable
    public T getValue() {
        final Object o = this.value.get();
        if (NotificationLite.isComplete(o) || NotificationLite.isError(o)) {
            return null;
        }
        return NotificationLite.getValue(o);
    }
    
    @CheckReturnValue
    @Override
    public boolean hasComplete() {
        final Object o = this.value.get();
        return NotificationLite.isComplete(o);
    }
    
    @CheckReturnValue
    @Override
    public boolean hasThrowable() {
        final Object o = this.value.get();
        return NotificationLite.isError(o);
    }
    
    @CheckReturnValue
    public boolean hasValue() {
        final Object o = this.value.get();
        return o != null && !NotificationLite.isComplete(o) && !NotificationLite.isError(o);
    }
    
    boolean add(final BehaviorDisposable<T> rs) {
        while (true) {
            final BehaviorDisposable<T>[] a = this.observers.get();
            if (a == BehaviorSubject.TERMINATED) {
                return false;
            }
            final int len = a.length;
            final BehaviorDisposable<T>[] b = new BehaviorDisposable[len + 1];
            System.arraycopy(a, 0, b, 0, len);
            b[len] = rs;
            if (this.observers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final BehaviorDisposable<T> rs) {
        while (true) {
            final BehaviorDisposable<T>[] a = this.observers.get();
            final int len = a.length;
            if (len == 0) {
                return;
            }
            int j = -1;
            for (int i = 0; i < len; ++i) {
                if (a[i] == rs) {
                    j = i;
                    break;
                }
            }
            if (j < 0) {
                return;
            }
            BehaviorDisposable<T>[] b;
            if (len == 1) {
                b = BehaviorSubject.EMPTY;
            }
            else {
                b = new BehaviorDisposable[len - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, len - j - 1);
            }
            if (this.observers.compareAndSet(a, b)) {
                return;
            }
        }
    }
    
    BehaviorDisposable<T>[] terminate(final Object terminalValue) {
        this.setCurrent(terminalValue);
        return this.observers.getAndSet(BehaviorSubject.TERMINATED);
    }
    
    void setCurrent(final Object o) {
        this.writeLock.lock();
        ++this.index;
        this.value.lazySet(o);
        this.writeLock.unlock();
    }
    
    static {
        EMPTY = new BehaviorDisposable[0];
        TERMINATED = new BehaviorDisposable[0];
    }
    
    static final class BehaviorDisposable<T> implements Disposable, AppendOnlyLinkedArrayList.NonThrowingPredicate<Object>
    {
        final Observer<? super T> downstream;
        final BehaviorSubject<T> state;
        boolean next;
        boolean emitting;
        AppendOnlyLinkedArrayList<Object> queue;
        boolean fastPath;
        volatile boolean cancelled;
        long index;
        
        BehaviorDisposable(final Observer<? super T> actual, final BehaviorSubject<T> state) {
            this.downstream = actual;
            this.state = state;
        }
        
        @Override
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.remove(this);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        void emitFirst() {
            if (this.cancelled) {
                return;
            }
            final Object o;
            synchronized (this) {
                if (this.cancelled) {
                    return;
                }
                if (this.next) {
                    return;
                }
                final BehaviorSubject<T> s = this.state;
                final Lock lock = s.readLock;
                lock.lock();
                this.index = s.index;
                o = s.value.get();
                lock.unlock();
                this.emitting = (o != null);
                this.next = true;
            }
            if (o != null) {
                if (this.test(o)) {
                    return;
                }
                this.emitLoop();
            }
        }
        
        void emitNext(final Object value, final long stateIndex) {
            if (this.cancelled) {
                return;
            }
            if (!this.fastPath) {
                synchronized (this) {
                    if (this.cancelled) {
                        return;
                    }
                    if (this.index == stateIndex) {
                        return;
                    }
                    if (this.emitting) {
                        AppendOnlyLinkedArrayList<Object> q = this.queue;
                        if (q == null) {
                            q = new AppendOnlyLinkedArrayList<Object>(4);
                            this.queue = q;
                        }
                        q.add(value);
                        return;
                    }
                    this.next = true;
                }
                this.fastPath = true;
            }
            this.test(value);
        }
        
        @Override
        public boolean test(final Object o) {
            return this.cancelled || NotificationLite.accept(o, (Observer<? super Object>)this.downstream);
        }
        
        void emitLoop() {
            while (!this.cancelled) {
                final AppendOnlyLinkedArrayList<Object> q;
                synchronized (this) {
                    q = this.queue;
                    if (q == null) {
                        this.emitting = false;
                        return;
                    }
                    this.queue = null;
                }
                q.forEachWhile(this);
            }
        }
    }
}
