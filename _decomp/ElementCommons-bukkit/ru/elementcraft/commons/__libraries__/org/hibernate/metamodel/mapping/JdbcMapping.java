// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public interface JdbcMapping extends MappingType, JdbcMappingContainer
{
    JavaType getJavaTypeDescriptor();
    
    JdbcType getJdbcType();
    
    ValueExtractor<?> getJdbcValueExtractor();
    
    ValueBinder getJdbcValueBinder();
    
    default CastType getCastType() {
        return this.getJdbcType().getCastType();
    }
    
    @Incubating
    default JdbcLiteralFormatter getJdbcLiteralFormatter() {
        return this.getJdbcType().getJdbcLiteralFormatter(this.getMappedJavaType());
    }
    
    default JavaType<?> getMappedJavaType() {
        return this.getJavaTypeDescriptor();
    }
    
    @Incubating
    default JavaType<?> getJdbcJavaType() {
        return this.getJavaTypeDescriptor();
    }
    
    @Incubating
    default BasicValueConverter getValueConverter() {
        return null;
    }
    
    default Object convertToRelationalValue(final Object value) {
        final BasicValueConverter valueConverter = this.getValueConverter();
        return (valueConverter == null) ? value : valueConverter.toRelationalValue(value);
    }
    
    default Object convertToDomainValue(final Object value) {
        final BasicValueConverter valueConverter = this.getValueConverter();
        return (valueConverter == null) ? value : valueConverter.toDomainValue(value);
    }
    
    default int getJdbcTypeCount() {
        return 1;
    }
    
    default JdbcMapping getJdbcMapping(final int index) {
        if (index != 0) {
            throw new IndexOutOfBoundsException(index);
        }
        return this;
    }
    
    default JdbcMapping getSingleJdbcMapping() {
        return this;
    }
    
    default int forEachJdbcType(final IndexedConsumer<JdbcMapping> action) {
        action.accept(0, this);
        return 1;
    }
    
    default int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(0, this);
        return 1;
    }
}
