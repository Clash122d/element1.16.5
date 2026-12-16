// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public class BasicResultAssembler<J> implements DomainResultAssembler<J>
{
    protected final int valuesArrayPosition;
    protected final JavaType<J> assembledJavaType;
    private final BasicValueConverter<J, ?> valueConverter;
    private final boolean unwrapRowProcessingState;
    
    public static <X> BasicResultAssembler<X> from(final SqlSelection selection, final JavaType<X> javaType) {
        return new BasicResultAssembler<X>(selection.getValuesArrayPosition(), javaType);
    }
    
    public BasicResultAssembler(final int valuesArrayPosition, final JavaType<J> assembledJavaType) {
        this(valuesArrayPosition, assembledJavaType, null, false);
    }
    
    public BasicResultAssembler(final int valuesArrayPosition, final JavaType<J> assembledJavaType, final BasicValueConverter<J, ?> valueConverter, final boolean unwrapRowProcessingState) {
        this.valuesArrayPosition = valuesArrayPosition;
        this.assembledJavaType = assembledJavaType;
        this.valueConverter = valueConverter;
        this.unwrapRowProcessingState = unwrapRowProcessingState;
    }
    
    public Object extractRawValue(RowProcessingState rowProcessingState) {
        if (this.unwrapRowProcessingState) {
            rowProcessingState = rowProcessingState.unwrap();
        }
        return rowProcessingState.getJdbcValue(this.valuesArrayPosition);
    }
    
    @Override
    public J assemble(final RowProcessingState rowProcessingState) {
        final Object jdbcValue = this.extractRawValue(rowProcessingState);
        if (this.valueConverter == null) {
            return (J)jdbcValue;
        }
        if (jdbcValue != null && !this.valueConverter.getRelationalJavaType().getJavaTypeClass().isInstance(jdbcValue)) {
            throw new HibernateException(String.format(Locale.ROOT, "Expecting raw JDBC value of type `%s`, but found `%s` : [%s]", this.valueConverter.getRelationalJavaType().getTypeName(), jdbcValue.getClass().getName(), jdbcValue));
        }
        return this.valueConverter.toDomainValue(jdbcValue);
    }
    
    @Override
    public void resolveState(final RowProcessingState rowProcessingState) {
        this.extractRawValue(rowProcessingState);
    }
    
    @Override
    public JavaType<J> getAssembledJavaType() {
        if (this.valueConverter != null) {
            return this.valueConverter.getDomainJavaType();
        }
        return this.assembledJavaType;
    }
    
    @Internal
    public BasicValueConverter<J, ?> getValueConverter() {
        return this.valueConverter;
    }
}
