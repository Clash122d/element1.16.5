// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface AggregateEmbeddableResultGraphNode extends EmbeddableResultGraphNode
{
    int[] getAggregateValuesArrayPositions();
    
    default int[] determineAggregateValuesArrayPositions(final FetchParent parent, final SqlSelection structSelection) {
        if (parent instanceof AggregateEmbeddableResultGraphNode) {
            final int[] parentAggregateValuesArrayPositions = ((AggregateEmbeddableResultGraphNode)parent).getAggregateValuesArrayPositions();
            final int[] aggregateValuesArrayPositions = new int[parentAggregateValuesArrayPositions.length + 1];
            System.arraycopy(parentAggregateValuesArrayPositions, 0, aggregateValuesArrayPositions, 0, parentAggregateValuesArrayPositions.length);
            aggregateValuesArrayPositions[aggregateValuesArrayPositions.length - 1] = structSelection.getValuesArrayPosition();
            return aggregateValuesArrayPositions;
        }
        if (parent instanceof Fetch && parent instanceof EmbeddableResultGraphNode) {
            return determineAggregateValuesArrayPositions(((Fetch)parent).getFetchParent(), structSelection);
        }
        return new int[] { structSelection.getValuesArrayPosition() };
    }
}
