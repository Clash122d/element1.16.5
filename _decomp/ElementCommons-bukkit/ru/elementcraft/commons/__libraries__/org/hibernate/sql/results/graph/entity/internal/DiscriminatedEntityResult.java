// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.AbstractDiscriminatedEntityResultGraphNode;

public class DiscriminatedEntityResult<T> extends AbstractDiscriminatedEntityResultGraphNode implements DomainResult<T>, InitializerProducer<DiscriminatedEntityResult<T>>
{
    private final String resultVariable;
    
    public DiscriminatedEntityResult(final NavigablePath navigablePath, final JavaType<?> baseAssociationJtd, final DiscriminatedAssociationModelPart fetchedPart, final String resultVariable, final DomainResultCreationState creationState) {
        super(navigablePath, fetchedPart, baseAssociationJtd);
        this.resultVariable = resultVariable;
        this.afterInitialize(creationState);
    }
    
    @Override
    public String getResultVariable() {
        return this.resultVariable;
    }
    
    @Override
    public DomainResultAssembler<T> createResultAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new EntityAssembler(this.getReferencedMappingContainer().getJavaType(), creationState.resolveInitializer(this, parent, this).asEntityInitializer());
    }
    
    @Override
    public Initializer<?> createInitializer(final DiscriminatedEntityResult<T> resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return resultGraphNode.createInitializer(parent, creationState);
    }
    
    @Override
    public Initializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new DiscriminatedEntityInitializer(parent, this.getReferencedMappingType(), this.getNavigablePath(), this.getDiscriminatorValueFetch(), this.getKeyValueFetch(), true, true, creationState);
    }
}
