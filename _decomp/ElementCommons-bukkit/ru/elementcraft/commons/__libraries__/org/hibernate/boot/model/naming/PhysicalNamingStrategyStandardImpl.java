// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import java.io.Serializable;

public class PhysicalNamingStrategyStandardImpl implements PhysicalNamingStrategy, Serializable
{
    public static final PhysicalNamingStrategyStandardImpl INSTANCE;
    
    @Override
    public Identifier toPhysicalCatalogName(final Identifier logicalName, final JdbcEnvironment context) {
        return logicalName;
    }
    
    @Override
    public Identifier toPhysicalSchemaName(final Identifier logicalName, final JdbcEnvironment context) {
        return logicalName;
    }
    
    @Override
    public Identifier toPhysicalTableName(final Identifier logicalName, final JdbcEnvironment context) {
        return logicalName;
    }
    
    @Override
    public Identifier toPhysicalSequenceName(final Identifier logicalName, final JdbcEnvironment context) {
        return logicalName;
    }
    
    @Override
    public Identifier toPhysicalColumnName(final Identifier logicalName, final JdbcEnvironment context) {
        return logicalName;
    }
    
    static {
        INSTANCE = new PhysicalNamingStrategyStandardImpl();
    }
}
