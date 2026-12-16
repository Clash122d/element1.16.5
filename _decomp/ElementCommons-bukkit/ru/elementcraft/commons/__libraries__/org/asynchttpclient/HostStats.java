// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import java.util.Objects;

public class HostStats
{
    private final long activeConnectionCount;
    private final long idleConnectionCount;
    
    public HostStats(final long activeConnectionCount, final long idleConnectionCount) {
        this.activeConnectionCount = activeConnectionCount;
        this.idleConnectionCount = idleConnectionCount;
    }
    
    public long getHostConnectionCount() {
        return this.activeConnectionCount + this.idleConnectionCount;
    }
    
    public long getHostActiveConnectionCount() {
        return this.activeConnectionCount;
    }
    
    public long getHostIdleConnectionCount() {
        return this.idleConnectionCount;
    }
    
    @Override
    public String toString() {
        return "There are " + this.getHostConnectionCount() + " total connections, " + this.getHostActiveConnectionCount() + " are active and " + this.getHostIdleConnectionCount() + " are idle.";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final HostStats hostStats = (HostStats)o;
        return this.activeConnectionCount == hostStats.activeConnectionCount && this.idleConnectionCount == hostStats.idleConnectionCount;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.activeConnectionCount, this.idleConnectionCount);
    }
}
