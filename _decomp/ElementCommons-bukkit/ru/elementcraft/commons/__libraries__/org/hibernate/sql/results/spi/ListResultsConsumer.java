// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi;

import java.util.IdentityHashMap;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.EntityJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesSourceProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValues;
import java.util.List;

public class ListResultsConsumer<R> implements ResultsConsumer<List<R>, R>
{
    private static final int INITIAL_COLLECTION_SIZE_LIMIT = 1048576;
    private static final ListResultsConsumer<?> NEVER_DE_DUP_CONSUMER;
    private static final ListResultsConsumer<?> ALLOW_DE_DUP_CONSUMER;
    private static final ListResultsConsumer<?> IGNORE_DUP_CONSUMER;
    private static final ListResultsConsumer<?> DE_DUP_CONSUMER;
    private static final ListResultsConsumer<?> ERROR_DUP_CONSUMER;
    private final UniqueSemantic uniqueSemantic;
    
    public static <R> ListResultsConsumer<R> instance(final UniqueSemantic uniqueSemantic) {
        switch (uniqueSemantic) {
            case ASSERT: {
                return (ListResultsConsumer<R>)ListResultsConsumer.ERROR_DUP_CONSUMER;
            }
            case FILTER: {
                return (ListResultsConsumer<R>)ListResultsConsumer.DE_DUP_CONSUMER;
            }
            case NEVER: {
                return (ListResultsConsumer<R>)ListResultsConsumer.NEVER_DE_DUP_CONSUMER;
            }
            case ALLOW: {
                return (ListResultsConsumer<R>)ListResultsConsumer.ALLOW_DE_DUP_CONSUMER;
            }
            default: {
                return (ListResultsConsumer<R>)ListResultsConsumer.IGNORE_DUP_CONSUMER;
            }
        }
    }
    
    public ListResultsConsumer(final UniqueSemantic uniqueSemantic) {
        this.uniqueSemantic = uniqueSemantic;
    }
    
