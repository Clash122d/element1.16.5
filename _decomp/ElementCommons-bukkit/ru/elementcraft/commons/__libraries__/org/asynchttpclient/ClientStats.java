// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import java.util.Objects;
import java.util.Collections;
import java.util.Map;

public class ClientStats
{
    private final Map<String, HostStats> statsPerHost;
    
    public ClientStats(final Map<String, HostStats> statsPerHost) {
        this.statsPerHost = Collections.unmodifiableMap((Map<? extends String, ? extends HostStats>)statsPerHost);
    }
    
    public Map<String, HostStats> getStatsPerHost() {
        return this.statsPerHost;
    }
    
    public long getTotalConnectionCount() {
        return this.statsPerHost.values().stream().mapToLong(HostStats::getHostConnectionCount).sum();
    }
    
    public long getTotalActiveConnectionCount() {
        return this.statsPerHost.values().stream().mapToLong(HostStats::getHostActiveConnectionCount).sum();
    }
    
    public long getTotalIdleConnectionCount() {
        return this.statsPerHost.values().stream().mapToLong(HostStats::getHostIdleConnectionCount).sum();
    }
    
    @Override
    public String toString() {
        return "There are " + this.getTotalConnectionCount() + " total connections, " + this.getTotalActiveConnectionCount() + " are active and " + this.getTotalIdleConnectionCount() + " are idle.";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ClientStats that = (ClientStats)o;
        return Objects.equals(this.statsPerHost, that.statsPerHost);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.statsPerHost);
    }
}
