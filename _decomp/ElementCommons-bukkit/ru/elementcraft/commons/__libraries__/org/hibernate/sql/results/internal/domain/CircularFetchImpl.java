// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.domain;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.EntityDelayedFetchInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.EntitySelectFetchInitializerBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.BiDirectionalFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.AbstractNonJoinedEntityFetch;

public class CircularFetchImpl extends AbstractNonJoinedEntityFetch implements BiDirectionalFetch
{
    private final FetchTiming timing;
    private final NavigablePath referencedNavigablePath;
    
    public CircularFetchImpl(final ToOneAttributeMapping referencedModelPart, final FetchTiming timing, final NavigablePath navigablePath, final FetchParent fetchParent, final boolean selectByUniqueKey, final NavigablePath referencedNavigablePath, final DomainResult<?> keyResult, final DomainResultCreationState creationState) {
        super(navigablePath, referencedModelPart, fetchParent, keyResult, timing == FetchTiming.DELAYED && referencedModelPart.getEntityMappingType().getEntityPersister().isConcreteProxy(), selectByUniqueKey, creationState);
        this.timing = timing;
        this.referencedNavigablePath = referencedNavigablePath;
    }
    
    protected CircularFetchImpl(final CircularFetchImpl original) {
        super(original.getNavigablePath(), original.getFetchedMapping(), original.getFetchParent(), original.getKeyResult(), original.getDiscriminatorFetch(), original.isSelectByUniqueKey());
        this.timing = original.timing;
        this.referencedNavigablePath = original.referencedNavigablePath;
    }
    
    @Override
    public NavigablePath getReferencedPath() {
        return this.referencedNavigablePath;
    }
    
    @Override
    public FetchTiming getTiming() {
        return this.timing;
    }
    
    @Override
    public boolean hasTableGroup() {
        return true;
    }
    
    @Override
    public DomainResultAssembler<?> createAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new CircularFetchAssembler(this.getResultJavaType(), creationState.resolveInitializer(this, parent, (InitializerProducer<CircularFetchImpl>)this).asEntityInitializer());
    }
    
    @Override
    public EntityInitializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        if (this.timing == FetchTiming.IMMEDIATE) {
            return this.buildEntitySelectFetchInitializer(parent, this.getFetchedMapping(), this.getFetchedMapping().getEntityMappingType().getEntityPersister(), this.getKeyResult(), this.getNavigablePath(), this.isSelectByUniqueKey(), creationState);
        }
        return this.buildEntityDelayedFetchInitializer(parent, this.getNavigablePath(), this.getFetchedMapping(), this.isSelectByUniqueKey(), this.getKeyResult(), this.getDiscriminatorFetch(), creationState);
    }
    
    protected EntityInitializer<?> buildEntitySelectFetchInitializer(final InitializerParent<?> parent, final ToOneAttributeMapping fetchable, final EntityPersister entityPersister, final DomainResult<?> keyResult, final NavigablePath navigablePath, final boolean selectByUniqueKey, final AssemblerCreationState creationState) {
        return EntitySelectFetchInitializerBuilder.createInitializer(parent, fetchable, entityPersister, keyResult, navigablePath, selectByUniqueKey, false, creationState);
    }
    
    protected EntityInitializer<?> buildEntityDelayedFetchInitializer(final InitializerParent<?> parent, final NavigablePath referencedPath, final ToOneAttributeMapping fetchable, final boolean selectByUniqueKey, final DomainResult<?> keyResult, final BasicFetch<?> discriminatorFetch, final AssemblerCreationState creationState) {
        return new EntityDelayedFetchInitializer(parent, referencedPath, fetchable, selectByUniqueKey, keyResult, discriminatorFetch, creationState);
    }
    
    private static class CircularFetchAssembler implements DomainResultAssembler<Object>
    {
        private final EntityInitializer<InitializerData> initializer;
        private final JavaType<Object> assembledJavaType;
        
        public CircularFetchAssembler(final JavaType<?> assembledJavaType, final EntityInitializer<?> initializer) {
            this.assembledJavaType = (JavaType<Object>)assembledJavaType;
            this.initializer = (EntityInitializer<InitializerData>)initializer;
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
        public Initializer<?> getInitializer() {
            return this.initializer;
        }
        
        @Override
        public <X> void forEachResultAssembler(final BiConsumer<Initializer<?>, X> consumer, final X arg) {
            if (this.initializer.isResultInitializer()) {
                consumer.accept(this.initializer, arg);
            }
        }
        
        @Override
        public JavaType<Object> getAssembledJavaType() {
            return this.assembledJavaType;
        }
    }
}
