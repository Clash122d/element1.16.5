// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import java.net.InetSocketAddress;
import io.netty.resolver.AddressResolverGroup;
import io.netty.resolver.dns.DnsServerAddressStreamProvider;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.DatagramChannel;

public interface AddressResolverGroupFactory
{
    AddressResolverGroup<InetSocketAddress> create(final Class<? extends DatagramChannel> p0, final Class<? extends SocketChannel> p1, final DnsServerAddressStreamProvider p2);
}
