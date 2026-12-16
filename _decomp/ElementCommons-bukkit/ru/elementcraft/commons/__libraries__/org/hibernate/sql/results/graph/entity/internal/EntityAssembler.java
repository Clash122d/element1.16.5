// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public class EntityAssembler implements DomainResultAssembler
{
    private final JavaType javaType;
    private final EntityInitializer<InitializerData> initializer;
    
    public EntityAssembler(final JavaType javaType, final EntityInitializer<?> initializer) {
        this.javaType = javaType;
        this.initializer = (EntityInitializer<InitializerData>)initializer;
    }
    
    @Override
    public JavaType getAssembledJavaType() {
        return this.javaType;
    }
    
    @Override
    public Object assemble(final RowProcessingState rowProcessingState) {
        final InitializerData data = this.initializer.getData(rowProcessingState);
        final Initializer.State state = data.getState();
        if (state == Initializer.State.KEY_RESOLVED) {
            this.initializer.resolveInstance(data);
        }
        return this.initializer.getResolvedInstance(data);
    }
    
    @Override
    public void resolveState(final RowProcessingState rowProcessingState) {
        this.initializer.resolveState(rowProcessingState);
    }
    
    @Override
    public EntityInitializer<?> getInitializer() {
        return this.initializer;
    }
    
    @Override
    public void forEachResultAssembler(final BiConsumer consumer, final Object arg) {
        if (this.initializer.isResultInitializer()) {
            consumer.accept(this.initializer, arg);
        }
    }
}
