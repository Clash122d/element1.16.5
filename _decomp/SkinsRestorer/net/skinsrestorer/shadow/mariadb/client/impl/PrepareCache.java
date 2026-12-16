// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.impl;

import java.util.Iterator;
import net.skinsrestorer.shadow.mariadb.message.server.PrepareResultPacket;
import net.skinsrestorer.shadow.mariadb.export.Prepare;
import net.skinsrestorer.shadow.mariadb.ServerPreparedStatement;
import net.skinsrestorer.shadow.mariadb.client.Client;
import java.util.Map;
import net.skinsrestorer.shadow.mariadb.message.server.CachedPrepareResultPacket;
import java.util.LinkedHashMap;

public final class PrepareCache extends LinkedHashMap<String, CachedPrepareResultPacket> implements net.skinsrestorer.shadow.mariadb.client.PrepareCache
{
    private static final long serialVersionUID = -8922905563713952695L;
    private final int maxSize;
    private final transient StandardClient con;
    
    public PrepareCache(final int size, final StandardClient con) {
        super(size, 0.75f, true);
        this.maxSize = size;
        this.con = con;
    }
    
    public boolean removeEldestEntry(final Map.Entry<String, CachedPrepareResultPacket> eldest) {
        if (this.size() > this.maxSize) {
            eldest.getValue().unCache(this.con);
            return true;
        }
        return false;
    }
    
    @Override
    public synchronized Prepare get(final String key, final ServerPreparedStatement preparedStatement) {
        final CachedPrepareResultPacket prepare = super.get(key);
        if (prepare != null && preparedStatement != null) {
            prepare.incrementUse(preparedStatement);
        }
        return prepare;
    }
    
    @Override
    public synchronized Prepare put(final String key, final Prepare result, final ServerPreparedStatement preparedStatement) {
        final CachedPrepareResultPacket cached = super.get(key);
        if (cached != null) {
            cached.incrementUse(preparedStatement);
            ((CachedPrepareResultPacket)result).unCache(this.con);
            return cached;
        }
        if (((CachedPrepareResultPacket)result).cache()) {
            ((CachedPrepareResultPacket)result).incrementUse(preparedStatement);
            super.put(key, (CachedPrepareResultPacket)result);
        }
        return null;
    }
    
    @Override
    public CachedPrepareResultPacket get(final Object key) {
        throw new IllegalStateException("not available method");
    }
    
    public CachedPrepareResultPacket put(final String key, final PrepareResultPacket result) {
        throw new IllegalStateException("not available method");
    }
    
    @Override
    public void reset() {
        for (final CachedPrepareResultPacket prep : ((LinkedHashMap<K, CachedPrepareResultPacket>)this).values()) {
            prep.reset();
        }
        this.clear();
    }
}
