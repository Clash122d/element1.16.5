// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;

public final class ListCompositeDisposable implements Disposable, DisposableContainer
{
    List<Disposable> resources;
    volatile boolean disposed;
    
    public ListCompositeDisposable() {
    }
    
    public ListCompositeDisposable(final Disposable... resources) {
        Objects.requireNonNull(resources, "resources is null");
        this.resources = new LinkedList<Disposable>();
        for (final Disposable d : resources) {
            Objects.requireNonNull(d, "Disposable item is null");
            this.resources.add(d);
        }
    }
    
    public ListCompositeDisposable(final Iterable<? extends Disposable> resources) {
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
    
    public boolean addAll(final Disposable... ds) {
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
        if (this.delete(d)) {
            d.dispose();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean delete(final Disposable d) {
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
    
    void dispose(final List<Disposable> set) {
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
            throw ExceptionHelper.wrapOrThrow(errors.get(0));
        }
        throw new CompositeException(errors);
    }
}
