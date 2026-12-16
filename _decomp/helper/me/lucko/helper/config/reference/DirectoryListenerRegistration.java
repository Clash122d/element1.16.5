// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.reference;

import me.lucko.helper.config.reactive.Disposable;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.Executor;
import me.lucko.helper.config.reactive.Processor;
import java.nio.file.Path;
import java.util.concurrent.ConcurrentHashMap;
import java.nio.file.WatchKey;
import java.util.concurrent.locks.Lock;
import java.nio.file.WatchEvent;
import me.lucko.helper.config.reactive.Subscriber;

class DirectoryListenerRegistration implements Subscriber<WatchEvent<?>>
{
    private final Lock lock;
    private final WatchKey key;
    private final ConcurrentHashMap<Path, Processor<WatchEvent<?>, WatchEvent<?>>> fileListeners;
    private final Executor executor;
    private final Processor<WatchEvent<?>, WatchEvent<?>> dirListeners;
    
    DirectoryListenerRegistration(final WatchKey key, final Executor executor) {
        this.lock = new ReentrantLock();
        this.fileListeners = new ConcurrentHashMap<Path, Processor<WatchEvent<?>, WatchEvent<?>>>();
        this.key = Objects.requireNonNull(key, "key");
        this.executor = Objects.requireNonNull(executor, "executor");
        this.dirListeners = (Processor<WatchEvent<?>, WatchEvent<?>>)Processor.create(executor);
    }
    
    public WatchKey getKey() {
        return this.key;
    }
    
    @Override
    public void submit(final WatchEvent<?> item) {
        final Path file = (Path)item.context();
        this.lock.lock();
        try {
            final Processor<WatchEvent<?>, WatchEvent<?>> fileListeners = this.fileListeners.computeIfPresent(file, (key, old) -> old.closeIfUnsubscribed() ? null : old);
            this.dirListeners.submit(item);
            if (fileListeners != null) {
                fileListeners.submit(item);
            }
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public void onClose() {
        this.lock.lock();
        try {
            try {
                this.dirListeners.onClose();
            }
            catch (final Throwable t) {
                this.dirListeners.onError(t);
            }
            this.fileListeners.forEach((k, v) -> {
                try {
                    v.onClose();
                }
                catch (final Throwable t2) {
                    v.onError(t2);
                }
                return;
            });
            this.fileListeners.clear();
            this.key.cancel();
        }
        finally {
            this.lock.unlock();
        }
    }
    
    public Disposable subscribe(final Subscriber<WatchEvent<?>> subscriber) {
        this.lock.lock();
        try {
            return this.dirListeners.subscribe(subscriber);
        }
        finally {
            this.lock.unlock();
        }
    }
    
    public Disposable subscribe(final Path file, final Subscriber<WatchEvent<?>> subscriber) {
        this.lock.lock();
        try {
            return this.fileListeners.computeIfAbsent(file, f -> Processor.create(this.executor)).subscribe(subscriber);
        }
        finally {
            this.lock.unlock();
        }
    }
    
    public boolean hasSubscribers() {
        this.lock.lock();
        try {
            return this.dirListeners.hasSubscribers() || !this.fileListeners.isEmpty();
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DirectoryListenerRegistration)) {
            return false;
        }
        final DirectoryListenerRegistration that = (DirectoryListenerRegistration)o;
        return this.getKey().equals(that.getKey()) && this.fileListeners.equals(that.fileListeners) && this.dirListeners.equals(that.dirListeners);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getKey(), this.fileListeners, this.dirListeners);
    }
    
    public boolean closeIfEmpty() {
        this.lock.lock();
        try {
            if (!this.hasSubscribers()) {
                this.onClose();
                return true;
            }
        }
        finally {
            this.lock.unlock();
        }
        return false;
    }
}
