// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;

public interface GenericRowMapper<T>
{
    T mapRow(final DatabaseResults p0) throws SQLException;
}
