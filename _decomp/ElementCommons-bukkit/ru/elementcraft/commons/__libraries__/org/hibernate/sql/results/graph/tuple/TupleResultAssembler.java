// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.ResultsLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public class TupleResultAssembler<J> implements DomainResultAssembler<J>
{
    private final int[] valuesArrayPositions;
    private final JavaType<J> assembledJavaType;
    
    public TupleResultAssembler(final int[] valuesArrayPositions, final JavaType<J> assembledJavaType) {
        this.valuesArrayPositions = valuesArrayPositions;
        this.assembledJavaType = assembledJavaType;
    }
    
    public int[] getValuesArrayPositions() {
        return this.valuesArrayPositions;
    }
    
    public Object[] extractRawValue(final RowProcessingState rowProcessingState) {
        final Object[] values = new Object[this.valuesArrayPositions.length];
        for (int i = 0; i < this.valuesArrayPositions.length; ++i) {
            values[i] = rowProcessingState.getJdbcValue(this.valuesArrayPositions[i]);
        }
        return values;
    }
    
    @Override
    public J assemble(final RowProcessingState rowProcessingState) {
        final Object[] jdbcValues = this.extractRawValue(rowProcessingState);
        if (ResultsLogger.RESULTS_MESSAGE_LOGGER.isDebugEnabled()) {
            for (int i = 0; i < this.valuesArrayPositions.length; ++i) {
                ResultsLogger.RESULTS_MESSAGE_LOGGER.debugf("Extracted JDBC value [%d] - [%s]", this.valuesArrayPositions[i], jdbcValues[i]);
            }
        }
        return (J)jdbcValues;
    }
    
    @Override
    public JavaType<J> getAssembledJavaType() {
        return this.assembledJavaType;
    }
}
