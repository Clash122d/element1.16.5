// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.api;

import java.sql.SQLException;
import java.sql.Connection;

public interface Trigger
{
    public static final int INSERT = 1;
    public static final int UPDATE = 2;
    public static final int DELETE = 4;
    public static final int SELECT = 8;
    
    default void init(final Connection connection, final String s, final String s2, final String s3, final boolean b, final int n) throws SQLException {
    }
    
    void fire(final Connection p0, final Object[] p1, final Object[] p2) throws SQLException;
    
    default void close() throws SQLException {
    }
    
    default void remove() throws SQLException {
    }
}
