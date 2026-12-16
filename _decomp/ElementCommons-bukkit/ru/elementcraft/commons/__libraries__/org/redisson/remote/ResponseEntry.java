// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import io.netty.util.Timeout;
import java.util.concurrent.CompletableFuture;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.List;
import java.util.Map;

public class ResponseEntry
{
    private final Map<String, List<Result>> responses;
    private final AtomicBoolean started;
    
    public ResponseEntry() {
        this.responses = new HashMap<String, List<Result>>();
        this.started = new AtomicBoolean();
    }
    
    public Map<String, List<Result>> getResponses() {
        return this.responses;
    }
    
    public AtomicBoolean getStarted() {
        return this.started;
    }
    
    public static class Result
    {
        private final CompletableFuture<? extends RRemoteServiceResponse> promise;
        private Timeout responseTimeoutFuture;
        
        public Result(final CompletableFuture<? extends RRemoteServiceResponse> promise) {
            this.promise = promise;
        }
        
        public <T extends RRemoteServiceResponse> CompletableFuture<T> getPromise() {
            return (CompletableFuture<T>)this.promise;
        }
        
        public void setResponseTimeoutFuture(final Timeout responseTimeoutFuture) {
            this.responseTimeoutFuture = responseTimeoutFuture;
        }
        
        public void cancelResponseTimeout() {
            this.responseTimeoutFuture.cancel();
        }
    }
}
