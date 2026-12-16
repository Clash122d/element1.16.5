// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import org.slf4j.LoggerFactory;
import io.netty.util.concurrent.GenericFutureListener;
import java.util.List;
import java.net.UnknownHostException;
import java.net.InetAddress;
import io.netty.util.NetUtil;
import java.util.function.Function;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import io.netty.util.concurrent.Future;
import java.util.Iterator;
import java.net.SocketAddress;
import io.netty.util.concurrent.EventExecutor;
import java.util.HashMap;
import io.netty.resolver.AddressResolverGroup;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.util.Map;
import java.net.InetSocketAddress;
import io.netty.resolver.AddressResolver;
import org.slf4j.Logger;

public class DNSMonitor
{
    private static final Logger log;
    private final AddressResolver<InetSocketAddress> resolver;
    private final ConnectionManager connectionManager;
    private final Map<RedisURI, InetSocketAddress> masters;
    private final Map<RedisURI, InetSocketAddress> slaves;
    private volatile Timeout dnsMonitorFuture;
    private final long dnsMonitoringInterval;
    private boolean printed;
    
    public DNSMonitor(final ConnectionManager connectionManager, final RedisClient masterHost, final Collection<RedisURI> slaveHosts, final long dnsMonitoringInterval, final AddressResolverGroup<InetSocketAddress> resolverGroup) {
        this.masters = new HashMap<RedisURI, InetSocketAddress>();
        this.slaves = new HashMap<RedisURI, InetSocketAddress>();
        this.resolver = (AddressResolver<InetSocketAddress>)resolverGroup.getResolver((EventExecutor)connectionManager.getServiceManager().getGroup().next());
        masterHost.resolveAddr().join();
        this.masters.put(masterHost.getConfig().getAddress(), masterHost.getAddr());
        for (final RedisURI host : slaveHosts) {
            final Future<InetSocketAddress> resolveFuture = (Future<InetSocketAddress>)this.resolver.resolve((SocketAddress)InetSocketAddress.createUnresolved(host.getHost(), host.getPort()));
            resolveFuture.syncUninterruptibly();
            this.slaves.put(host, (InetSocketAddress)resolveFuture.getNow());
        }
        this.connectionManager = connectionManager;
        this.dnsMonitoringInterval = dnsMonitoringInterval;
    }
    
    public void start() {
        this.monitorDnsChange();
        DNSMonitor.log.debug("DNS monitoring enabled; Current masters: {}, slaves: {}", (Object)this.masters, (Object)this.slaves);
    }
    
    public void stop() {
        if (this.dnsMonitorFuture != null) {
            this.dnsMonitorFuture.cancel();
        }
    }
    
    private void monitorDnsChange() {
        this.dnsMonitorFuture = this.connectionManager.getServiceManager().newTimeout(t -> {
            if (this.connectionManager.getServiceManager().isShuttingDown()) {
                return;
            }
            final CompletableFuture<Void> mf = this.monitorMasters();
            final CompletableFuture<Void> sf = this.monitorSlaves();
            CompletableFuture.allOf(mf, sf).whenComplete((r, e) -> this.monitorDnsChange());
        }, this.dnsMonitoringInterval, TimeUnit.MILLISECONDS);
    }
    
