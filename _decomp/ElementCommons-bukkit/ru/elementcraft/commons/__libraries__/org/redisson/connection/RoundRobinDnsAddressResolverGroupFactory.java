// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import org.slf4j.LoggerFactory;
import io.netty.resolver.AddressResolverGroup;
import io.netty.resolver.dns.RoundRobinDnsAddressResolverGroup;
import io.netty.resolver.dns.DnsCnameCache;
import io.netty.resolver.dns.DefaultDnsCnameCache;
import io.netty.resolver.dns.DnsCache;
import io.netty.resolver.dns.DefaultDnsCache;
import io.netty.resolver.dns.DnsNameResolverBuilder;
import io.netty.resolver.dns.DnsAddressResolverGroup;
import io.netty.resolver.dns.DnsServerAddressStreamProvider;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.DatagramChannel;
import org.slf4j.Logger;

public class RoundRobinDnsAddressResolverGroupFactory implements AddressResolverGroupFactory
{
    static final Logger log;
    
    public DnsAddressResolverGroup create(final Class<? extends DatagramChannel> channelType, final Class<? extends SocketChannel> socketChannelType, final DnsServerAddressStreamProvider nameServerProvider) {
        final DnsNameResolverBuilder dnsResolverBuilder = new DnsNameResolverBuilder();
        try {
            dnsResolverBuilder.getClass().getMethod("socketChannelType", Class.class, Boolean.TYPE);
            dnsResolverBuilder.socketChannelType((Class)socketChannelType, true);
        }
        catch (final NoSuchMethodException e) {
            RoundRobinDnsAddressResolverGroupFactory.log.warn("DNS TCP fallback on UDP query timeout disabled. Upgrade Netty to 4.1.105 or higher.");
            dnsResolverBuilder.socketChannelType((Class)socketChannelType);
        }
        dnsResolverBuilder.channelType((Class)channelType).nameServerProvider(nameServerProvider).resolveCache((DnsCache)new DefaultDnsCache()).cnameCache((DnsCnameCache)new DefaultDnsCnameCache());
        return (DnsAddressResolverGroup)new RoundRobinDnsAddressResolverGroup(dnsResolverBuilder);
    }
    
    static {
        log = LoggerFactory.getLogger((Class)RoundRobinDnsAddressResolverGroupFactory.class);
    }
}
