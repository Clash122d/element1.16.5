// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import java.util.concurrent.CompletableFuture;

public class RemotePromise<T> extends CompletableFuture<T>
{
    private final String requestId;
    private CompletableFuture<Boolean> addFuture;
    
    public RemotePromise(final String requestId) {
        this.requestId = requestId;
    }
    
    public String getRequestId() {
        return this.requestId;
    }
    
    public void setAddFuture(final CompletableFuture<Boolean> addFuture) {
        this.addFuture = addFuture;
    }
    
    public CompletableFuture<Boolean> getAddFuture() {
        return this.addFuture;
    }
    
    public void doCancel(final boolean mayInterruptIfRunning) {
        super.cancel(mayInterruptIfRunning);
    }
    
    public CompletableFuture<Boolean> cancelAsync(final boolean mayInterruptIfRunning) {
        return CompletableFuture.completedFuture(false);
    }
}
