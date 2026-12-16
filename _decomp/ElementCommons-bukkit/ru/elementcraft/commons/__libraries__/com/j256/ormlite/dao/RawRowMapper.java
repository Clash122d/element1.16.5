// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.sql.SQLException;

public interface RawRowMapper<T>
{
    T mapRow(final String[] p0, final String[] p1) throws SQLException;
}
