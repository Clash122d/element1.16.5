// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.jdbc;

import java.sql.SQLException;
import java.sql.ResultSet;

public interface RowMapper<T>
{
    T mapRow(final ResultSet p0) throws SQLException;
}
