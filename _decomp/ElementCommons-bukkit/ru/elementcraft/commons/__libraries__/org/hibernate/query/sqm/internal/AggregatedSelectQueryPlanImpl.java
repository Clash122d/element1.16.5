// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.EmptyScrollableResults;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ScrollableResultsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SelectQueryPlan;

public class AggregatedSelectQueryPlanImpl<R> implements SelectQueryPlan<R>
{
    private final SelectQueryPlan<R>[] aggregatedQueryPlans;
    
    public AggregatedSelectQueryPlanImpl(final SelectQueryPlan<R>[] aggregatedQueryPlans) {
        this.aggregatedQueryPlans = aggregatedQueryPlans;
    }
    
    @Override
    public <T> T executeQuery(final DomainQueryExecutionContext executionContext, final ResultsConsumer<T, R> resultsConsumer) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public List<R> performList(final DomainQueryExecutionContext executionContext) {
        final Limit effectiveLimit = executionContext.getQueryOptions().getEffectiveLimit();
        final int maxRowsJpa = effectiveLimit.getMaxRowsJpa();
        if (maxRowsJpa == 0) {
            return Collections.emptyList();
        }
        int elementsToSkip = effectiveLimit.getFirstRowJpa();
        final List<R> overallResults = new ArrayList<R>();
        for (final SelectQueryPlan<R> aggregatedQueryPlan : this.aggregatedQueryPlans) {
            final List<R> list = aggregatedQueryPlan.performList(executionContext);
            final int size = list.size();
            if (size <= elementsToSkip) {
                elementsToSkip -= size;
            }
            else {
                final int availableElements = size - elementsToSkip;
                if (overallResults.size() + availableElements >= maxRowsJpa) {
                    for (int end = elementsToSkip + (maxRowsJpa - overallResults.size()), i = elementsToSkip; i < end; ++i) {
                        overallResults.add(list.get(i));
                    }
                    break;
                }
                if (elementsToSkip > 0) {
                    for (int j = availableElements; j < size; ++j) {
                        overallResults.add(list.get(j));
                    }
                    elementsToSkip = 0;
                }
                else {
                    overallResults.addAll((Collection<? extends R>)list);
                }
            }
        }
        return overallResults;
    }
    
    @Override
    public ScrollableResultsImplementor<R> performScroll(final ScrollMode scrollMode, final DomainQueryExecutionContext executionContext) {
        if (executionContext.getQueryOptions().getEffectiveLimit().getMaxRowsJpa() == 0) {
            return EmptyScrollableResults.INSTANCE;
        }
        throw new UnsupportedOperationException();
    }
}
