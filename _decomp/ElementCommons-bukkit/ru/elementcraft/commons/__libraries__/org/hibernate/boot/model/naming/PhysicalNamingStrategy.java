// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface PhysicalNamingStrategy
{
    Identifier toPhysicalCatalogName(final Identifier p0, final JdbcEnvironment p1);
    
    Identifier toPhysicalSchemaName(final Identifier p0, final JdbcEnvironment p1);
    
    Identifier toPhysicalTableName(final Identifier p0, final JdbcEnvironment p1);
    
    Identifier toPhysicalSequenceName(final Identifier p0, final JdbcEnvironment p1);
    
    Identifier toPhysicalColumnName(final Identifier p0, final JdbcEnvironment p1);
    
    default Identifier toPhysicalTypeName(final Identifier logicalName, final JdbcEnvironment jdbcEnvironment) {
        return this.toPhysicalTableName(logicalName, jdbcEnvironment);
    }
}
