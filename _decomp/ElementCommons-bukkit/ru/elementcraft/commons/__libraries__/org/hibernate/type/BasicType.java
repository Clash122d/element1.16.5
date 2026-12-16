// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;

public interface BasicType<T> extends Type, BasicDomainType<T>, MappingType, BasicValuedMapping, JdbcMapping
{
    String[] getRegistrationKeys();
    
    default MappingType getMappedType() {
        return this;
    }
    
    default JavaType<T> getJavaTypeDescriptor() {
        return this.getMappedJavaType();
    }
    
    default JavaType<T> getExpressibleJavaType() {
        return this.getJavaTypeDescriptor();
    }
    
    default int forEachJdbcType(final IndexedConsumer<JdbcMapping> action) {
        action.accept(0, this);
        return 1;
    }
    
    default JdbcMapping getJdbcMapping() {
        return this;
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
    
    default JavaType<T> getMappedJavaType() {
        return this.getJavaTypeDescriptor();
    }
    
    @Incubating
    default BasicValueConverter<T, ?> getValueConverter() {
        return null;
    }
    
    default ValueExtractor<T> getJdbcValueExtractor() {
        return this.getJdbcType().getExtractor(this.getMappedJavaType());
    }
    
    default ValueBinder<T> getJdbcValueBinder() {
        return this.getJdbcType().getBinder(this.getMappedJavaType());
    }
    
    default JdbcLiteralFormatter<T> getJdbcLiteralFormatter() {
        return this.getJdbcType().getJdbcLiteralFormatter(this.getMappedJavaType());
    }
    
    default int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.getJdbcMapping());
        return this.getJdbcTypeCount();
    }
    
    default Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return value;
    }
    
    default <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        valuesConsumer.consume(offset, x, y, value, this.getJdbcMapping());
        return this.getJdbcTypeCount();
    }
    
    @Incubating
    default String getCheckCondition(final String columnName, final Dialect dialect) {
        String checkCondition = this.getJdbcType().getCheckCondition(columnName, this.getMappedJavaType(), this.getValueConverter(), dialect);
        if (checkCondition == null) {
            checkCondition = this.getMappedJavaType().getCheckCondition(columnName, this.getJdbcType(), this.getValueConverter(), dialect);
        }
        return checkCondition;
    }
    
    default int compare(final Object x, final Object y, final SessionFactoryImplementor sessionFactory) {
        return this.compare(x, y);
    }
}
