// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesSourceProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValues;

public interface ResultsConsumer<T, R>
{
    T consume(final JdbcValues p0, final SharedSessionContractImplementor p1, final JdbcValuesSourceProcessingOptions p2, final JdbcValuesSourceProcessingStateStandardImpl p3, final RowProcessingStateStandardImpl p4, final RowReader<R> p5);
    
    boolean canResultsBeCached();
}