    @Override
    public List<R> consume(final JdbcValues jdbcValues, final SharedSessionContractImplementor session, final JdbcValuesSourceProcessingOptions processingOptions, final JdbcValuesSourceProcessingStateStandardImpl jdbcValuesSourceProcessingState, final RowProcessingStateStandardImpl rowProcessingState, final RowReader<R> rowReader) {
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final TypeConfiguration typeConfiguration = session.getTypeConfiguration();
        final QueryOptions queryOptions = rowProcessingState.getQueryOptions();
        rowReader.startLoading(rowProcessingState);
        RuntimeException ex = null;
        persistenceContext.beforeLoad();
        persistenceContext.getLoadContexts().register(jdbcValuesSourceProcessingState);
        try {
            final JavaType<R> domainResultJavaType = this.resolveDomainResultJavaType(rowReader.getDomainResultResultJavaType(), rowReader.getResultJavaTypes(), typeConfiguration);
            final boolean isEntityResultType = domainResultJavaType instanceof EntityJavaType;
            final int initialCollectionSize = Math.min(jdbcValues.getResultCountEstimate(), 1048576);
            Results<R> results;
            if (isEntityResultType && (this.uniqueSemantic == UniqueSemantic.ALLOW || this.uniqueSemantic == UniqueSemantic.FILTER)) {
                results = new EntityResult<R>(domainResultJavaType, initialCollectionSize);
            }
            else {
                results = new Results<R>(domainResultJavaType, initialCollectionSize);
            }
            int readRows;
            if (this.uniqueSemantic == UniqueSemantic.FILTER || (this.uniqueSemantic == UniqueSemantic.ASSERT && rowReader.hasCollectionInitializers()) || (this.uniqueSemantic == UniqueSemantic.ALLOW && isEntityResultType)) {
                readRows = readUnique(rowProcessingState, rowReader, results);
            }
            else if (this.uniqueSemantic == UniqueSemantic.ASSERT) {
                readRows = readUniqueAssert(rowProcessingState, rowReader, results);
            }
            else {
                readRows = read(rowProcessingState, rowReader, results);
            }
            rowReader.finishUp(rowProcessingState);
            jdbcValuesSourceProcessingState.finishUp(readRows > 1);
            final ResultListTransformer<R> resultListTransformer = (ResultListTransformer<R>)queryOptions.getResultListTransformer();
            if (resultListTransformer != null) {
                return resultListTransformer.transformList(results.getResults());
            }
            return results.getResults();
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
    
    private static <R> int read(final RowProcessingStateStandardImpl rowProcessingState, final RowReader<R> rowReader, final Results<R> results) {
        int readRows = 0;
        while (rowProcessingState.next()) {
            results.add(rowReader.readRow(rowProcessingState));
            rowProcessingState.finishRowProcessing(true);
            ++readRows;
        }
        return readRows;
    }
    
    private static <R> int readUniqueAssert(final RowProcessingStateStandardImpl rowProcessingState, final RowReader<R> rowReader, final Results<R> results) {
        int readRows = 0;
        while (rowProcessingState.next()) {
            if (!results.addUnique(rowReader.readRow(rowProcessingState))) {
                throw new HibernateException(String.format(Locale.ROOT, "Duplicate row was found and `%s` was specified", UniqueSemantic.ASSERT));
            }
            rowProcessingState.finishRowProcessing(true);
            ++readRows;
        }
        return readRows;
    }
    
    private static <R> int readUnique(final RowProcessingStateStandardImpl rowProcessingState, final RowReader<R> rowReader, final Results<R> results) {
        int readRows = 0;
        while (rowProcessingState.next()) {
            final boolean added = results.addUnique(rowReader.readRow(rowProcessingState));
            rowProcessingState.finishRowProcessing(added);
            ++readRows;
        }
        return readRows;
    }
    
    private JavaType<R> resolveDomainResultJavaType(final Class<R> domainResultResultJavaType, final List<JavaType<?>> resultJavaTypes, final TypeConfiguration typeConfiguration) {
        final JavaTypeRegistry javaTypeRegistry = typeConfiguration.getJavaTypeRegistry();
        if (domainResultResultJavaType != null) {
            final JavaType<R> resultJavaType = javaTypeRegistry.resolveDescriptor(domainResultResultJavaType);
            if (resultJavaTypes.size() == 1 && isMoreConcrete(resultJavaType, resultJavaTypes.get(0))) {
                return (JavaType)resultJavaTypes.get(0);
            }
            return resultJavaType;
        }
        else {
            if (resultJavaTypes.size() != 1) {
                return javaTypeRegistry.resolveDescriptor(Object[].class);
            }
            final JavaType<?> firstJavaType = resultJavaTypes.get(0);
            if (firstJavaType == null) {
                return javaTypeRegistry.resolveDescriptor(Object.class);
            }
            return (JavaType<R>)firstJavaType;
        }
    }
    
    private static boolean isMoreConcrete(final JavaType<?> resultJavaType, final JavaType<?> javaType) {
        return javaType != null && resultJavaType.getJavaTypeClass().isAssignableFrom(javaType.getJavaTypeClass());
    }
    
    @Override
    public boolean canResultsBeCached() {
        return true;
    }
    
    @Override
    public String toString() {
        return "ListResultsConsumer(" + this.uniqueSemantic;
    }
    
    static {
        NEVER_DE_DUP_CONSUMER = new ListResultsConsumer<Object>(UniqueSemantic.NEVER);
        ALLOW_DE_DUP_CONSUMER = new ListResultsConsumer<Object>(UniqueSemantic.ALLOW);
        IGNORE_DUP_CONSUMER = new ListResultsConsumer<Object>(UniqueSemantic.NONE);
        DE_DUP_CONSUMER = new ListResultsConsumer<Object>(UniqueSemantic.FILTER);
        ERROR_DUP_CONSUMER = new ListResultsConsumer<Object>(UniqueSemantic.ASSERT);
    }
    
    public enum UniqueSemantic
    {
        NONE, 
        FILTER, 
        ASSERT, 
        NEVER, 
        ALLOW;
    }
    
    private static class Results<R>
    {
        private final ArrayList<R> results;
        private final JavaType<R> resultJavaType;
        
        public Results(final JavaType<R> resultJavaType, final int initialSize) {
            this.resultJavaType = resultJavaType;
            this.results = ((initialSize > 0) ? new ArrayList<R>(initialSize) : new ArrayList<R>());
        }
        
        public boolean addUnique(final R result) {
            for (int i = 0; i < this.results.size(); ++i) {
                if (this.resultJavaType.areEqual(this.results.get(i), result)) {
                    return false;
                }
            }
            this.results.add(result);
            return true;
        }
        
        public void add(final R result) {
            this.results.add(result);
        }
        
        public List<R> getResults() {
            return this.results;
        }
    }
    
    private static class EntityResult<R> extends Results<R>
    {
        private static final Object DUMP_VALUE;
        private final IdentityHashMap<R, Object> added;
        
        public EntityResult(final JavaType<R> resultJavaType, final int initialSize) {
            super(resultJavaType, initialSize);
            this.added = ((initialSize > 0) ? new IdentityHashMap<R, Object>(initialSize) : new IdentityHashMap<R, Object>());
        }
        
        @Override
        public boolean addUnique(final R result) {
            if (this.added.put(result, EntityResult.DUMP_VALUE) == null) {
                super.add(result);
                return true;
            }
            return false;
        }
        
        static {
            DUMP_VALUE = new Object();
        }
    }
}
