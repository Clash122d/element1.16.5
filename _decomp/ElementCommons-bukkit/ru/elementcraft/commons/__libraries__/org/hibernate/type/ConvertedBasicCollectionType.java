// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.BasicCollectionJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import java.util.Collection;

public class ConvertedBasicCollectionType<C extends Collection<E>, E> extends BasicCollectionType<C, E>
{
    private final BasicValueConverter<C, ?> converter;
    private final ValueExtractor<C> jdbcValueExtractor;
    private final ValueBinder<C> jdbcValueBinder;
    private final JdbcLiteralFormatter<C> jdbcLiteralFormatter;
    
    public ConvertedBasicCollectionType(final BasicType<E> baseDescriptor, final JdbcType arrayJdbcType, final BasicCollectionJavaType<C, E> arrayTypeDescriptor, final BasicValueConverter<C, ?> converter) {
        super(baseDescriptor, arrayJdbcType, arrayTypeDescriptor);
        this.converter = converter;
        this.jdbcValueBinder = arrayJdbcType.getBinder(converter.getRelationalJavaType());
        this.jdbcValueExtractor = arrayJdbcType.getExtractor(converter.getRelationalJavaType());
        this.jdbcLiteralFormatter = arrayJdbcType.getJdbcLiteralFormatter(converter.getRelationalJavaType());
    }
    
    @Override
    public BasicValueConverter<C, ?> getValueConverter() {
        return this.converter;
    }
    
    @Override
    public JavaType<?> getJdbcJavaType() {
        return this.converter.getRelationalJavaType();
    }
    
    @Override
    public ValueExtractor<C> getJdbcValueExtractor() {
        return this.jdbcValueExtractor;
    }
    
    @Override
    public ValueBinder<C> getJdbcValueBinder() {
        return this.jdbcValueBinder;
    }
    
    @Override
    public JdbcLiteralFormatter<C> getJdbcLiteralFormatter() {
        return this.jdbcLiteralFormatter;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (super.equals(o) && o instanceof ConvertedBasicCollectionType && Objects.equals(this.converter, ((ConvertedBasicCollectionType)o).converter));
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.converter.hashCode();
        return result;
    }
}
