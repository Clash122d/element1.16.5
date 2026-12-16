// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;

public class ConvertedBasicArrayType<T, S, E> extends AbstractSingleColumnStandardBasicType<T> implements AdjustableBasicType<T>, BasicPluralType<T, E>
{
    private final BasicType<E> baseDescriptor;
    private final String name;
    private final BasicValueConverter<T, S> converter;
    private final ValueExtractor<T> jdbcValueExtractor;
    private final ValueBinder<T> jdbcValueBinder;
    private final JdbcLiteralFormatter<T> jdbcLiteralFormatter;
    
    public ConvertedBasicArrayType(final BasicType<E> baseDescriptor, final JdbcType arrayJdbcType, final JavaType<T> arrayTypeDescriptor, final BasicValueConverter<T, S> converter) {
        super(arrayJdbcType, arrayTypeDescriptor);
        this.converter = converter;
        this.jdbcValueBinder = arrayJdbcType.getBinder((JavaType<T>)converter.getRelationalJavaType());
        this.jdbcValueExtractor = arrayJdbcType.getExtractor((JavaType<T>)converter.getRelationalJavaType());
        this.jdbcLiteralFormatter = arrayJdbcType.getJdbcLiteralFormatter((JavaType<T>)converter.getRelationalJavaType());
        this.baseDescriptor = baseDescriptor;
        this.name = baseDescriptor.getName() + "[]";
    }
    
    @Override
    public BasicType<E> getElementType() {
        return this.baseDescriptor;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    protected boolean registerUnderJavaType() {
        return true;
    }
    
    @Override
    public <X> BasicType<X> resolveIndicatedType(final JdbcTypeIndicators indicators, final JavaType<X> domainJtd) {
        return (BasicType<X>)this;
    }
    
    @Override
    public BasicValueConverter<T, ?> getValueConverter() {
        return this.converter;
    }
    
    @Override
    public JavaType<?> getJdbcJavaType() {
        return this.converter.getRelationalJavaType();
    }
    
    @Override
    public ValueExtractor<T> getJdbcValueExtractor() {
        return this.jdbcValueExtractor;
    }
    
    @Override
    public ValueBinder<T> getJdbcValueBinder() {
        return this.jdbcValueBinder;
    }
    
    @Override
    public JdbcLiteralFormatter<T> getJdbcLiteralFormatter() {
        return this.jdbcLiteralFormatter;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (super.equals(o) && o instanceof ConvertedBasicArrayType && Objects.equals(this.converter, ((ConvertedBasicArrayType)o).converter));
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.converter.hashCode();
        return result;
    }
}
