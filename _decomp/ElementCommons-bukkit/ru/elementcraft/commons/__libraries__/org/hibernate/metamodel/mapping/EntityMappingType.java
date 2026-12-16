// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiNaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.NaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityNameUse;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EntityRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;

public interface EntityMappingType extends ManagedMappingType, EntityValuedModelPart, Loadable, Restrictable, Discriminable, SoftDeletableModelPart
{
    String getEntityName();
    
    default EntityRepresentationStrategy getRepresentationStrategy() {
        return this.getEntityPersister().getRepresentationStrategy();
    }
    
    TableDetails getMappedTableDetails();
    
    TableDetails getIdentifierTableDetails();
    
    default EntityMappingType findContainingEntityMapping() {
        return this;
    }
    
    default JavaType<?> getJavaType() {
        return this.getMappedJavaType();
    }
    
    default EntityMappingType asEntityMappingType() {
        return this;
    }
    
    default MappingType getPartMappingType() {
        return this;
    }
    
    void visitQuerySpaces(final Consumer<String> p0);
    
    default ModelPart findSubPart(final String name) {
        return this.findSubPart(name, null);
    }
    
    default ModelPart findSubTypesSubPart(final String name, final EntityMappingType treatTargetType) {
        return this.findSubPart(name, treatTargetType);
    }
    
    default int getJdbcTypeCount() {
        return this.forEachJdbcType((index, jdbcMapping) -> {});
    }
    
    default boolean isAbstract() {
        return this.getEntityPersister().getEntityMetamodel().isAbstract();
    }
    
    default boolean hasSubclasses() {
        return this.getEntityPersister().getEntityMetamodel().hasSubclasses();
    }
    
    default EntityMappingType getSuperMappingType() {
        return null;
    }
    
    default String getMappedSuperclass() {
        return this.getSuperMappingType().getEntityName();
    }
    
    default Collection<EntityMappingType> getSubMappingTypes() {
        final MappingMetamodelImplementor mappingMetamodel = this.getEntityPersister().getFactory().getMappingMetamodel();
        final Set<String> subclassEntityNames = this.getSubclassEntityNames();
        final List<EntityMappingType> mappingTypes = new ArrayList<EntityMappingType>(subclassEntityNames.size());
        for (final String subclassEntityName : subclassEntityNames) {
            mappingTypes.add(mappingMetamodel.getEntityDescriptor(subclassEntityName));
        }
        return mappingTypes;
    }
    
    default boolean isTypeOrSuperType(final EntityMappingType targetType) {
        return targetType == this;
    }
    
    default boolean isTypeOrSuperType(final ManagedMappingType targetType) {
        return targetType instanceof EntityMappingType && this.isTypeOrSuperType((EntityMappingType)targetType);
    }
    
    default int getSubclassId() {
        return this.getEntityPersister().getEntityMetamodel().getSubclassId();
    }
    
    default Set<String> getSubclassEntityNames() {
        return this.getEntityPersister().getEntityMetamodel().getSubclassEntityNames();
    }
    
    boolean isExplicitPolymorphism();
    
    Object getDiscriminatorValue();
    
    default String getDiscriminatorSQLValue() {
        return this.getDiscriminatorValue().toString();
    }
    
    default EntityMappingType getRootEntityDescriptor() {
        final EntityMappingType superMappingType = this.getSuperMappingType();
        if (superMappingType == null) {
            return this;
        }
        return superMappingType.getRootEntityDescriptor();
    }
    
    default void pruneForSubclasses(final TableGroup tableGroup, final Map<String, EntityNameUse> entityNameUses) {
    }
    
    @Deprecated(forRemoval = true)
    default void pruneForSubclasses(final TableGroup tableGroup, final Set<String> treatedEntityNames) {
    }
    
    EntityIdentifierMapping getIdentifierMapping();
    
    default EntityIdentifierMapping getIdentifierMappingForJoin() {
        return this.getIdentifierMapping();
    }
    
    EntityDiscriminatorMapping getDiscriminatorMapping();
    
    @Incubating
    default boolean isConcreteProxy() {
        return false;
    }
    
    @Incubating
    default EntityMappingType resolveConcreteProxyTypeForId(final Object id, final SharedSessionContractImplementor session) {
        return this;
    }
    
    EntityVersionMapping getVersionMapping();
    
    default OptimisticLockStyle optimisticLockStyle() {
        return OptimisticLockStyle.NONE;
    }
    
    NaturalIdMapping getNaturalIdMapping();
    
    EntityRowIdMapping getRowIdMapping();
    
    default SoftDeleteMapping getSoftDeleteMapping() {
        return null;
    }
    
    default TableDetails getSoftDeleteTableDetails() {
        return this.getIdentifierTableDetails();
    }
    
    default int getNumberOfAttributeMappings() {
        return this.getEntityPersister().getNumberOfAttributeMappings();
    }
    
    default AttributeMappingsList getAttributeMappings() {
        return this.getEntityPersister().getAttributeMappings();
    }
    
    default void forEachAttributeMapping(final Consumer<? super AttributeMapping> action) {
        this.getAttributeMappings().forEach(action);
    }
    
    default AttributeMapping getAttributeMapping(final int position) {
        return this.getEntityPersister().getAttributeMapping(position);
    }
    
    AttributeMapping findDeclaredAttributeMapping(final String p0);
    
    default int getNumberOfDeclaredAttributeMappings() {
        return this.getDeclaredAttributeMappings().size();
    }
    
    AttributeMappingsMap getDeclaredAttributeMappings();
    
    void visitDeclaredAttributeMappings(final Consumer<? super AttributeMapping> p0);
    
