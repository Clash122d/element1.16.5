// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;

public interface Clause
{
    void appendSql(final DatabaseType p0, final String p1, final StringBuilder p2, final List<ArgumentHolder> p3, final Clause p4) throws SQLException;
}
