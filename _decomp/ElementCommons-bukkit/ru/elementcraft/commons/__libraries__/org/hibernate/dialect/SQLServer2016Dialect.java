// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

@Deprecated
public class SQLServer2016Dialect extends SQLServerDialect
{
    public SQLServer2016Dialect() {
        super(DatabaseVersion.make(13));
    }
    
    @Override
    public boolean supportsIfExistsBeforeTableName() {
        return true;
    }
    
    @Override
    public boolean supportsIfExistsBeforeConstraintName() {
        return true;
    }
    
    @Override
    public String[] getDropSchemaCommand(final String schemaName) {
        return new String[] { "drop schema if exists " + schemaName };
    }
}
