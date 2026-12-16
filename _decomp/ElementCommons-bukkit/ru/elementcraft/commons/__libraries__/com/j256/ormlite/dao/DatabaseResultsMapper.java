// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;

public interface DatabaseResultsMapper<T>
{
    T mapRow(final DatabaseResults p0) throws SQLException;
}
