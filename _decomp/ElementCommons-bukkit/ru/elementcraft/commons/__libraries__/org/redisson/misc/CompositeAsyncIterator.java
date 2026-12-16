// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.concurrent.CompletionException;
import java.util.NoSuchElementException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.AsyncIterator;

public class CompositeAsyncIterator<T> implements AsyncIterator<T>
{
    private final Iterator<AsyncIterator<T>> iterator;
    private AsyncIterator<T> currentAsyncIterator;
    private final int limit;
    private int counter;
    
    public CompositeAsyncIterator(final List<AsyncIterator<T>> asyncIterators, final int limit) {
        this.iterator = asyncIterators.iterator();
        this.limit = limit;
    }
    
    @Override
    public CompletionStage<Boolean> hasNext() {
        if (this.limit > 0 && this.limit <= this.counter) {
            return CompletableFuture.completedFuture(false);
        }
        while (this.currentAsyncIterator == null && this.iterator.hasNext()) {
            this.currentAsyncIterator = this.iterator.next();
        }
        if (this.currentAsyncIterator == null) {
            return CompletableFuture.completedFuture(false);
        }
        final CompletionStage<Boolean> main = this.currentAsyncIterator.hasNext();
        return main.thenCompose(v -> {
            if (v) {
                return CompletableFuture.completedFuture(true);
            }
            else {
                this.currentAsyncIterator = null;
                return this.hasNext();
            }
        });
    }
    
    @Override
    public CompletionStage<T> next() {
        final CompletableFuture<T> result = new CompletableFuture<T>();
        this.hasNext().thenAccept(v1 -> {
            if (!v1) {
                result.completeExceptionally(new NoSuchElementException());
                return;
            }
            else {
                this.currentAsyncIterator.next().whenComplete((v2, e2) -> {
                    if (e2 != null) {
                        result.completeExceptionally(new CompletionException(e2));
                    }
                    else {
                        result.complete(v2);
                        ++this.counter;
                    }
                });
                return;
            }
        });
        return result;
    }
}
