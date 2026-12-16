// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.api;

import java.sql.SQLException;
import java.sql.Connection;

public interface Aggregate
{
    default void init(final Connection connection) throws SQLException {
    }
    
    int getInternalType(final int[] p0) throws SQLException;
    
    void add(final Object p0) throws SQLException;
    
    Object getResult() throws SQLException;
}
