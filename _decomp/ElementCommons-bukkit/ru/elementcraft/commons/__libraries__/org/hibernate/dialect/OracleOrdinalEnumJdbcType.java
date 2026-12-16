// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.NamedAuxiliaryDatabaseObject;
import java.util.Collections;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal.EnumHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class OracleOrdinalEnumJdbcType extends OracleEnumJdbcType
{
    public static final OracleOrdinalEnumJdbcType INSTANCE;
    
    @Override
    public int getJdbcTypeCode() {
        return 4;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 6003;
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBindNull(final PreparedStatement st, final int index, final WrapperOptions options) throws SQLException {
                st.setNull(index, OracleOrdinalEnumJdbcType.this.getJdbcTypeCode());
            }
            
            @Override
            protected void doBindNull(final CallableStatement st, final String name, final WrapperOptions options) throws SQLException {
                st.setNull(name, OracleOrdinalEnumJdbcType.this.getJdbcTypeCode());
            }
            
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setInt(index, ((Enum)value).ordinal() + 1);
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setInt(name, ((Enum)value).ordinal() + 1);
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                final int value = rs.getInt(paramIndex);
                if (rs.wasNull()) {
                    return this.getJavaType().wrap((Object)null, options);
                }
                return this.getJavaType().wrap(value - 1, options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.getJavaType().wrap(statement.getInt(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.getJavaType().wrap(statement.getInt(name), options);
            }
        };
    }
    
    @Override
    public void addAuxiliaryDatabaseObjects(final JavaType<?> javaType, final Size columnSize, final Database database, final JdbcTypeIndicators context) {
        this.addAuxiliaryDatabaseObjects(javaType, database, false);
    }
    
    @Override
    public void addAuxiliaryDatabaseObjects(final JavaType<?> javaType, final Size columnSize, final Database database, final TypeConfiguration typeConfiguration) {
        this.addAuxiliaryDatabaseObjects(javaType, database, false);
    }
    
    private void addAuxiliaryDatabaseObjects(final JavaType<?> javaType, final Database database, final boolean sortEnumValues) {
        final Dialect dialect = database.getDialect();
        final Class<? extends Enum<?>> enumClass = (Class<? extends Enum<?>>)javaType.getJavaType();
        final String enumTypeName = enumClass.getSimpleName();
        final String[] enumeratedValues = EnumHelper.getEnumeratedValues(enumClass);
        if (sortEnumValues) {
            Arrays.sort(enumeratedValues);
        }
        final String[] create = dialect.getCreateEnumTypeCommand(javaType.getJavaTypeClass().getSimpleName(), enumeratedValues);
        final String[] drop = dialect.getDropEnumTypeCommand(enumClass);
        if (create != null && create.length > 0) {
            database.addAuxiliaryDatabaseObject(new NamedAuxiliaryDatabaseObject(enumTypeName, database.getDefaultNamespace(), create, drop, Collections.emptySet(), true));
        }
    }
    
    static {
        INSTANCE = new OracleOrdinalEnumJdbcType();
    }
}
