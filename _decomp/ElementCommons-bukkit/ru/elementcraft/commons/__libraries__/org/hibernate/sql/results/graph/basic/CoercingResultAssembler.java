// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class CoercingResultAssembler<J> extends BasicResultAssembler<J>
{
    public CoercingResultAssembler(final int valuesArrayPosition, final JavaType<J> assembledJavaType, final BasicValueConverter<J, ?> valueConverter, final boolean nestedInAggregateComponent) {
        super(valuesArrayPosition, assembledJavaType, valueConverter, nestedInAggregateComponent);
    }
    
    @Override
    public Object extractRawValue(final RowProcessingState rowProcessingState) {
        return this.assembledJavaType.coerce(super.extractRawValue(rowProcessingState), rowProcessingState.getSession());
    }
}
