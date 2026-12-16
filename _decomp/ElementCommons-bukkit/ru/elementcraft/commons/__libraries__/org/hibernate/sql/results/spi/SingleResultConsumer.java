// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesSourceProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class SingleResultConsumer<T> implements ResultsConsumer<T, T>
{
    private static final SingleResultConsumer<?> INSTANCE;
    
    public static <T> SingleResultConsumer<T> instance() {
        return (SingleResultConsumer<T>)SingleResultConsumer.INSTANCE;
    }
    
    @Override
    public T consume(final JdbcValues jdbcValues, final SharedSessionContractImplementor session, final JdbcValuesSourceProcessingOptions processingOptions, final JdbcValuesSourceProcessingStateStandardImpl jdbcValuesSourceProcessingState, final RowProcessingStateStandardImpl rowProcessingState, final RowReader<T> rowReader) {
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        RuntimeException ex = null;
        persistenceContext.beforeLoad();
        persistenceContext.getLoadContexts().register(jdbcValuesSourceProcessingState);
        try {
            rowReader.startLoading(rowProcessingState);
            rowProcessingState.next();
            final T result = rowReader.readRow(rowProcessingState);
            rowProcessingState.finishRowProcessing(true);
            rowReader.finishUp(rowProcessingState);
            jdbcValuesSourceProcessingState.finishUp(true);
            return result;
        }
        catch (final RuntimeException e) {
            ex = e;
            try {
                jdbcValues.finishUp(session);
                persistenceContext.afterLoad();
                persistenceContext.getLoadContexts().deregister(jdbcValuesSourceProcessingState);
                persistenceContext.initializeNonLazyCollections();
            }
            catch (final RuntimeException e) {
                if (ex != null) {
                    ex.addSuppressed(e);
                }
                else {
                    ex = e;
                }
            }
            finally {
                if (ex != null) {
                    throw ex;
                }
            }
        }
        finally {
            try {
                jdbcValues.finishUp(session);
                persistenceContext.afterLoad();
                persistenceContext.getLoadContexts().deregister(jdbcValuesSourceProcessingState);
                persistenceContext.initializeNonLazyCollections();
            }
            catch (final RuntimeException e2) {
                if (ex != null) {
                    ex.addSuppressed(e2);
                }
                else {
                    ex = e2;
                }
                if (ex != null) {
                    throw ex;
                }
            }
            finally {
                if (ex != null) {
                    throw ex;
                }
            }
        }
        throw new IllegalStateException("Should not reach this");
    }
    
    @Override
    public boolean canResultsBeCached() {
        return false;
    }
    
    static {
        INSTANCE = new SingleResultConsumer<Object>();
    }
}
