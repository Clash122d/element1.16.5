// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jdbc;

import java.sql.SQLException;
import java.sql.Connection;

@FunctionalInterface
public interface Work
{
    void execute(final Connection p0) throws SQLException;
}
