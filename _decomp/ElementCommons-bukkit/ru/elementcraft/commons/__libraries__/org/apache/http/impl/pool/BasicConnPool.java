// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.pool;

import ru.elementcraft.commons.__libraries__.org.apache.http.pool.PoolEntry;
import ru.elementcraft.commons.__libraries__.org.apache.http.config.ConnectionConfig;
import ru.elementcraft.commons.__libraries__.org.apache.http.config.SocketConfig;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpParams;
import ru.elementcraft.commons.__libraries__.org.apache.http.pool.ConnFactory;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.ThreadingBehavior;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.Contract;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpClientConnection;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpHost;
import ru.elementcraft.commons.__libraries__.org.apache.http.pool.AbstractConnPool;

@Contract(threading = ThreadingBehavior.SAFE_CONDITIONAL)
public class BasicConnPool extends AbstractConnPool<HttpHost, HttpClientConnection, BasicPoolEntry>
{
    private static final AtomicLong COUNTER;
    
    public BasicConnPool(final ConnFactory<HttpHost, HttpClientConnection> connFactory) {
        super(connFactory, 2, 20);
    }
    
    @Deprecated
    public BasicConnPool(final HttpParams params) {
        super(new BasicConnFactory(params), 2, 20);
    }
    
    public BasicConnPool(final SocketConfig sconfig, final ConnectionConfig cconfig) {
        super(new BasicConnFactory(sconfig, cconfig), 2, 20);
    }
    
    public BasicConnPool() {
        super(new BasicConnFactory(SocketConfig.DEFAULT, ConnectionConfig.DEFAULT), 2, 20);
    }
    
    @Override
    protected BasicPoolEntry createEntry(final HttpHost host, final HttpClientConnection conn) {
        return new BasicPoolEntry(Long.toString(BasicConnPool.COUNTER.getAndIncrement()), host, conn);
    }
    
    @Override
    protected boolean validate(final BasicPoolEntry entry) {
        return !((PoolEntry<T, HttpClientConnection>)entry).getConnection().isStale();
    }
    
    static {
        COUNTER = new AtomicLong();
    }
}
