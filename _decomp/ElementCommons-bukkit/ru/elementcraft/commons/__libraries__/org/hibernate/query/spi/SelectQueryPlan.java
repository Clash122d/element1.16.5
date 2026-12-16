// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SelectQueryPlan<R> extends QueryPlan
{
     <T> T executeQuery(final DomainQueryExecutionContext p0, final ResultsConsumer<T, R> p1);
    
    List<R> performList(final DomainQueryExecutionContext p0);
    
    ScrollableResultsImplementor<R> performScroll(final ScrollMode p0, final DomainQueryExecutionContext p1);
}
