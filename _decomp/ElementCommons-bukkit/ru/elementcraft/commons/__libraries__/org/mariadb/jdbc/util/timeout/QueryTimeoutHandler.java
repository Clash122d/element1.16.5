// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.timeout;

public interface QueryTimeoutHandler extends AutoCloseable
{
    QueryTimeoutHandler create(final int p0);
    
    void close();
}
