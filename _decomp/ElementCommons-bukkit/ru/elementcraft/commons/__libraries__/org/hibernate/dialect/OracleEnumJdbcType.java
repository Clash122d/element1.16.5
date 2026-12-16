// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.lang.invoke.SerializedLambda;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;

public class OracleEnumJdbcType implements JdbcType
{
    public static final OracleEnumJdbcType INSTANCE;
    
    @Override
    public int getJdbcTypeCode() {
        return 12;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 6001;
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return (appender, value, dialect, wrapperOptions) -> appender.appendSql(dialect.getEnumTypeDeclaration((Class<? extends Enum<?>>)javaType.getJavaType()) + "." + ((Enum)value).name());
    }
    
    @Override
    public String getFriendlyName() {
        return "ENUM";
    }
    
    @Override
    public String toString() {
        return "EnumTypeDescriptor";
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBindNull(final PreparedStatement st, final int index, final WrapperOptions options) throws SQLException {
                st.setNull(index, OracleEnumJdbcType.this.getJdbcTypeCode());
            }
            
            @Override
            protected void doBindNull(final CallableStatement st, final String name, final WrapperOptions options) throws SQLException {
                st.setNull(name, OracleEnumJdbcType.this.getJdbcTypeCode());
            }
            
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setString(index, ((Enum)value).name());
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setString(name, ((Enum)value).name());
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return this.getJavaType().wrap(rs.getString(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.getJavaType().wrap(statement.getString(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.getJavaType().wrap(statement.getString(name), options);
            }
        };
    }
    
    @Override
    public void addAuxiliaryDatabaseObjects(final JavaType<?> javaType, final Size columnSize, final Database database, final JdbcTypeIndicators context) {
        this.addAuxiliaryDatabaseObjects(javaType, database, true);
    }
    
    @Override
    public void addAuxiliaryDatabaseObjects(final JavaType<?> javaType, final Size columnSize, final Database database, final TypeConfiguration typeConfiguration) {
        this.addAuxiliaryDatabaseObjects(javaType, database, true);
    }
    
    private void addAuxiliaryDatabaseObjects(final JavaType<?> javaType, final Database database, final boolean sortEnumValues) {
        final Dialect dialect = database.getDialect();
        final Class<? extends Enum<?>> enumClass = (Class<? extends Enum<?>>)javaType.getJavaType();
        final String enumTypeName = enumClass.getSimpleName();
        final String[] enumeratedValues = EnumHelper.getEnumeratedValues(enumClass);
        if (sortEnumValues) {
            Arrays.sort(enumeratedValues);
        }
        final String[] create = this.getCreateEnumTypeCommand(javaType.getJavaTypeClass().getSimpleName(), enumeratedValues);
        final String[] drop = dialect.getDropEnumTypeCommand(enumClass);
        if (create != null && create.length > 0) {
            database.addAuxiliaryDatabaseObject(new NamedAuxiliaryDatabaseObject(enumTypeName, database.getDefaultNamespace(), create, drop, Collections.emptySet(), true));
        }
    }
    
    public String[] getCreateEnumTypeCommand(final String name, final String[] values) {
        final StringBuilder domain = new StringBuilder();
        domain.append("create domain ").append(name).append(" as enum (");
        String separator = "";
        for (final String value : values) {
            domain.append(separator).append(value).append("='").append(value).append("'");
            separator = ", ";
        }
        domain.append(')');
        return new String[] { domain.toString() };
    }
    
    static {
        INSTANCE = new OracleEnumJdbcType();
    }
}
