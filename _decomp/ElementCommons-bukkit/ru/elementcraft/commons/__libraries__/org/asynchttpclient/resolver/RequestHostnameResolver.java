// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.resolver;

import org.slf4j.LoggerFactory;
import io.netty.util.concurrent.GenericFutureListener;
import java.util.Iterator;
import java.util.ArrayList;
import io.netty.util.concurrent.Promise;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.SimpleFutureListener;
import io.netty.util.concurrent.ImmediateEventExecutor;
import java.util.List;
import io.netty.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;
import java.net.InetSocketAddress;
import java.net.InetAddress;
import io.netty.resolver.NameResolver;
import org.slf4j.Logger;

public enum RequestHostnameResolver
{
    INSTANCE;
    
    private static final Logger LOGGER;
    
    public Future<List<InetSocketAddress>> resolve(final NameResolver<InetAddress> nameResolver, final InetSocketAddress unresolvedAddress, final AsyncHandler<?> asyncHandler) {
        final String hostname = unresolvedAddress.getHostString();
        final int port = unresolvedAddress.getPort();
        final Promise<List<InetSocketAddress>> promise = (Promise<List<InetSocketAddress>>)ImmediateEventExecutor.INSTANCE.newPromise();
        try {
            asyncHandler.onHostnameResolutionAttempt(hostname);
        }
        catch (final Exception e) {
            RequestHostnameResolver.LOGGER.error("onHostnameResolutionAttempt crashed", (Throwable)e);
            promise.tryFailure((Throwable)e);
            return (Future<List<InetSocketAddress>>)promise;
        }
        final Future<List<InetAddress>> whenResolved = (Future<List<InetAddress>>)nameResolver.resolveAll(hostname);
        whenResolved.addListener((GenericFutureListener)new SimpleFutureListener<List<InetAddress>>() {
            @Override
            protected void onSuccess(final List<InetAddress> value) {
                final ArrayList<InetSocketAddress> socketAddresses = new ArrayList<InetSocketAddress>(value.size());
                for (final InetAddress a : value) {
                    socketAddresses.add(new InetSocketAddress(a, port));
                }
                try {
                    asyncHandler.onHostnameResolutionSuccess(hostname, socketAddresses);
                }
                catch (final Exception e) {
                    RequestHostnameResolver.LOGGER.error("onHostnameResolutionSuccess crashed", (Throwable)e);
                    promise.tryFailure((Throwable)e);
                    return;
                }
                promise.trySuccess((Object)socketAddresses);
            }
            
            @Override
            protected void onFailure(final Throwable t) {
                try {
                    asyncHandler.onHostnameResolutionFailure(hostname, t);
                }
                catch (final Exception e) {
                    RequestHostnameResolver.LOGGER.error("onHostnameResolutionFailure crashed", (Throwable)e);
                    promise.tryFailure((Throwable)e);
                    return;
                }
                promise.tryFailure(t);
            }
        });
        return (Future<List<InetSocketAddress>>)promise;
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)RequestHostnameResolver.class);
    }
}
