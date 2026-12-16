// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.conn.tsccm;

import ru.elementcraft.commons.__libraries__.org.apache.http.conn.ClientConnectionManager;
import ru.elementcraft.commons.__libraries__.org.apache.http.impl.conn.AbstractPoolEntry;
import ru.elementcraft.commons.__libraries__.org.apache.http.impl.conn.AbstractPooledConnAdapter;

@Deprecated
public class BasicPooledConnAdapter extends AbstractPooledConnAdapter
{
    protected BasicPooledConnAdapter(final ThreadSafeClientConnManager tsccm, final AbstractPoolEntry entry) {
        super(tsccm, entry);
        this.markReusable();
    }
    
    @Override
    protected ClientConnectionManager getManager() {
        return super.getManager();
    }
    
    @Override
    protected AbstractPoolEntry getPoolEntry() {
        return super.getPoolEntry();
    }
    
    @Override
    protected void detach() {
        super.detach();
    }
}
