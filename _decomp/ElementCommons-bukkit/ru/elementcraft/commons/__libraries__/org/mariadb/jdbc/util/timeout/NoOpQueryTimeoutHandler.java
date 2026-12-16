// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.timeout;

public class NoOpQueryTimeoutHandler implements QueryTimeoutHandler
{
    public static final NoOpQueryTimeoutHandler INSTANCE;
    
    @Override
    public QueryTimeoutHandler create(final int queryTimeout) {
        return NoOpQueryTimeoutHandler.INSTANCE;
    }
    
    @Override
    public void close() {
    }
    
    static {
        INSTANCE = new NoOpQueryTimeoutHandler();
    }
}
