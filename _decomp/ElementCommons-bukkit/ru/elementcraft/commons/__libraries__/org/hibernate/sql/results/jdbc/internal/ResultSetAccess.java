// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import java.sql.ResultSetMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;

public interface ResultSetAccess extends JdbcValuesMetadata
{
    ResultSet getResultSet();
    
    SessionFactoryImplementor getFactory();
    
    void release();
    
    default int getResultCountEstimate() {
        return -1;
    }
    
    default int getColumnCount() {
        try {
            return this.getResultSet().getMetaData().getColumnCount();
        }
        catch (final SQLException e) {
            throw this.getFactory().getJdbcServices().getJdbcEnvironment().getSqlExceptionHelper().convert(e, "Unable to access ResultSet column count");
        }
    }
    
    default int resolveColumnPosition(final String columnName) {
        try {
            return this.getResultSet().findColumn(columnName);
        }
        catch (final SQLException e) {
            throw this.getFactory().getJdbcServices().getJdbcEnvironment().getSqlExceptionHelper().convert(e, "Unable to find column position by name");
        }
    }
    
    default String resolveColumnName(final int position) {
        try {
            return this.getFactory().getJdbcServices().getJdbcEnvironment().getDialect().getColumnAliasExtractor().extractColumnAlias(this.getResultSet().getMetaData(), position);
        }
        catch (final SQLException e) {
            throw this.getFactory().getJdbcServices().getJdbcEnvironment().getSqlExceptionHelper().convert(e, "Unable to find column name by position");
        }
    }
    
    default <J> BasicType<J> resolveType(final int position, final JavaType<J> explicitJavaType, final TypeConfiguration typeConfiguration) {
        final JdbcServices jdbcServices = this.getFactory().getJdbcServices();
        try {
            final ResultSetMetaData metaData = this.getResultSet().getMetaData();
            final String columnTypeName = metaData.getColumnTypeName(position);
            final int columnType = metaData.getColumnType(position);
            final int scale = metaData.getScale(position);
            final int precision = metaData.getPrecision(position);
            final int displaySize = metaData.getColumnDisplaySize(position);
            final Dialect dialect = jdbcServices.getDialect();
            final int length = dialect.resolveSqlTypeLength(columnTypeName, columnType, precision, scale, displaySize);
            final JdbcType resolvedJdbcType = dialect.resolveSqlTypeDescriptor(columnTypeName, columnType, length, scale, typeConfiguration.getJdbcTypeRegistry());
            JavaType<J> javaType;
            JdbcType jdbcType;
            if (explicitJavaType != null) {
                javaType = explicitJavaType;
                jdbcType = explicitJavaType.getRecommendedJdbcType(new JdbcTypeIndicators() {
                    @Override
                    public TypeConfiguration getTypeConfiguration() {
                        return typeConfiguration;
                    }
                    
                    @Override
                    public long getColumnLength() {
                        return length;
                    }
                    
                    @Override
                    public int getColumnPrecision() {
                        return precision;
                    }
                    
                    @Override
                    public int getColumnScale() {
                        return scale;
                    }
                    
                    @Override
                    public EnumType getEnumeratedType() {
                        return resolvedJdbcType.isNumber() ? EnumType.ORDINAL : EnumType.STRING;
                    }
                    
                    @Override
                    public Dialect getDialect() {
                        return ResultSetAccess.this.getFactory().getJdbcServices().getDialect();
                    }
                });
            }
            else {
                jdbcType = resolvedJdbcType;
                javaType = jdbcType.getJdbcRecommendedJavaTypeMapping(length, scale, typeConfiguration);
            }
            return typeConfiguration.getBasicTypeRegistry().resolve(javaType, jdbcType);
        }
        catch (final SQLException e) {
            throw jdbcServices.getSqlExceptionHelper().convert(e, "Unable to determine JDBC type code for ResultSet position " + position);
        }
    }
}
