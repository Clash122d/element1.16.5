// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi;

import java.sql.Connection;

public interface SchemaNameResolver
{
    String resolveSchemaName(final Connection p0);
}
