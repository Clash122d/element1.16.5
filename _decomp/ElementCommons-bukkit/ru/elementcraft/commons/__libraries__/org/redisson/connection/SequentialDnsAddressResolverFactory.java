// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import io.netty.util.concurrent.Future;
import java.net.SocketAddress;
import java.util.concurrent.Callable;
import java.util.List;
import io.netty.util.concurrent.Promise;
import io.netty.resolver.InetSocketAddressResolver;
import org.slf4j.LoggerFactory;
import io.netty.util.concurrent.EventExecutor;
import io.netty.resolver.AddressResolver;
import java.net.InetAddress;
import io.netty.resolver.NameResolver;
import io.netty.channel.EventLoop;
import io.netty.resolver.dns.DnsAddressResolverGroup;
import io.netty.resolver.dns.DnsCnameCache;
import io.netty.resolver.dns.DefaultDnsCnameCache;
import io.netty.resolver.dns.DnsCache;
import io.netty.resolver.dns.DefaultDnsCache;
import io.netty.resolver.dns.DnsNameResolverBuilder;
import java.net.InetSocketAddress;
import io.netty.resolver.AddressResolverGroup;
import io.netty.resolver.dns.DnsServerAddressStreamProvider;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.DatagramChannel;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.AsyncSemaphore;
import org.slf4j.Logger;

public class SequentialDnsAddressResolverFactory implements AddressResolverGroupFactory
{
    static final Logger log;
    private final AsyncSemaphore asyncSemaphore;
    
    public SequentialDnsAddressResolverFactory() {
        this(2);
    }
    
    public SequentialDnsAddressResolverFactory(final int concurrencyLevel) {
        this.asyncSemaphore = new AsyncSemaphore(concurrencyLevel);
    }
    
    @Override
    public AddressResolverGroup<InetSocketAddress> create(final Class<? extends DatagramChannel> channelType, final Class<? extends SocketChannel> socketChannelType, final DnsServerAddressStreamProvider nameServerProvider) {
        final DnsNameResolverBuilder dnsResolverBuilder = new DnsNameResolverBuilder();
        try {
            dnsResolverBuilder.getClass().getMethod("socketChannelType", Class.class, Boolean.TYPE);
            dnsResolverBuilder.socketChannelType((Class)socketChannelType, true);
        }
        catch (final NoSuchMethodException e) {
            SequentialDnsAddressResolverFactory.log.warn("DNS TCP fallback on UDP query timeout disabled. Upgrade Netty to 4.1.105 or higher.");
            dnsResolverBuilder.socketChannelType((Class)socketChannelType);
        }
        dnsResolverBuilder.channelType((Class)channelType).nameServerProvider(nameServerProvider).resolveCache((DnsCache)new DefaultDnsCache()).cnameCache((DnsCnameCache)new DefaultDnsCnameCache());
        final DnsAddressResolverGroup group = new DnsAddressResolverGroup(dnsResolverBuilder) {
            protected AddressResolver<InetSocketAddress> newAddressResolver(final EventLoop eventLoop, final NameResolver<InetAddress> resolver) throws Exception {
                return (AddressResolver<InetSocketAddress>)new LimitedInetSocketAddressResolver(SequentialDnsAddressResolverFactory.this.asyncSemaphore, (EventExecutor)eventLoop, resolver);
            }
        };
        return (AddressResolverGroup<InetSocketAddress>)group;
    }
    
    static {
        log = LoggerFactory.getLogger((Class)SequentialDnsAddressResolverFactory.class);
    }
    
    static class LimitedInetSocketAddressResolver extends InetSocketAddressResolver
    {
        final AsyncSemaphore semaphore;
        
        LimitedInetSocketAddressResolver(final AsyncSemaphore semaphore, final EventExecutor executor, final NameResolver<InetAddress> nameResolver) {
            super(executor, (NameResolver)nameResolver);
            this.semaphore = semaphore;
        }
        
        protected void doResolve(final InetSocketAddress unresolvedAddress, final Promise<InetSocketAddress> promise) throws Exception {
            this.execute(() -> {
                super.doResolve(unresolvedAddress, promise);
                return null;
            }, promise);
        }
        
        protected void doResolveAll(final InetSocketAddress unresolvedAddress, final Promise<List<InetSocketAddress>> promise) throws Exception {
            this.execute(() -> {
                super.doResolveAll(unresolvedAddress, promise);
                return null;
            }, promise);
        }
        
        private void execute(final Callable<?> callable, final Promise<?> promise) {
            this.semaphore.acquire().thenAccept(s -> {
                promise.addListener(r -> this.semaphore.release());
                try {
                    callable.call();
                }
                catch (final Exception e) {
                    promise.setFailure((Throwable)e);
                }
            });
        }
    }
}
