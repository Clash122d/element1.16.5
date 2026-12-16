// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.pool;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Connection;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.MariaDbPoolConnection;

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
