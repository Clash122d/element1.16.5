// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.JdbcTypeNameMapper;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.JdbcExtractingLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;

public abstract class BasicExtractor<J> implements ValueExtractor<J>, Serializable
{
    private final JavaType<J> javaType;
    private final JdbcType jdbcType;
    
    public BasicExtractor(final JavaType<J> javaType, final JdbcType jdbcType) {
        this.javaType = javaType;
        this.jdbcType = jdbcType;
    }
    
    public JavaType<J> getJavaType() {
        return this.javaType;
    }
    
    public JdbcType getJdbcType() {
        return this.jdbcType;
    }
    
    @Override
    public J extract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
        final J value = this.doExtract(rs, paramIndex, options);
        if (value == null || rs.wasNull()) {
            if (JdbcExtractingLogging.LOGGER.isTraceEnabled()) {
                JdbcExtractingLogging.logNullExtracted(paramIndex, this.getJdbcType().getDefaultSqlTypeCode());
            }
            return null;
        }
        if (JdbcExtractingLogging.LOGGER.isTraceEnabled()) {
            JdbcExtractingLogging.logExtracted(paramIndex, this.getJdbcType().getDefaultSqlTypeCode(), this.getJavaType().extractLoggableRepresentation(value));
        }
        return value;
    }
    
    protected abstract J doExtract(final ResultSet p0, final int p1, final WrapperOptions p2) throws SQLException;
    
    @Override
    public J extract(final CallableStatement statement, final int paramIndex, final WrapperOptions options) throws SQLException {
        final J value = this.doExtract(statement, paramIndex, options);
        if (value == null || statement.wasNull()) {
            if (JdbcExtractingLogging.LOGGER.isTraceEnabled()) {
                JdbcExtractingLogging.LOGGER.tracef("extracted procedure output  parameter ([%s] : [%s]) - [null]", paramIndex, JdbcTypeNameMapper.getTypeName(this.getJdbcType().getDefaultSqlTypeCode()));
            }
            return null;
        }
        if (JdbcExtractingLogging.LOGGER.isTraceEnabled()) {
            JdbcExtractingLogging.LOGGER.tracef("extracted procedure output  parameter ([%s] : [%s]) - [%s]", paramIndex, JdbcTypeNameMapper.getTypeName(this.getJdbcType().getDefaultSqlTypeCode()), this.getJavaType().extractLoggableRepresentation(value));
        }
        return value;
    }
    
    protected abstract J doExtract(final CallableStatement p0, final int p1, final WrapperOptions p2) throws SQLException;
    
    @Override
    public J extract(final CallableStatement statement, final String paramName, final WrapperOptions options) throws SQLException {
        final J value = this.doExtract(statement, paramName, options);
        if (value == null || statement.wasNull()) {
            if (JdbcExtractingLogging.LOGGER.isTraceEnabled()) {
                JdbcExtractingLogging.LOGGER.tracef("extracted named procedure output  parameter ([%s] : [%s]) - [null]", paramName, JdbcTypeNameMapper.getTypeName(this.getJdbcType().getDefaultSqlTypeCode()));
            }
            return null;
        }
        if (JdbcExtractingLogging.LOGGER.isTraceEnabled()) {
            JdbcExtractingLogging.LOGGER.tracef("extracted named procedure output  parameter ([%s] : [%s]) - [%s]", paramName, JdbcTypeNameMapper.getTypeName(this.getJdbcType().getDefaultSqlTypeCode()), this.getJavaType().extractLoggableRepresentation(value));
        }
        return value;
    }
    
    protected abstract J doExtract(final CallableStatement p0, final String p1, final WrapperOptions p2) throws SQLException;
}
