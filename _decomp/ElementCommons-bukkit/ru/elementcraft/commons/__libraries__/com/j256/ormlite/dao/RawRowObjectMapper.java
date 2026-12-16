// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataType;

public interface RawRowObjectMapper<T>
{
    T mapRow(final String[] p0, final DataType[] p1, final Object[] p2) throws SQLException;
}
