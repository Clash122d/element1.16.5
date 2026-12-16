// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables;

import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.Iterator;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.OpenHashSet;

public final class CompositeDisposable implements Disposable, DisposableContainer
{
    OpenHashSet<Disposable> resources;
    volatile boolean disposed;
    
    public CompositeDisposable() {
    }
    
    public CompositeDisposable(@NonNull final Disposable... disposables) {
        Objects.requireNonNull(disposables, "disposables is null");
        this.resources = new OpenHashSet<Disposable>(disposables.length + 1);
        for (final Disposable d : disposables) {
            Objects.requireNonNull(d, "A Disposable in the disposables array is null");
            this.resources.add(d);
        }
    }
    
    public CompositeDisposable(@NonNull final Iterable<? extends Disposable> disposables) {
        Objects.requireNonNull(disposables, "disposables is null");
        this.resources = new OpenHashSet<Disposable>();
        for (final Disposable d : disposables) {
            Objects.requireNonNull(d, "A Disposable item in the disposables sequence is null");
            this.resources.add(d);
        }
    }
    
    @Override
    public void dispose() {
        if (this.disposed) {
            return;
        }
        final OpenHashSet<Disposable> set;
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
    public boolean add(@NonNull final Disposable disposable) {
        Objects.requireNonNull(disposable, "disposable is null");
        if (!this.disposed) {
            synchronized (this) {
                if (!this.disposed) {
                    OpenHashSet<Disposable> set = this.resources;
                    if (set == null) {
                        set = new OpenHashSet<Disposable>();
                        this.resources = set;
                    }
                    set.add(disposable);
                    return true;
                }
            }
        }
        disposable.dispose();
        return false;
    }
    
    public boolean addAll(@NonNull final Disposable... disposables) {
        Objects.requireNonNull(disposables, "disposables is null");
        if (!this.disposed) {
            synchronized (this) {
                if (!this.disposed) {
                    OpenHashSet<Disposable> set = this.resources;
                    if (set == null) {
                        set = new OpenHashSet<Disposable>(disposables.length + 1);
                        this.resources = set;
                    }
                    for (final Disposable d : disposables) {
                        Objects.requireNonNull(d, "A Disposable in the disposables array is null");
                        set.add(d);
                    }
                    return true;
                }
            }
        }
        for (final Disposable d2 : disposables) {
            d2.dispose();
        }
        return false;
    }
    
    @Override
    public boolean remove(@NonNull final Disposable disposable) {
        if (this.delete(disposable)) {
            disposable.dispose();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean delete(@NonNull final Disposable disposable) {
        Objects.requireNonNull(disposable, "disposable is null");
        if (this.disposed) {
            return false;
        }
        synchronized (this) {
            if (this.disposed) {
                return false;
            }
            final OpenHashSet<Disposable> set = this.resources;
            if (set == null || !set.remove(disposable)) {
                return false;
            }
        }
        return true;
    }
    
    public void clear() {
        if (this.disposed) {
            return;
        }
        final OpenHashSet<Disposable> set;
        synchronized (this) {
            if (this.disposed) {
                return;
            }
            set = this.resources;
            this.resources = null;
        }
        this.dispose(set);
    }
    
    public int size() {
        if (this.disposed) {
            return 0;
        }
        synchronized (this) {
            if (this.disposed) {
                return 0;
            }
            final OpenHashSet<Disposable> set = this.resources;
            return (set != null) ? set.size() : 0;
        }
    }
    
    void dispose(@Nullable final OpenHashSet<Disposable> set) {
        if (set == null) {
            return;
        }
        List<Throwable> errors = null;
        final Object[] keys;
        final Object[] array = keys = set.keys();
        for (final Object o : keys) {
            if (o instanceof Disposable) {
                try {
                    ((Disposable)o).dispose();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    if (errors == null) {
                        errors = new ArrayList<Throwable>();
                    }
                    errors.add(ex);
                }
            }
        }
        if (errors == null) {
            return;
        }
        if (errors.size() == 1) {
            throw ExceptionHelper.wrapOrThrow(errors.get(0));
        }
        throw new CompositeException(errors);
    }
}
