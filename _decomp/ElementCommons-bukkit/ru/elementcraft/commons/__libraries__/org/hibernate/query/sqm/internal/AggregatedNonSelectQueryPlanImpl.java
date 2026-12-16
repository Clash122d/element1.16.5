// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.NonSelectQueryPlan;

public class AggregatedNonSelectQueryPlanImpl implements NonSelectQueryPlan
{
    private final NonSelectQueryPlan[] aggregatedQueryPlans;
    
    public AggregatedNonSelectQueryPlanImpl(final NonSelectQueryPlan[] aggregatedQueryPlans) {
        this.aggregatedQueryPlans = aggregatedQueryPlans;
    }
    
    @Override
    public int executeUpdate(final DomainQueryExecutionContext executionContext) {
        int updated = 0;
        for (final NonSelectQueryPlan aggregatedQueryPlan : this.aggregatedQueryPlans) {
            updated += aggregatedQueryPlan.executeUpdate(executionContext);
        }
        return updated;
    }
}
