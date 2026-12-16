// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.iterator;

import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.NoSuchElementException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.AsyncIterator;

public abstract class BaseAsyncIterator<V, E> implements AsyncIterator<V>
{
    private Iterator<E> lastIt;
    protected String nextItPos;
    protected RedisClient client;
    
    public BaseAsyncIterator() {
        this.nextItPos = "0";
    }
    
    @Override
    public CompletionStage<Boolean> hasNext() {
        final CompletableFuture<Boolean> result = new CompletableFuture<Boolean>();
        if (this.nextItPos == null && (this.lastIt == null || !this.lastIt.hasNext())) {
            result.complete(false);
            return result;
        }
        if (this.lastIt == null || !this.lastIt.hasNext()) {
            this.iterator(this.client, this.nextItPos).whenComplete((v, e) -> {
                if (e != null || v == null) {
                    this.client = null;
                    this.nextItPos = null;
                    result.complete(false);
                }
                else {
                    this.client = v.getRedisClient();
                    this.nextItPos = v.getPos();
                    this.lastIt = v.getValues().iterator();
                    if ("0".equals(this.nextItPos)) {
                        this.nextItPos = null;
                    }
                    result.complete(this.lastIt.hasNext());
                }
                return;
            });
        }
        else {
            result.complete(true);
        }
        return result;
    }
    
    @Override
    public CompletionStage<V> next() {
        final CompletableFuture<V> result = new CompletableFuture<V>();
        this.hasNext().thenAccept(v -> {
            if (!v) {
                result.completeExceptionally(new NoSuchElementException());
                return;
            }
            else {
                final E next = this.lastIt.next();
                result.complete(this.getValue(next));
                return;
            }
        });
        return result;
    }
    
    protected abstract RFuture<ScanResult<E>> iterator(final RedisClient p0, final String p1);
    
    protected V getValue(final E entry) {
        return (V)entry;
    }
}
