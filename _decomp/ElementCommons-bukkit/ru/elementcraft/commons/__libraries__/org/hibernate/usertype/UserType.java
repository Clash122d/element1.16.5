// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.io.Serializable;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.ResultSet;

public interface UserType<J>
{
    int getSqlType();
    
    Class<J> returnedClass();
    
    boolean equals(final J p0, final J p1);
    
    int hashCode(final J p0);
    
    J nullSafeGet(final ResultSet p0, final int p1, final SharedSessionContractImplementor p2, @Deprecated final Object p3) throws SQLException;
    
    void nullSafeSet(final PreparedStatement p0, final J p1, final int p2, final SharedSessionContractImplementor p3) throws SQLException;
    
    J deepCopy(final J p0);
    
    boolean isMutable();
    
    Serializable disassemble(final J p0);
    
    J assemble(final Serializable p0, final Object p1);
    
    default J replace(final J detached, final J managed, final Object owner) {
        return this.deepCopy(detached);
    }
    
    default long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return 255L;
    }
    
    default int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return 19;
    }
    
    default int getDefaultSqlScale(final Dialect dialect, final JdbcType jdbcType) {
        return 2;
    }
    
    @Incubating
    default JdbcType getJdbcType(final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getJdbcTypeRegistry().getDescriptor(this.getSqlType());
    }
    
    @Incubating
    default BasicValueConverter<J, Object> getValueConverter() {
        return null;
    }
}
