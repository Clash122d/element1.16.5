// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.AbstractEntityResultGraphNode;

public class EntityResultImpl extends AbstractEntityResultGraphNode implements EntityResult, InitializerProducer<EntityResultImpl>
{
    private final TableGroup tableGroup;
    private final String resultVariable;
    
    public EntityResultImpl(final NavigablePath navigablePath, final EntityValuedModelPart entityValuedModelPart, final TableGroup tableGroup, final String resultVariable) {
        super(entityValuedModelPart, navigablePath);
        this.tableGroup = tableGroup;
        this.resultVariable = resultVariable;
    }
    
    @Override
    public NavigablePath resolveNavigablePath(final Fetchable fetchable) {
        if (fetchable instanceof TableGroupProducer) {
            for (final TableGroupJoin tableGroupJoin : this.tableGroup.getTableGroupJoins()) {
                final NavigablePath navigablePath = tableGroupJoin.getNavigablePath();
                if (tableGroupJoin.getJoinedGroup().isFetched() && fetchable.getFetchableName().equals(navigablePath.getLocalName()) && tableGroupJoin.getJoinedGroup().getModelPart() == fetchable && NullnessUtil.castNonNull(navigablePath.getParent()).equals(this.getNavigablePath())) {
                    return navigablePath;
                }
            }
        }
        return super.resolveNavigablePath(fetchable);
    }
    
    @Override
    public FetchableContainer getReferencedMappingType() {
        return this.getReferencedMappingContainer();
    }
    
    @Override
    public EntityValuedModelPart getReferencedModePart() {
        return this.getEntityValuedModelPart();
    }
    
    @Override
    public String getResultVariable() {
        return this.resultVariable;
    }
    
    protected String getSourceAlias() {
        return this.tableGroup.getSourceAlias();
    }
    
    @Override
    public DomainResultAssembler createResultAssembler(final InitializerParent parent, final AssemblerCreationState creationState) {
        return new EntityAssembler(this.getResultJavaType(), creationState.resolveInitializer(this, parent, this).asEntityInitializer());
    }
    
    @Override
    public Initializer<?> createInitializer(final EntityResultImpl resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return resultGraphNode.createInitializer(parent, creationState);
    }
    
    @Override
    public Initializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new EntityInitializerImpl(this, this.getSourceAlias(), this.getIdentifierFetch(), this.getDiscriminatorFetch(), null, this.getRowIdResult(), NotFoundAction.EXCEPTION, false, null, true, creationState);
    }
    
    @Override
    public String toString() {
        return "EntityResultImpl {" + this.getNavigablePath();
    }
}