    private CompletableFuture<Void> monitorMasters() {
        final List<CompletableFuture<Void>> futures = new ArrayList<CompletableFuture<Void>>();
        for (final Map.Entry<RedisURI, InetSocketAddress> entry : this.masters.entrySet()) {
            final CompletableFuture<Void> promise = new CompletableFuture<Void>();
            futures.add(promise);
            final CompletableFuture<List<RedisURI>> ipsFuture = this.connectionManager.getServiceManager().resolveAll(entry.getKey());
            ipsFuture.whenComplete((addresses, ex) -> {
                if (ex != null) {
                    DNSMonitor.log.error("Unable to resolve {}", (Object)entry.getKey().getHost(), (Object)ex);
                    promise.complete(null);
                    return;
                }
                else {
                    if (addresses.size() > 1 && !this.printed) {
                        DNSMonitor.log.warn("Use Redisson PRO version (https://redisson.pro) with Proxy mode feature to utilize all ip addresses: {} resolved by: {}", (Object)addresses, entry.getKey());
                        this.printed = true;
                    }
                    addresses.iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final RedisURI address = iterator2.next();
                        if (address.equals(entry.getValue())) {
                            DNSMonitor.log.debug("{} resolved to {}", (Object)entry.getKey().getHost(), (Object)addresses);
                            promise.complete(null);
                            return;
                        }
                    }
                    final int index = 0;
                    if (addresses.size() > 1) {
                        addresses.sort(Comparator.comparing((Function<? super E, ? extends Comparable>)RedisURI::getHost));
                    }
                    final RedisURI address2 = addresses.get(index);
                    DNSMonitor.log.debug("{} resolved to {} and {} selected", new Object[] { entry.getKey().getHost(), addresses, address2 });
                    try {
                        final InetSocketAddress currentMasterAddr = entry.getValue();
                        final byte[] addr = NetUtil.createByteArrayFromIpAddressString(address2.getHost());
                        final InetSocketAddress newMasterAddr = new InetSocketAddress(InetAddress.getByAddress(entry.getKey().getHost(), addr), address2.getPort());
                        if (!address2.equals(currentMasterAddr)) {
                            DNSMonitor.log.info("Detected DNS change. Master {} has changed ip from {} to {}", new Object[] { entry.getKey(), currentMasterAddr.getAddress().getHostAddress(), newMasterAddr.getAddress().getHostAddress() });
                            final MasterSlaveEntry masterSlaveEntry = this.connectionManager.getEntry(currentMasterAddr);
                            if (masterSlaveEntry == null) {
                                DNSMonitor.log.error("Unable to find entry for current master {}", (Object)currentMasterAddr);
                                promise.complete(null);
                            }
                            else {
                                final CompletableFuture<RedisClient> changeFuture = masterSlaveEntry.changeMaster(newMasterAddr, entry.getKey());
                                final UnknownHostException e;
                                changeFuture.whenComplete((r, e) -> {
                                    promise.complete(null);
                                    if (e == null) {
                                        this.masters.put(entry.getKey(), newMasterAddr);
                                    }
                                });
                            }
                        }
                        else {
                            promise.complete(null);
                        }
                    }
                    catch (final UnknownHostException e) {
                        DNSMonitor.log.error(e.getMessage(), (Throwable)e);
                        promise.complete(null);
                    }
                    return;
                }
            });
        }
        return CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
    }
    
    private CompletableFuture<Void> monitorSlaves() {
        final List<CompletableFuture<Void>> futures = new ArrayList<CompletableFuture<Void>>();
        for (final Map.Entry<RedisURI, InetSocketAddress> entry : this.slaves.entrySet()) {
            final CompletableFuture<Void> promise = new CompletableFuture<Void>();
            futures.add(promise);
            DNSMonitor.log.debug("Request sent to resolve ip address for slave host: {}", (Object)entry.getKey().getHost());
            final Future<InetSocketAddress> resolveFuture = (Future<InetSocketAddress>)this.resolver.resolve((SocketAddress)InetSocketAddress.createUnresolved(entry.getKey().getHost(), entry.getKey().getPort()));
            resolveFuture.addListener((GenericFutureListener)(future -> {
                if (!future.isSuccess()) {
                    DNSMonitor.log.error("Unable to resolve {}", (Object)entry.getKey().getHost(), (Object)future.cause());
                    promise.complete(null);
                    return;
                }
                DNSMonitor.log.debug("Resolved ip: {} for slave host: {}", (Object)((InetSocketAddress)future.getNow()).getAddress(), (Object)entry.getKey().getHost());
                final InetSocketAddress currentSlaveAddr = entry.getValue();
                final InetSocketAddress newSlaveAddr = (InetSocketAddress)future.getNow();
                if (!newSlaveAddr.getAddress().equals(currentSlaveAddr.getAddress())) {
                    DNSMonitor.log.info("Detected DNS change. Slave {} has changed ip from {} to {}", new Object[] { entry.getKey().getHost(), currentSlaveAddr.getAddress().getHostAddress(), newSlaveAddr.getAddress().getHostAddress() });
                    boolean slaveFound = false;
                    for (final MasterSlaveEntry masterSlaveEntry : this.connectionManager.getEntrySet()) {
                        if (!masterSlaveEntry.hasSlave(currentSlaveAddr)) {
                            continue;
                        }
                        slaveFound = true;
                        if (masterSlaveEntry.hasSlave(newSlaveAddr)) {
                            final CompletableFuture<Boolean> slaveUpFuture = masterSlaveEntry.slaveUpAsync(newSlaveAddr);
                            slaveUpFuture.whenComplete((r, e) -> {
                                if (e != null) {
                                    promise.complete(null);
                                    return;
                                }
                                else {
                                    if (r) {
                                        this.slaves.put(entry.getKey(), newSlaveAddr);
                                        masterSlaveEntry.slaveDown(currentSlaveAddr);
                                    }
                                    promise.complete(null);
                                    return;
                                }
                            });
                            break;
                        }
                        final CompletableFuture<Void> addFuture = masterSlaveEntry.addSlave(newSlaveAddr, entry.getKey());
                        addFuture.whenComplete((res, e) -> {
                            if (e != null) {
                                DNSMonitor.log.error("Can't add slave: {}", (Object)newSlaveAddr, (Object)e);
                                promise.complete(null);
                                return;
                            }
                            else {
                                this.slaves.put(entry.getKey(), newSlaveAddr);
                                masterSlaveEntry.slaveDown(currentSlaveAddr);
                                promise.complete(null);
                                return;
                            }
                        });
                        break;
                    }
                    if (!slaveFound) {
                        promise.complete(null);
                    }
                }
                else {
                    promise.complete(null);
                }
            }));
        }
        return CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
    }
    
    static {
        log = LoggerFactory.getLogger((Class)DNSMonitor.class);
    }
}
