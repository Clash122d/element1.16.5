// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class PostgreSQLOrdinalEnumJdbcType extends PostgreSQLEnumJdbcType
{
    public static final PostgreSQLOrdinalEnumJdbcType INSTANCE;
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 6003;
    }
    
    @Override
    public void addAuxiliaryDatabaseObjects(final JavaType<?> javaType, final Size columnSize, final Database database, final JdbcTypeIndicators context) {
        this.addAuxiliaryDatabaseObjects(javaType, database, false);
    }
    
    @Override
    public void addAuxiliaryDatabaseObjects(final JavaType<?> javaType, final Size columnSize, final Database database, final TypeConfiguration typeConfiguration) {
        this.addAuxiliaryDatabaseObjects(javaType, database, false);
    }
    
    static {
        INSTANCE = new PostgreSQLOrdinalEnumJdbcType();
    }
}
