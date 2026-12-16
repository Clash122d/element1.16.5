// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.lang.invoke.SerializedLambda;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import java.sql.SQLException;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SqlTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StringBuilderSqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.io.Serializable;

public interface JdbcType extends Serializable
{
    default String getFriendlyName() {
        return Integer.toString(this.getDefaultSqlTypeCode());
    }
    
    int getJdbcTypeCode();
    
    default int getDefaultSqlTypeCode() {
        return this.getJdbcTypeCode();
    }
    
    default int getDdlTypeCode() {
        return this.getDefaultSqlTypeCode();
    }
    
    default <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer precision, final Integer scale, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getJavaTypeRegistry().getDescriptor(JdbcTypeJavaClassMappings.INSTANCE.determineJavaClassForJdbcTypeCode(this.getDefaultSqlTypeCode()));
    }
    
    default <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return (appender, value, dialect, wrapperOptions) -> appender.appendSql(value.toString());
    }
    
     <X> ValueBinder<X> getBinder(final JavaType<X> p0);
    
     <X> ValueExtractor<X> getExtractor(final JavaType<X> p0);
    
    @Incubating
    default Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
        return null;
    }
    
    default String getCheckCondition(final String columnName, final JavaType<?> javaType, final BasicValueConverter<?, ?> converter, final Dialect dialect) {
        return null;
    }
    
    @Incubating
    default Expression wrapTopLevelSelectionExpression(final Expression expression) {
        return expression;
    }
    
    @Incubating
    default String wrapWriteExpression(final String writeExpression, final Dialect dialect) {
        final StringBuilder sb = new StringBuilder(writeExpression.length());
        this.appendWriteExpression(writeExpression, new StringBuilderSqlAppender(sb), dialect);
        return sb.toString();
    }
    
    @Incubating
    default void appendWriteExpression(final String writeExpression, final SqlAppender appender, final Dialect dialect) {
        appender.append(writeExpression);
    }
    
    default boolean isInteger() {
        final int typeCode = this.getDdlTypeCode();
        return SqlTypes.isIntegral(typeCode) || typeCode == -7;
    }
    
    default boolean isFloat() {
        return SqlTypes.isFloatOrRealOrDouble(this.getDdlTypeCode());
    }
    
    default boolean isDecimal() {
        return SqlTypes.isNumericOrDecimal(this.getDdlTypeCode());
    }
    
    default boolean isNumber() {
        return SqlTypes.isNumericType(this.getDdlTypeCode());
    }
    
    default boolean isBinary() {
        return SqlTypes.isBinaryType(this.getDdlTypeCode());
    }
    
    default boolean isString() {
        return SqlTypes.isCharacterOrClobType(this.getDdlTypeCode());
    }
    
    default boolean isStringLike() {
        final int ddlTypeCode = this.getDdlTypeCode();
        return SqlTypes.isCharacterOrClobType(ddlTypeCode) || SqlTypes.isEnumType(ddlTypeCode);
    }
    
    default boolean isTemporal() {
        return SqlTypes.isTemporalType(this.getDdlTypeCode());
    }
    
    default boolean isLob() {
        return isLob(this.getDdlTypeCode());
    }
    
    default boolean isLob(final int jdbcTypeCode) {
        switch (jdbcTypeCode) {
            case 2004:
            case 2005:
            case 2011: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    default boolean isLobOrLong() {
        return isLobOrLong(this.getDdlTypeCode());
    }
    
    default boolean isLobOrLong(final int jdbcTypeCode) {
        switch (jdbcTypeCode) {
            case 2004:
            case 2005:
            case 2011:
            case 4001:
            case 4002:
            case 4003: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    default boolean isNationalized() {
        return isNationalized(this.getDdlTypeCode());
    }
    
    default boolean isNationalized(final int jdbcTypeCode) {
        switch (jdbcTypeCode) {
            case -16:
            case -15:
            case -9:
            case 2011:
            case 4002: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    default boolean isInterval() {
        return SqlTypes.isIntervalType(this.getDdlTypeCode());
    }
    
    default boolean isDuration() {
        final int ddlTypeCode = this.getDefaultSqlTypeCode();
        return SqlTypes.isDurationType(ddlTypeCode) || SqlTypes.isIntervalType(ddlTypeCode);
    }
    
    default boolean isArray() {
        return isArray(this.getDdlTypeCode());
    }
    
    default boolean isArray(final int jdbcTypeCode) {
        switch (jdbcTypeCode) {
            case 2003:
            case 3016:
            case 3018:
            case 3019: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    default CastType getCastType() {
        return getCastType(this.getDdlTypeCode());
    }
    
    default CastType getCastType(final int typeCode) {
        switch (typeCode) {
            case -6:
            case 4:
            case 5: {
                return CastType.INTEGER;
            }
            case -5: {
                return CastType.LONG;
            }
            case 6:
            case 7: {
                return CastType.FLOAT;
            }
            case 8: {
                return CastType.DOUBLE;
            }
            case -16:
            case -15:
            case -9:
            case -1:
            case 1:
            case 12: {
                return CastType.STRING;
            }
            case 2005: {
                return CastType.CLOB;
            }
            case 16: {
                return CastType.BOOLEAN;
            }
            case 2:
            case 3: {
                return CastType.FIXED;
            }
            case 91: {
                return CastType.DATE;
            }
            case 92:
            case 2013:
            case 3007: {
                return CastType.TIME;
            }
            case 93: {
                return CastType.TIMESTAMP;
            }
            case 2014: {
                return CastType.OFFSET_TIMESTAMP;
            }
            case 0: {
                return CastType.NULL;
            }
            default: {
                return CastType.OTHER;
            }
        }
    }
    
    default void registerOutParameter(final CallableStatement callableStatement, final String name) throws SQLException {
        callableStatement.registerOutParameter(name, this.getJdbcTypeCode());
    }
    
    default void registerOutParameter(final CallableStatement callableStatement, final int index) throws SQLException {
        callableStatement.registerOutParameter(index, this.getJdbcTypeCode());
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default void addAuxiliaryDatabaseObjects(final JavaType<?> javaType, final Size columnSize, final Database database, final TypeConfiguration typeConfiguration) {
    }
    
    @Incubating
    default void addAuxiliaryDatabaseObjects(final JavaType<?> javaType, final Size columnSize, final Database database, final JdbcTypeIndicators context) {
        this.addAuxiliaryDatabaseObjects(javaType, columnSize, database, context.getTypeConfiguration());
    }
    
    @Incubating
    default String getExtraCreateTableInfo(final JavaType<?> javaType, final String columnName, final String tableName, final Database database) {
        return "";
    }
    
    @Incubating
    default boolean isComparable() {
        final int code = this.getDefaultSqlTypeCode();
        return SqlTypes.isCharacterType(code) || SqlTypes.isTemporalType(code) || SqlTypes.isNumericType(code) || SqlTypes.isEnumType(code) || this.isBoolean() || code == 3000;
    }
    
    @Incubating
    default boolean hasDatePart() {
        return SqlTypes.hasDatePart(this.getDefaultSqlTypeCode());
    }
    
    @Incubating
    default boolean hasTimePart() {
        return SqlTypes.hasTimePart(this.getDefaultSqlTypeCode());
    }
    
    @Incubating
    default boolean isStringLikeExcludingClob() {
        final int code = this.getDefaultSqlTypeCode();
        return SqlTypes.isCharacterType(code) || SqlTypes.isEnumType(code);
    }
    
    @Incubating
    default boolean isSpatial() {
        return SqlTypes.isSpatialType(this.getDefaultSqlTypeCode());
    }
    
    @Incubating
    default boolean isBoolean() {
        return this.getDefaultSqlTypeCode() == 16;
    }
    
    @Incubating
    default boolean isSmallInteger() {
        return SqlTypes.isSmallOrTinyInt(this.getDefaultSqlTypeCode());
    }
}
