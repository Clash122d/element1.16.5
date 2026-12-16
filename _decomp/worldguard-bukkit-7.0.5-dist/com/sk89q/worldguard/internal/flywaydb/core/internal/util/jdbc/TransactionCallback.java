// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.jdbc;

import java.sql.SQLException;

public interface TransactionCallback<T>
{
    T doInTransaction() throws SQLException;
}
