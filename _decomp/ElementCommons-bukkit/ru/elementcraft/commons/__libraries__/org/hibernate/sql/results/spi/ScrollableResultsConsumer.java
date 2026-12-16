// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi;

import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.ScrollableResultsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FetchingScrollableResultsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesSourceProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ScrollableResultsImplementor;

public class ScrollableResultsConsumer<R> implements ResultsConsumer<ScrollableResultsImplementor<R>, R>
{
    public static final ScrollableResultsConsumer INSTANCE;
    
    public static <R> ScrollableResultsConsumer<R> instance() {
        return ScrollableResultsConsumer.INSTANCE;
    }
    
    @Override
    public ScrollableResultsImplementor<R> consume(final JdbcValues jdbcValues, final SharedSessionContractImplementor session, final JdbcValuesSourceProcessingOptions processingOptions, final JdbcValuesSourceProcessingStateStandardImpl jdbcValuesSourceProcessingState, final RowProcessingStateStandardImpl rowProcessingState, final RowReader<R> rowReader) {
        rowReader.startLoading(rowProcessingState);
        if (this.containsCollectionFetches(jdbcValues.getValuesMapping())) {
            return new FetchingScrollableResultsImpl<R>(jdbcValues, processingOptions, jdbcValuesSourceProcessingState, rowProcessingState, rowReader, session);
        }
        return new ScrollableResultsImpl<R>(jdbcValues, processingOptions, jdbcValuesSourceProcessingState, rowProcessingState, rowReader, session);
    }
    
    @Override
    public boolean canResultsBeCached() {
        return false;
    }
    
    private boolean containsCollectionFetches(final JdbcValuesMapping valuesMapping) {
        final List<DomainResult<?>> domainResults = valuesMapping.getDomainResults();
        for (final DomainResult<?> domainResult : domainResults) {
            if (domainResult instanceof EntityResult && ((EntityResult)domainResult).containsCollectionFetches()) {
                return true;
            }
        }
        return false;
    }
    
    static {
        INSTANCE = new ScrollableResultsConsumer();
    }
}
