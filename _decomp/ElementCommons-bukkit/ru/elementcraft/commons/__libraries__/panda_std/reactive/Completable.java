// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.reactive;

import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.ArrayList;
import java.util.List;

public class Completable<VALUE> implements Publisher<Completable<VALUE>, VALUE>
{
    private VALUE value;
    private boolean ready;
    private List<Subscriber<? super VALUE>> subscribers;
    
    public Completable() {
        this.subscribers = new ArrayList<Subscriber<? super VALUE>>(3);
        this.value = null;
    }
    
    public static <VALUE> Completable<VALUE> completed(final VALUE value) {
        return new Completable<VALUE>().complete(value);
    }
    
    public static <VALUE> Completable<VALUE> create() {
        return new Completable<VALUE>();
    }
    
    public boolean isReady() {
        return this.ready;
    }
    
    public boolean isUnprepared() {
        return !this.isReady();
    }
    
    public VALUE get() {
        if (this.isReady()) {
            return this.value;
        }
        throw new IllegalStateException("Option has not been completed");
    }
    
    public <ERROR extends Exception> VALUE orThrow(final Supplier<ERROR> exception) throws ERROR, Exception {
        if (this.isReady()) {
            return this.value;
        }
        throw exception.get();
    }
    
    @Override
    public Completable<VALUE> subscribe(final Subscriber<? super VALUE> subscriber) {
        if (this.isReady()) {
            subscriber.onComplete(this.get());
        }
        else {
            this.subscribers.add(subscriber);
        }
        return this;
    }
    
    public Completable<VALUE> complete(final VALUE value) {
        if (this.isReady()) {
            return this;
        }
        this.ready = true;
        this.value = Objects.requireNonNull(value);
        for (final Subscriber<? super VALUE> subscriber : this.subscribers) {
            subscriber.onComplete(value);
        }
        this.subscribers = null;
        return this;
    }
    
    public Completable<VALUE> then(final Consumer<? super VALUE> consumer) {
        Objects.requireNonNull(consumer);
        this.subscribe((Subscriber<? super VALUE>)consumer::accept);
        return this;
    }
    
    public <R> Completable<R> thenApply(final Function<? super VALUE, R> map) {
        final Completable<R> mappedOption = new Completable<R>();
        this.subscribe(completedValue -> mappedOption.complete(map.apply(completedValue)));
        return mappedOption;
    }
    
    public <R> Completable<R> thenCompose(final Function<? super VALUE, ? extends Completable<R>> map) {
        final Completable<R> mappedOption = new Completable<R>();
        this.subscribe(completedValue -> {
            final Completable completable = map.apply(completedValue);
            Objects.requireNonNull(mappedOption);
            completable.then(mappedOption::complete);
            return;
        });
        return mappedOption;
    }
    
    public CompletableFuture<VALUE> toFuture() {
        final CompletableFuture obj;
        final CompletableFuture<VALUE> future = obj = new CompletableFuture();
        Objects.requireNonNull(obj);
        this.then(obj::complete);
        return future;
    }
}
