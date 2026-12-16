// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import java.sql.SQLException;

public interface SimpleRowSource
{
    Object[] readRow() throws SQLException;
    
    void close();
    
    void reset() throws SQLException;
}
