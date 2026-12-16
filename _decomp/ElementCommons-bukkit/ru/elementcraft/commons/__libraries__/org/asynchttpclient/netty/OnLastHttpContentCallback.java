// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty;

public abstract class OnLastHttpContentCallback
{
    protected final NettyResponseFuture<?> future;
    
    protected OnLastHttpContentCallback(final NettyResponseFuture<?> future) {
        this.future = future;
    }
    
    public abstract void call() throws Exception;
    
    public NettyResponseFuture<?> future() {
        return this.future;
    }
}
