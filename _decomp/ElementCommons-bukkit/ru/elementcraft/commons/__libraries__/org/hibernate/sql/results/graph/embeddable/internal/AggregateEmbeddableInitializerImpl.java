// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.AggregateEmbeddableResultGraphNode;

public class AggregateEmbeddableInitializerImpl extends EmbeddableInitializerImpl
{
    private final int[] aggregateValuesArrayPositions;
    
    public AggregateEmbeddableInitializerImpl(final AggregateEmbeddableResultGraphNode resultDescriptor, final BasicFetch<?> discriminatorFetch, final InitializerParent<?> parent, final AssemblerCreationState creationState, final boolean isResultInitializer) {
        super(resultDescriptor, discriminatorFetch, parent, creationState, isResultInitializer);
        this.aggregateValuesArrayPositions = resultDescriptor.getAggregateValuesArrayPositions();
    }
    
    @Override
    public void startLoading(final RowProcessingState rowProcessingState) {
        super.startLoading(NestedRowProcessingState.wrap(this, rowProcessingState));
    }
    
    public int[] getAggregateValuesArrayPositions() {
        return this.aggregateValuesArrayPositions;
    }
    
    public Object[] getJdbcValues(final RowProcessingState processingState) {
        final int[] aggregateValuesArrayPositions = this.getAggregateValuesArrayPositions();
        Object[] jdbcValue = (Object[])processingState.getJdbcValue(aggregateValuesArrayPositions[0]);
        for (int i = 1; i < aggregateValuesArrayPositions.length && jdbcValue != null; jdbcValue = (Object[])jdbcValue[aggregateValuesArrayPositions[i]], ++i) {}
        return jdbcValue;
    }
}