    default void visitAttributeMappings(final Consumer<? super AttributeMapping> action) {
        this.getAttributeMappings().forEach(action);
    }
    
    default void visitSubTypeAttributeMappings(final Consumer<? super AttributeMapping> action) {
    }
    
    default void visitSuperTypeAttributeMappings(final Consumer<? super AttributeMapping> action) {
    }
    
    void visitConstraintOrderedTables(final ConstraintOrderedTableConsumer p0);
    
    @Deprecated(forRemoval = true)
    default Object[] extractConcreteTypeStateValues(final Map<AttributeMapping, DomainResultAssembler> assemblerMapping, final RowProcessingState rowProcessingState) {
        final Object[] values = new Object[this.getNumberOfAttributeMappings()];
        this.forEachAttributeMapping(attribute -> {
            final DomainResultAssembler<?> assembler = assemblerMapping.get(attribute);
            Object value;
            if (assembler == null) {
                value = LazyPropertyInitializer.UNFETCHED_PROPERTY;
            }
            else {
                value = assembler.assemble(rowProcessingState);
            }
            values[attribute.getStateArrayPosition()] = value;
            return;
        });
        return values;
    }
    
    NaturalIdLoader<?> getNaturalIdLoader();
    
    MultiNaturalIdLoader<?> getMultiNaturalIdLoader();
    
    Object loadByUniqueKey(final String p0, final Object p1, final SharedSessionContractImplementor p2);
    
    default boolean isAffectedByEnabledFilters(final LoadQueryInfluencers influencers, final boolean onlyApplyForLoadByKeyFilters) {
        return this.getEntityPersister().isAffectedByEnabledFilters(influencers, onlyApplyForLoadByKeyFilters);
    }
    
    default boolean isAffectedByEntityGraph(final LoadQueryInfluencers influencers) {
        return this.getEntityPersister().isAffectedByEntityGraph(influencers);
    }
    
    default boolean isAffectedByEnabledFetchProfiles(final LoadQueryInfluencers influencers) {
        return this.getEntityPersister().isAffectedByEnabledFetchProfiles(influencers);
    }
    
    default SqmMultiTableMutationStrategy getSqmMultiTableMutationStrategy() {
        return this.getEntityPersister().getSqmMultiTableMutationStrategy();
    }
    
    default SqmMultiTableInsertStrategy getSqmMultiTableInsertStrategy() {
        return this.getEntityPersister().getSqmMultiTableInsertStrategy();
    }
    
    default String getSqlAliasStem() {
        return this.getEntityPersister().getSqlAliasStem();
    }
    
    default TableGroup createRootTableGroup(final boolean canUseInnerJoins, final NavigablePath navigablePath, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final Supplier<Consumer<Predicate>> additionalPredicateCollectorAccess, final SqlAstCreationState creationState) {
        return this.getEntityPersister().createRootTableGroup(canUseInnerJoins, navigablePath, explicitSourceAlias, explicitSqlAliasBase, additionalPredicateCollectorAccess, creationState);
    }
    
    default TableReference createPrimaryTableReference(final SqlAliasBase sqlAliasBase, final SqlAstCreationState creationState) {
        throw new UnsupportedMappingException("Entity mapping does not support primary TableReference creation [" + this.getClass().getName() + " : " + this.getEntityName());
    }
    
    default TableReferenceJoin createTableReferenceJoin(final String joinTableExpression, final SqlAliasBase sqlAliasBase, final TableReference lhs, final SqlAstCreationState creationState) {
        throw new UnsupportedMappingException("Entity mapping does not support primary TableReference join creation [" + this.getClass().getName() + " : " + this.getEntityName());
    }
    
    default JavaType<?> getMappedJavaType() {
        return this.getEntityPersister().getMappedJavaType();
    }
    
    default int getNumberOfFetchables() {
        return this.getEntityPersister().getNumberOfFetchables();
    }
    
    default Fetchable getFetchable(final int position) {
        return this.getEntityPersister().getFetchable(position);
    }
    
    default void applyDiscriminator(final Consumer<Predicate> predicateConsumer, final String alias, final TableGroup tableGroup, final SqlAstCreationState creationState) {
        this.getEntityPersister().applyDiscriminator(predicateConsumer, alias, tableGroup, creationState);
    }
    
    default void applyFilterRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final Map<String, Filter> enabledFilters, final boolean onlyApplyLoadByKeyFilters, final SqlAstCreationState creationState) {
        this.getEntityPersister().applyFilterRestrictions(predicateConsumer, tableGroup, useQualifier, enabledFilters, onlyApplyLoadByKeyFilters, creationState);
    }
    
    default void applyBaseRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final Map<String, Filter> enabledFilters, final boolean onlyApplyLoadByKeyFilters, final Set<String> treatAsDeclarations, final SqlAstCreationState creationState) {
        this.getEntityPersister().applyBaseRestrictions(predicateConsumer, tableGroup, useQualifier, enabledFilters, onlyApplyLoadByKeyFilters, treatAsDeclarations, creationState);
    }
    
    default boolean hasWhereRestrictions() {
        return this.getEntityPersister().hasWhereRestrictions();
    }
    
    default void applyWhereRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final SqlAstCreationState creationState) {
        this.getEntityPersister().applyWhereRestrictions(predicateConsumer, tableGroup, useQualifier, creationState);
    }
    
    @Internal
    EntityPersister getEntityPersister();
    
    @Deprecated
    default String getContributor() {
        return "orm";
    }
    
    default String getPartName() {
        return this.getEntityName();
    }
    
    default String getRootPathName() {
        return this.getEntityName();
    }
    
    public interface ConstraintOrderedTableConsumer
    {
        void consume(final String p0, final Supplier<Consumer<SelectableConsumer>> p1);
    }
}
