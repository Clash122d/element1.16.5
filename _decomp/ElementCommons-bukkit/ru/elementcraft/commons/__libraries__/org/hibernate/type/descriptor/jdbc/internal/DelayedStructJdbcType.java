// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.EmbeddableAggregateJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.StructJdbcType;

public class DelayedStructJdbcType implements StructJdbcType
{
    private final EmbeddableAggregateJavaType<?> embeddableAggregateJavaType;
    private final String structName;
    
    public DelayedStructJdbcType(final EmbeddableAggregateJavaType<?> embeddableAggregateJavaType, final String structName) {
        this.embeddableAggregateJavaType = embeddableAggregateJavaType;
        this.structName = structName;
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 2002;
    }
    
    @Override
    public String getStructTypeName() {
        return this.structName;
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer precision, final Integer scale, final TypeConfiguration typeConfiguration) {
        return (JavaType<T>)this.embeddableAggregateJavaType;
    }
    
    @Override
    public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
        return this.embeddableAggregateJavaType.getJavaTypeClass();
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaTypeDescriptor) {
        return null;
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaTypeDescriptor) {
        return null;
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaTypeDescriptor) {
        return null;
    }
    
    @Override
    public EmbeddableMappingType getEmbeddableMappingType() {
        return null;
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Object createJdbcValue(final Object domainValue, final WrapperOptions options) throws SQLException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Object[] extractJdbcValues(final Object rawJdbcValue, final WrapperOptions options) throws SQLException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public String getFriendlyName() {
        return "STRUCT";
    }
    
    @Override
    public String toString() {
        return "UnresolvedStructTypeDescriptor";
    }
    
    @Override
    public boolean equals(final Object o) {
        return o != null && this.getClass() == o.getClass() && this.structName.equals(((DelayedStructJdbcType)o).structName);
    }
    
    @Override
    public int hashCode() {
        return this.structName.hashCode();
    }
}
