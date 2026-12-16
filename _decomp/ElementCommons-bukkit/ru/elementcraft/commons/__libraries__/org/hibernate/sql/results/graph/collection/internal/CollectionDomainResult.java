// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.CollectionInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionInitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.CollectionResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;

public class CollectionDomainResult implements DomainResult, CollectionResultGraphNode, FetchParent, InitializerProducer<CollectionDomainResult>
{
    private final NavigablePath loadingPath;
    private final PluralAttributeMapping loadingAttribute;
    private final String resultVariable;
    private final TableGroup tableGroup;
    private final DomainResult fkResult;
    private final CollectionInitializerProducer initializerProducer;
    
    public CollectionDomainResult(final NavigablePath loadingPath, final PluralAttributeMapping loadingAttribute, final String resultVariable, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.loadingPath = loadingPath;
        this.loadingAttribute = loadingAttribute;
        this.resultVariable = resultVariable;
        this.tableGroup = tableGroup;
        this.fkResult = loadingAttribute.getKeyDescriptor().createKeyDomainResult(loadingPath, tableGroup, ForeignKeyDescriptor.Nature.TARGET, this, creationState);
        final CollectionSemantics<?, ?> collectionSemantics = loadingAttribute.getCollectionDescriptor().getCollectionSemantics();
        this.initializerProducer = collectionSemantics.createInitializerProducer(loadingPath, loadingAttribute, this, true, null, creationState);
    }
    
    @Override
    public String getResultVariable() {
        return this.resultVariable;
    }
    
    @Override
    public boolean containsAnyNonScalarResults() {
        return true;
    }
    
    @Override
    public JavaType<?> getResultJavaType() {
        return this.loadingAttribute.getJavaType();
    }
    
    @Override
    public DomainResultAssembler createResultAssembler(final InitializerParent parent, final AssemblerCreationState creationState) {
        return new CollectionAssembler(this.loadingAttribute, creationState.resolveInitializer(this, parent, this).asCollectionInitializer());
    }
    
    @Override
    public CollectionInitializer<?> createInitializer(final CollectionDomainResult resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return resultGraphNode.createInitializer(parent, creationState);
    }
    
    @Override
    public CollectionInitializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return this.initializerProducer.produceInitializer(this.loadingPath, this.loadingAttribute, parent, LockMode.READ, this.fkResult, this.fkResult, true, creationState);
    }
    
    @Override
    public FetchableContainer getReferencedMappingContainer() {
        return this.loadingAttribute;
    }
    
    @Override
    public FetchableContainer getReferencedMappingType() {
        return this.getReferencedMappingContainer();
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.loadingPath;
    }
    
    @Override
    public ImmutableFetchList getFetches() {
        return ImmutableFetchList.EMPTY;
    }
    
    @Override
    public Fetch findFetch(final Fetchable fetchable) {
        return null;
    }
    
    @Override
    public boolean hasJoinFetches() {
        return false;
    }
    
    @Override
    public boolean containsCollectionFetches() {
        return false;
    }
}
