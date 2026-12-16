// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;
import java.util.concurrent.ConcurrentMap;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;

public enum HaMode
{
    REPLICATION("replication") {
        @Override
        public Optional<HostAddress> getAvailableHost(final List<HostAddress> hostAddresses, final ConcurrentMap<HostAddress, Long> denyList, final boolean primary) {
            final HostAddress hostWithLessConnection = HaMode.getHostWithLessConnections(hostAddresses, denyList, primary);
            if (hostWithLessConnection != null) {
                return Optional.of(hostWithLessConnection);
            }
            return HaMode.getAvailableRoundRobinHost(this, hostAddresses, denyList, primary);
        }
    }, 
    SEQUENTIAL("sequential") {
        @Override
        public Optional<HostAddress> getAvailableHost(final List<HostAddress> hostAddresses, final ConcurrentMap<HostAddress, Long> denyList, final boolean primary) {
            return HaMode.getAvailableHostInOrder(hostAddresses, denyList, primary);
        }
    }, 
    LOAD_BALANCE_READ("load-balance-read") {
        @Override
        public Optional<HostAddress> getAvailableHost(final List<HostAddress> hostAddresses, final ConcurrentMap<HostAddress, Long> denyList, final boolean primary) {
            if (primary) {
                return HaMode$3.SEQUENTIAL.getAvailableHost(hostAddresses, denyList, true);
            }
            return HaMode$3.LOADBALANCE.getAvailableHost(hostAddresses, denyList, false);
        }
    }, 
    LOADBALANCE("load-balance") {
        @Override
        public Optional<HostAddress> getAvailableHost(final List<HostAddress> hostAddresses, final ConcurrentMap<HostAddress, Long> denyList, final boolean primary) {
            final HostAddress hostWithLessConnection = HaMode.getHostWithLessConnections(hostAddresses, denyList, primary);
            if (hostWithLessConnection != null) {
                return Optional.of(hostWithLessConnection);
            }
            return HaMode.getAvailableRoundRobinHost(this, hostAddresses, denyList, primary);
        }
    }, 
    NONE("") {
        @Override
        public Optional<HostAddress> getAvailableHost(final List<HostAddress> hostAddresses, final ConcurrentMap<HostAddress, Long> denyList, final boolean primary) {
            return hostAddresses.isEmpty() ? Optional.empty() : Optional.of(hostAddresses.get(0));
        }
    };
    
    private final String value;
    private HostAddress lastRoundRobinPrimaryHost;
    private HostAddress lastRoundRobinSecondaryHost;
    
    private HaMode(final String value) {
        this.lastRoundRobinPrimaryHost = null;
        this.lastRoundRobinSecondaryHost = null;
        this.value = value;
    }
    
    public static HaMode from(final String value) {
        for (final HaMode haMode : values()) {
            if (haMode.value.equalsIgnoreCase(value) || haMode.name().equalsIgnoreCase(value)) {
                return haMode;
            }
        }
        throw new IllegalArgumentException(String.format("Wrong argument value '%s' for HaMode", value));
    }
    
    public static Optional<HostAddress> getAvailableHostInOrder(final List<HostAddress> hostAddresses, final ConcurrentMap<HostAddress, Long> denyList, final boolean primary) {
        for (final HostAddress hostAddress : hostAddresses) {
            if (hostAddress.primary == primary) {
                if (!denyList.containsKey(hostAddress)) {
                    return Optional.of(hostAddress);
                }
                if (denyList.get(hostAddress) < System.currentTimeMillis()) {
                    denyList.remove(hostAddress);
                    return Optional.of(hostAddress);
                }
                continue;
            }
        }
        return Optional.empty();
    }
    
    public static HostAddress getHostWithLessConnections(final List<HostAddress> hostAddresses, final ConcurrentMap<HostAddress, Long> denyList, final boolean primary) {
        final long currentTime = System.currentTimeMillis();
        HostAddress hostAddressWithLessConnections = null;
        for (final HostAddress hostAddress : hostAddresses) {
            if (hostAddress.primary == primary) {
                if (denyList.containsKey(hostAddress)) {
                    if (denyList.get(hostAddress) > System.currentTimeMillis()) {
                        continue;
                    }
                    denyList.remove(hostAddress);
                }
                if (hostAddress.getThreadConnectedTimeout() == null || hostAddress.getThreadConnectedTimeout() < currentTime) {
                    return null;
                }
                if (hostAddressWithLessConnections != null && hostAddressWithLessConnections.getThreadsConnected() <= hostAddress.getThreadsConnected()) {
                    continue;
                }
                hostAddressWithLessConnections = hostAddress;
            }
        }
        return hostAddressWithLessConnections;
    }
    
    public static Optional<HostAddress> getAvailableRoundRobinHost(final HaMode haMode, final List<HostAddress> hostAddresses, final ConcurrentMap<HostAddress, Long> denyList, final boolean primary) {
        final HostAddress lastChosenHost = primary ? haMode.lastRoundRobinPrimaryHost : haMode.lastRoundRobinSecondaryHost;
        List<HostAddress> loopList;
        if (lastChosenHost == null) {
            loopList = hostAddresses;
        }
        else {
            final int lastChosenIndex = hostAddresses.indexOf(lastChosenHost);
            loopList = new ArrayList<HostAddress>();
            loopList.addAll(hostAddresses.subList(lastChosenIndex + 1, hostAddresses.size()));
            loopList.addAll(hostAddresses.subList(0, lastChosenIndex + 1));
        }
        for (final HostAddress hostAddress : loopList) {
            if (hostAddress.primary == primary) {
                if (denyList.containsKey(hostAddress)) {
                    if (denyList.get(hostAddress) > System.currentTimeMillis()) {
                        continue;
                    }
                    denyList.remove(hostAddress);
                }
                if (primary) {
                    haMode.lastRoundRobinPrimaryHost = hostAddress;
                }
                else {
                    haMode.lastRoundRobinSecondaryHost = hostAddress;
                }
                return Optional.of(hostAddress);
            }
        }
        return Optional.empty();
    }
    
    public void resetLast() {
        this.lastRoundRobinPrimaryHost = null;
        this.lastRoundRobinSecondaryHost = null;
    }
    
    public abstract Optional<HostAddress> getAvailableHost(final List<HostAddress> p0, final ConcurrentMap<HostAddress, Long> p1, final boolean p2);
}
