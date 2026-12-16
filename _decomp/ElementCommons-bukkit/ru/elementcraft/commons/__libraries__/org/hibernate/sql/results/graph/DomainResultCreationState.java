// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.EntityIdentifierNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AssociationKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface DomainResultCreationState
{
    default boolean forceIdentifierSelection() {
        return true;
    }
    
    SqlAstCreationState getSqlAstCreationState();
    
    default SqlAliasBaseManager getSqlAliasBaseManager() {
        return (SqlAliasBaseManager)this.getSqlAstCreationState().getSqlAliasBaseGenerator();
    }
    
    default boolean registerVisitedAssociationKey(final AssociationKey circularityKey) {
        return false;
    }
    
    default void removeVisitedAssociationKey(final AssociationKey circularityKey) {
    }
    
    default boolean isAssociationKeyVisited(final AssociationKey circularityKey) {
        return false;
    }
    
    default boolean isRegisteringVisitedAssociationKeys() {
        return false;
    }
    
    ModelPart resolveModelPart(final NavigablePath p0);
    
    default Fetch visitIdentifierFetch(final EntityResultGraphNode fetchParent) {
        final EntityIdentifierMapping identifierMapping = fetchParent.getReferencedMappingContainer().getIdentifierMapping();
        return fetchParent.generateFetchableFetch((Fetchable)identifierMapping, new EntityIdentifierNavigablePath(fetchParent.getNavigablePath(), ResultsHelper.attributeName(identifierMapping)), FetchTiming.IMMEDIATE, true, null, this);
    }
    
    default BasicFetch<?> visitDiscriminatorFetch(final EntityResultGraphNode fetchParent) {
        final EntityMappingType entityDescriptor = fetchParent.getEntityValuedModelPart().getEntityMappingType();
        final EntityDiscriminatorMapping discriminatorMapping = entityDescriptor.getDiscriminatorMapping();
        if (discriminatorMapping != null && entityDescriptor.hasSubclasses()) {
            return discriminatorMapping.generateFetch((FetchParent)fetchParent, fetchParent.getNavigablePath().append("{discriminator}"), FetchTiming.IMMEDIATE, true, (String)null, this);
        }
        return null;
    }
    
    default BasicFetch<?> visitEmbeddableDiscriminatorFetch(final EmbeddableResultGraphNode fetchParent, final boolean nested) {
        final EmbeddableMappingType embeddableType = fetchParent.getReferencedMappingType();
        final EmbeddableDiscriminatorMapping discriminatorMapping = embeddableType.getDiscriminatorMapping();
        if (discriminatorMapping == null) {
            return null;
        }
        final Function<FetchParent, BasicFetch<?>> fetchSupplier = (Function<FetchParent, BasicFetch<?>>)(fp -> discriminatorMapping.generateFetch(fp, fp.getNavigablePath().append("{discriminator}"), FetchTiming.IMMEDIATE, true, (String)null, this));
        if (nested) {
            return this.withNestedFetchParent(fetchParent, fetchSupplier);
        }
        return fetchSupplier.apply(fetchParent);
    }
    
    ImmutableFetchList visitFetches(final FetchParent p0);
    
    default ImmutableFetchList visitNestedFetches(final FetchParent fetchParent) {
        return this.withNestedFetchParent(fetchParent, this::visitFetches);
    }
    
     <R> R withNestedFetchParent(final FetchParent p0, final Function<FetchParent, R> p1);
    
    boolean isResolvingCircularFetch();
    
    void setResolvingCircularFetch(final boolean p0);
    
    ForeignKeyDescriptor.Nature getCurrentlyResolvingForeignKeyPart();
    
    void setCurrentlyResolvingForeignKeyPart(final ForeignKeyDescriptor.Nature p0);
}
