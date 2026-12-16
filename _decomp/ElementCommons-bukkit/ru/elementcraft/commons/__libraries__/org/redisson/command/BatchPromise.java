// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.command;

import java.util.concurrent.CompletableFuture;

public class BatchPromise<T> extends CompletableFuture<T>
{
    private final CompletableFuture<Void> sentPromise;
    
    public BatchPromise() {
        this.sentPromise = new CompletableFuture<Void>();
    }
    
    public CompletableFuture<Void> getSentPromise() {
        return this.sentPromise;
    }
    
    @Override
    public boolean cancel(final boolean mayInterruptIfRunning) {
        return false;
    }
}
