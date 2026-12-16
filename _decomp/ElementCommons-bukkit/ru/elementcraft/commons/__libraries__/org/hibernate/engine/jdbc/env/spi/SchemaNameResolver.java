// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.sql.Connection;

public interface SchemaNameResolver
{
    String resolveSchemaName(final Connection p0, final Dialect p1) throws SQLException;
}
