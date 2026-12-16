// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;

public abstract class SimpleFutureListener<V> implements FutureListener<V>
{
    public final void operationComplete(final Future<V> future) throws Exception {
        if (future.isSuccess()) {
            this.onSuccess(future.getNow());
        }
        else {
            this.onFailure(future.cause());
        }
    }
    
    protected abstract void onSuccess(final V p0) throws Exception;
    
    protected abstract void onFailure(final Throwable p0) throws Exception;
}
