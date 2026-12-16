// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import java.sql.SQLException;
import java.sql.ResultSet;

public interface ResultSetHandler<T>
{
    T handle(final ResultSet p0) throws SQLException;
}
