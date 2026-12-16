// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.support;

import java.sql.SQLException;

public interface GeneratedKeyHolder
{
    String getColumnName();
    
    void addKey(final Number p0) throws SQLException;
}
