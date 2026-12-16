// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlTypedMapping;

public class SqlTypedMappingJdbcParameter extends AbstractJdbcParameter
{
    private final SqlTypedMapping sqlTypedMapping;
    
    public SqlTypedMappingJdbcParameter(final SqlTypedMapping sqlTypedMapping) {
        super(sqlTypedMapping.getJdbcMapping());
        this.sqlTypedMapping = sqlTypedMapping;
    }
    
    public SqlTypedMapping getSqlTypedMapping() {
        return this.sqlTypedMapping;
    }
}
