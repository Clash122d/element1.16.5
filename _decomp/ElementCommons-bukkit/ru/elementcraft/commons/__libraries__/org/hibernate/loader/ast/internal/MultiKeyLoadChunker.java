// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ManagedResultConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;

public class MultiKeyLoadChunker<K>
{
    private final int chunkSize;
    private final int keyColumnCount;
    private final Bindable bindable;
    private final JdbcParametersList jdbcParameters;
    private final SelectStatement sqlAst;
    private final JdbcOperationQuerySelect jdbcSelect;
    
    public MultiKeyLoadChunker(final int chunkSize, final int keyColumnCount, final Bindable bindable, final JdbcParametersList jdbcParameters, final SelectStatement sqlAst, final JdbcOperationQuerySelect jdbcSelect) {
        this.chunkSize = chunkSize;
        this.keyColumnCount = keyColumnCount;
        this.bindable = bindable;
        this.jdbcParameters = jdbcParameters;
        this.sqlAst = sqlAst;
        this.jdbcSelect = jdbcSelect;
    }
    
    public void processChunks(final K[] keys, final int nonNullElementCount, final SqlExecutionContextCreator sqlExecutionContextCreator, final KeyCollector<K> keyCollector, final ChunkStartListener startListener, final ChunkBoundaryListener boundaryListener, final SharedSessionContractImplementor session) {
        int numberOfKeysLeft = nonNullElementCount;
        int start = 0;
        while (numberOfKeysLeft > 0) {
            this.processChunk(keys, start, sqlExecutionContextCreator, keyCollector, startListener, boundaryListener, session);
            start += this.chunkSize;
            numberOfKeysLeft -= this.chunkSize;
        }
    }
    
    private void processChunk(final K[] keys, final int startIndex, final SqlExecutionContextCreator sqlExecutionContextCreator, final KeyCollector<K> keyCollector, final ChunkStartListener startListener, final ChunkBoundaryListener boundaryListener, final SharedSessionContractImplementor session) {
        startListener.chunkStartNotification(startIndex);
        final int parameterCount = this.chunkSize * this.keyColumnCount;
        final JdbcParameterBindings jdbcParameterBindings = new JdbcParameterBindingsImpl(parameterCount);
        int nonNullCounter = 0;
        int bindCount = 0;
        for (int i = 0; i < this.chunkSize; ++i) {
            final int keyPosition = i + startIndex;
            K value;
            if (keyPosition >= keys.length) {
                value = null;
            }
            else {
                value = keys[keyPosition];
            }
            keyCollector.collect(value, i, keyPosition);
            if (value != null) {
                ++nonNullCounter;
            }
            bindCount += jdbcParameterBindings.registerParametersForEachJdbcValue(value, bindCount, this.bindable, this.jdbcParameters, session);
        }
        assert bindCount == this.jdbcParameters.size();
        if (nonNullCounter == 0) {
            return;
        }
        session.getFactory().getJdbcServices().getJdbcSelectExecutor().executeQuery(this.jdbcSelect, jdbcParameterBindings, sqlExecutionContextCreator.createContext(jdbcParameterBindings, session), RowTransformerStandardImpl.instance(), null, nonNullCounter, (ResultsConsumer<Object, Object>)ManagedResultConsumer.INSTANCE);
        boundaryListener.chunkBoundaryNotification(startIndex, nonNullCounter);
    }
    
    @FunctionalInterface
    interface ChunkBoundaryListener
    {
        void chunkBoundaryNotification(final int p0, final int p1);
    }
    
    @FunctionalInterface
    interface ChunkStartListener
    {
        void chunkStartNotification(final int p0);
    }
    
    @FunctionalInterface
    interface KeyCollector<K>
    {
        void collect(final K p0, final int p1, final int p2);
    }
    
    @FunctionalInterface
    interface SqlExecutionContextCreator
    {
        ExecutionContext createContext(final JdbcParameterBindings p0, final SharedSessionContractImplementor p1);
    }
}
