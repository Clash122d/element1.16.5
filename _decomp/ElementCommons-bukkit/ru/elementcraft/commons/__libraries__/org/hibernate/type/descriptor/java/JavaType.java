// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.CharSequenceHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.compare.ComparableComparator;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.lang.reflect.Type;
import java.io.Serializable;

public interface JavaType<T> extends Serializable
{
    default Type getJavaType() {
        return this.getJavaTypeClass();
    }
    
    default Class<T> getJavaTypeClass() {
        return ReflectHelper.getClass(this.getJavaType());
    }
    
    default String getTypeName() {
        return this.getJavaType().getTypeName();
    }
    
    default boolean isInstance(final Object value) {
        return this.getJavaTypeClass().isInstance(value);
    }
    
    default MutabilityPlan<T> getMutabilityPlan() {
        return (MutabilityPlan<T>)ImmutableMutabilityPlan.instance();
    }
    
    default T getReplacement(final T original, final T target, final SharedSessionContractImplementor session) {
        if (!this.getMutabilityPlan().isMutable() || (target != null && this.areEqual(original, target))) {
            return original;
        }
        return this.getMutabilityPlan().deepCopy(original);
    }
    
    default T getDefaultValue() {
        return null;
    }
    
    JdbcType getRecommendedJdbcType(final JdbcTypeIndicators p0);
    
    default long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return 255L;
    }
    
    default long getLongSqlLength() {
        return 32600L;
    }
    
    default int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return 19;
    }
    
    default int getDefaultSqlScale(final Dialect dialect, final JdbcType jdbcType) {
        return 2;
    }
    
    default Comparator<T> getComparator() {
        return Comparable.class.isAssignableFrom(this.getJavaTypeClass()) ? ComparableComparator.INSTANCE : null;
    }
    
    default int extractHashCode(final T value) {
        if (value == null) {
            throw new IllegalArgumentException("Value to extract hashCode from cannot be null");
        }
        return value.hashCode();
    }
    
    default boolean areEqual(final T one, final T another) {
        return Objects.deepEquals(one, another);
    }
    
    default boolean useObjectEqualsHashCode() {
        return false;
    }
    
    default String extractLoggableRepresentation(final T value) {
        return (value == null) ? "null" : this.toString(value);
    }
    
    default String toString(final T value) {
        return value.toString();
    }
    
    T fromString(final CharSequence p0);
    
    default void appendEncodedString(final SqlAppender sb, final T value) {
        sb.append(this.toString(value));
    }
    
    default T fromEncodedString(final CharSequence charSequence, final int start, final int end) {
        return this.fromString(CharSequenceHelper.subSequence(charSequence, start, end));
    }
    
     <X> X unwrap(final T p0, final Class<X> p1, final WrapperOptions p2);
    
     <X> T wrap(final X p0, final WrapperOptions p1);
    
    default boolean isWider(final JavaType<?> javaType) {
        return false;
    }
    
    default <X> T coerce(final X value, final CoercionContext coercionContext) {
        return (T)value;
    }
    
    @Deprecated(since = "6.1")
    default JavaType<T> createJavaType(final ParameterizedType parameterizedType) {
        return this;
    }
    
    @Incubating
    default JavaType<T> createJavaType(final ParameterizedType parameterizedType, final TypeConfiguration typeConfiguration) {
        return this.createJavaType(parameterizedType);
    }
    
    default boolean isTemporalType() {
        return false;
    }
    
    @Incubating
    default String getCheckCondition(final String columnName, final JdbcType jdbcType, final BasicValueConverter<?, ?> converter, final Dialect dialect) {
        return null;
    }
    
    @FunctionalInterface
    public interface CoercionContext
    {
        TypeConfiguration getTypeConfiguration();
    }
}
