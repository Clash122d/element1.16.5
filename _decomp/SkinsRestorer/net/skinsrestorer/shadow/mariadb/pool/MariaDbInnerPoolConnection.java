// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.pool;

import net.skinsrestorer.shadow.mariadb.Connection;
import java.util.concurrent.atomic.AtomicLong;
import net.skinsrestorer.shadow.mariadb.MariaDbPoolConnection;

public class MariaDbInnerPoolConnection extends MariaDbPoolConnection
{
    private final AtomicLong lastUsed;
    
    public MariaDbInnerPoolConnection(final Connection connection) {
        super(connection);
        this.lastUsed = new AtomicLong(System.nanoTime());
    }
    
    public AtomicLong getLastUsed() {
        return this.lastUsed;
    }
    
    public void lastUsedToNow() {
        this.lastUsed.set(System.nanoTime());
    }
    
    public void ensureValidation() {
        this.lastUsed.set(0L);
    }
}
