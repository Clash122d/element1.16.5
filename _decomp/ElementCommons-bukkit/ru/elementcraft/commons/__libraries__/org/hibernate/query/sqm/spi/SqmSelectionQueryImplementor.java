// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmSelectionQuery;

@Incubating
public interface SqmSelectionQueryImplementor<R> extends SqmSelectionQuery<R>
{
     <T> T executeQuery(final ResultsConsumer<T, R> p0);
}
