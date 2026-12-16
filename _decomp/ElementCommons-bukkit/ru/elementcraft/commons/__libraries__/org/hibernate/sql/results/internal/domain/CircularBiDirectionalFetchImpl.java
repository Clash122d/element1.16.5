// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.BiDirectionalFetch;

public class CircularBiDirectionalFetchImpl implements BiDirectionalFetch
{
    private final NavigablePath navigablePath;
    private final ToOneAttributeMapping fetchedModelPart;
    private final FetchParent fetchParent;
    private final DomainResult<?> keyResult;
    private final FetchTiming timing;
    private final NavigablePath referencedNavigablePath;
    
    public CircularBiDirectionalFetchImpl(final FetchTiming timing, final NavigablePath navigablePath, final FetchParent fetchParent, final ToOneAttributeMapping referencedModelPart, final NavigablePath referencedNavigablePath, final DomainResult<?> keyResult) {
        this.navigablePath = navigablePath;
        this.fetchedModelPart = referencedModelPart;
        this.fetchParent = fetchParent;
        this.keyResult = keyResult;
        this.timing = timing;
        this.referencedNavigablePath = referencedNavigablePath;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public ToOneAttributeMapping getFetchedMapping() {
        return this.fetchedModelPart;
    }
    
    @Override
    public JavaType<?> getResultJavaType() {
        return this.fetchedModelPart.getJavaType();
    }
    
    @Override
    public FetchParent getFetchParent() {
        return this.fetchParent;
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
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        if (this.keyResult != null) {
            this.keyResult.collectValueIndexesToCache(valueIndexes);
        }
    }
    
    @Override
    public DomainResultAssembler createAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new CircularBiDirectionalFetchAssembler(this.getResultJavaType(), (this.keyResult == null) ? null : this.keyResult.createResultAssembler(parent, creationState), this.resolveCircularInitializer(parent));
    }
    
    private EntityInitializer<?> resolveCircularInitializer(InitializerParent<?> parent) {
        while (parent != null && this.getReferencedPath().isParent(parent.getNavigablePath())) {
            parent = parent.getParent();
        }
        assert parent instanceof EntityInitializer && parent.getNavigablePath().equals(this.getReferencedPath());
        return parent.asEntityInitializer();
    }
    
    private static class CircularBiDirectionalFetchAssembler implements DomainResultAssembler<Object>
    {
        private final JavaType<Object> javaType;
        private final DomainResultAssembler<?> keyDomainResultAssembler;
        private final EntityInitializer<InitializerData> initializer;
        
        public CircularBiDirectionalFetchAssembler(final JavaType<?> javaType, final DomainResultAssembler<?> keyDomainResultAssembler, final EntityInitializer<?> initializer) {
            this.javaType = (JavaType<Object>)javaType;
            this.keyDomainResultAssembler = keyDomainResultAssembler;
            this.initializer = (EntityInitializer<InitializerData>)initializer;
        }
        
        @Override
        public Object assemble(final RowProcessingState rowProcessingState) {
            if (this.keyDomainResultAssembler != null) {
                final Object foreignKey = this.keyDomainResultAssembler.assemble(rowProcessingState);
                if (foreignKey == null) {
                    return null;
                }
            }
            final InitializerData data = this.initializer.getData(rowProcessingState);
            final Initializer.State state = data.getState();
            if (state == Initializer.State.KEY_RESOLVED) {
                this.initializer.resolveInstance(data);
            }
            final Object initializedInstance = this.initializer.getResolvedInstance(data);
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(initializedInstance);
            if (lazyInitializer == null) {
                return initializedInstance;
            }
            final Class<?> concreteProxyClass = this.initializer.getConcreteDescriptor(data).getConcreteProxyClass();
            if (concreteProxyClass.isInstance(initializedInstance)) {
                return initializedInstance;
            }
            this.initializer.initializeInstance(rowProcessingState);
            return lazyInitializer.getImplementation();
        }
        
        @Override
        public void resolveState(final RowProcessingState rowProcessingState) {
            if (this.keyDomainResultAssembler != null) {
                this.keyDomainResultAssembler.resolveState(rowProcessingState);
            }
        }
        
        @Override
        public Initializer<?> getInitializer() {
            return (this.keyDomainResultAssembler == null) ? null : this.keyDomainResultAssembler.getInitializer();
        }
        
        @Override
        public JavaType<Object> getAssembledJavaType() {
            return this.javaType;
        }
    }
}
