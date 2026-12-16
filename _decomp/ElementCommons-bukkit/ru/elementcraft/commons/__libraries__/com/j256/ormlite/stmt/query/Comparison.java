// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;

interface Comparison extends Clause
{
    String getColumnName();
    
    void appendOperation(final StringBuilder p0);
    
    void appendValue(final DatabaseType p0, final StringBuilder p1, final List<ArgumentHolder> p2) throws SQLException;
}
