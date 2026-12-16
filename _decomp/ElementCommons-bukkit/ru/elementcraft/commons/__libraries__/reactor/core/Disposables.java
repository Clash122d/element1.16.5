// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.ArrayList;
import java.util.stream.Stream;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class Disposables
{
    static final Disposable DISPOSED;
    
    private Disposables() {
    }
    
    public static Disposable.Composite composite() {
        return new ListCompositeDisposable();
    }
    
    public static Disposable.Composite composite(final Disposable... disposables) {
        return new ListCompositeDisposable(disposables);
    }
    
    public static Disposable.Composite composite(final Iterable<? extends Disposable> disposables) {
        return new ListCompositeDisposable(disposables);
    }
    
    public static Disposable disposed() {
        return new AlwaysDisposable();
    }
    
    public static Disposable never() {
        return new NeverDisposable();
    }
    
    public static Disposable single() {
        return new SimpleDisposable();
    }
    
    public static Disposable.Swap swap() {
        return new SwapDisposable();
    }
    
    static <T> boolean set(final AtomicReferenceFieldUpdater<T, Disposable> updater, final T holder, @Nullable final Disposable newValue) {
        while (true) {
            final Disposable current = updater.get(holder);
            if (current == Disposables.DISPOSED) {
                if (newValue != null) {
                    newValue.dispose();
                }
                return false;
            }
            if (updater.compareAndSet(holder, current, newValue)) {
                if (current != null) {
                    current.dispose();
                }
                return true;
            }
        }
    }
    
    static <T> boolean replace(final AtomicReferenceFieldUpdater<T, Disposable> updater, final T holder, @Nullable final Disposable newValue) {
        while (true) {
            final Disposable current = updater.get(holder);
            if (current == Disposables.DISPOSED) {
                if (newValue != null) {
                    newValue.dispose();
                }
                return false;
            }
            if (updater.compareAndSet(holder, current, newValue)) {
                return true;
            }
        }
    }
    
    static <T> boolean dispose(final AtomicReferenceFieldUpdater<T, Disposable> updater, final T holder) {
        Disposable current = updater.get(holder);
        final Disposable d = Disposables.DISPOSED;
        if (current != d) {
            current = updater.getAndSet(holder, d);
            if (current != d) {
                if (current != null) {
                    current.dispose();
                }
                return true;
            }
        }
        return false;
    }
    
    static boolean isDisposed(final Disposable d) {
        return d == Disposables.DISPOSED;
    }
    
    static {
        DISPOSED = disposed();
    }
    
    static final class ListCompositeDisposable implements Disposable.Composite, Scannable
    {
        @Nullable
        List<Disposable> resources;
        volatile boolean disposed;
        
        ListCompositeDisposable() {
        }
        
        ListCompositeDisposable(final Disposable... resources) {
            Objects.requireNonNull(resources, "resources is null");
            this.resources = new LinkedList<Disposable>();
            for (final Disposable d : resources) {
                Objects.requireNonNull(d, "Disposable item is null");
                this.resources.add(d);
            }
        }
        
        ListCompositeDisposable(final Iterable<? extends Disposable> resources) {
            Objects.requireNonNull(resources, "resources is null");
            this.resources = new LinkedList<Disposable>();
            for (final Disposable d : resources) {
                Objects.requireNonNull(d, "Disposable item is null");
                this.resources.add(d);
            }
        }
        
        @Override
        public void dispose() {
            if (this.disposed) {
                return;
            }
            final List<Disposable> set;
            synchronized (this) {
                if (this.disposed) {
                    return;
                }
                this.disposed = true;
                set = this.resources;
                this.resources = null;
            }
            this.dispose(set);
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        @Override
        public boolean add(final Disposable d) {
            Objects.requireNonNull(d, "d is null");
            if (!this.disposed) {
                synchronized (this) {
                    if (!this.disposed) {
                        List<Disposable> set = this.resources;
                        if (set == null) {
                            set = new LinkedList<Disposable>();
                            this.resources = set;
                        }
                        set.add(d);
                        return true;
                    }
                }
            }
            d.dispose();
            return false;
        }
        
        @Override
        public boolean addAll(final Collection<? extends Disposable> ds) {
            Objects.requireNonNull(ds, "ds is null");
            if (!this.disposed) {
                synchronized (this) {
                    if (!this.disposed) {
                        List<Disposable> set = this.resources;
                        if (set == null) {
                            set = new LinkedList<Disposable>();
                            this.resources = set;
                        }
                        for (final Disposable d : ds) {
                            Objects.requireNonNull(d, "d is null");
                            set.add(d);
                        }
                        return true;
                    }
                }
            }
            for (final Disposable d2 : ds) {
                d2.dispose();
            }
            return false;
        }
        
        @Override
        public boolean remove(final Disposable d) {
            Objects.requireNonNull(d, "Disposable item is null");
            if (this.disposed) {
                return false;
            }
            synchronized (this) {
                if (this.disposed) {
                    return false;
                }
                final List<Disposable> set = this.resources;
                if (set == null || !set.remove(d)) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public int size() {
            final List<Disposable> r = this.resources;
            return (r == null) ? 0 : r.size();
        }
        
        Stream<Disposable> asStream() {
            final List<Disposable> r = this.resources;
            return (r == null) ? Stream.empty() : r.stream();
        }
        
        public void clear() {
            if (this.disposed) {
                return;
            }
            final List<Disposable> set;
            synchronized (this) {
                if (this.disposed) {
                    return;
                }
                set = this.resources;
                this.resources = null;
            }
            this.dispose(set);
        }
        
        void dispose(@Nullable final List<Disposable> set) {
            if (set == null) {
                return;
            }
            List<Throwable> errors = null;
            for (final Disposable o : set) {
                try {
                    o.dispose();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    if (errors == null) {
                        errors = new ArrayList<Throwable>();
                    }
                    errors.add(ex);
                }
            }
            if (errors == null) {
                return;
            }
            if (errors.size() == 1) {
                throw Exceptions.propagate(errors.get(0));
            }
            throw Exceptions.multiple(errors);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return this.asStream().filter(Scannable.class::isInstance).map((Function<? super Disposable, ? extends Scannable>)Scannable::from);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.CANCELLED) {
                return this.isDisposed();
            }
            return null;
        }
    }
    
    static final class SwapDisposable implements Disposable.Swap
    {
        volatile Disposable inner;
        static final AtomicReferenceFieldUpdater<SwapDisposable, Disposable> INNER;
        
        @Override
        public boolean update(@Nullable final Disposable next) {
            return Disposables.set(SwapDisposable.INNER, this, next);
        }
        
        @Override
        public boolean replace(@Nullable final Disposable next) {
            return Disposables.replace(SwapDisposable.INNER, this, next);
        }
        
        @Nullable
        @Override
        public Disposable get() {
            return this.inner;
        }
        
        @Override
        public void dispose() {
            Disposables.dispose(SwapDisposable.INNER, this);
        }
        
        @Override
        public boolean isDisposed() {
            return Disposables.isDisposed(SwapDisposable.INNER.get(this));
        }
        
        static {
            INNER = AtomicReferenceFieldUpdater.newUpdater(SwapDisposable.class, Disposable.class, "inner");
        }
    }
    
    static final class SimpleDisposable extends AtomicBoolean implements Disposable
    {
        @Override
        public void dispose() {
            this.set(true);
        }
        
        @Override
        public boolean isDisposed() {
            return this.get();
        }
    }
    
    static final class AlwaysDisposable implements Disposable
    {
        @Override
        public void dispose() {
        }
        
        @Override
        public boolean isDisposed() {
            return true;
        }
    }
    
    static final class NeverDisposable implements Disposable
    {
        @Override
        public void dispose() {
        }
        
        @Override
        public boolean isDisposed() {
            return false;
        }
    }
}
