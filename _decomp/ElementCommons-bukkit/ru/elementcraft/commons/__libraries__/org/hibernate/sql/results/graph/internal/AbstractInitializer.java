// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;

public abstract class AbstractInitializer<Data extends InitializerData> implements Initializer<Data>
{
    protected final int initializerId;
    
    protected AbstractInitializer(final AssemblerCreationState creationState) {
        this.initializerId = creationState.acquireInitializerId();
    }
    
    @Override
    public void startLoading(final RowProcessingState rowProcessingState) {
        final InitializerData data = this.createInitializerData(rowProcessingState);
        rowProcessingState.setInitializerData(this.initializerId, data);
        this.forEachSubInitializer(Initializer::startLoading, data);
    }
    
    protected abstract InitializerData createInitializerData(final RowProcessingState p0);
    
    @Override
    public void resolveKey(final Data data) {
        data.setState(State.KEY_RESOLVED);
        this.forEachSubInitializer(Initializer::resolveKey, data);
    }
    
    @Override
    public void initializeInstance(final Data data) {
    }
    
    @Override
    public Data getData(final RowProcessingState rowProcessingState) {
        return rowProcessingState.getInitializerData(this.initializerId);
    }
    
    @Override
    public void finishUpRow(final Data data) {
        data.setState(State.UNINITIALIZED);
    }
    
    protected abstract void forEachSubInitializer(final BiConsumer<Initializer<?>, RowProcessingState> p0, final InitializerData p1);
}
