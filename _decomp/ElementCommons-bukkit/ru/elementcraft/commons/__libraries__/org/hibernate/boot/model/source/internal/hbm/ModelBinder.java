// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitUniqueKeyNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.AnnotatedJoinColumns;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.FkSecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.ImplicitColumnNamingSecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementSourceManyToAny;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementSourceManyToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementSourceEmbedded;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementSourceBasic;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.CollectionIdSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IdentifierCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeKeySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Backref;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitCollectionTableNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.GeneratorCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeMapKeyManyToAnySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitMapKeyColumnNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeMapKeyManyToManySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeMapKeySourceEmbedded;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeMapKeySourceBasic;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitIndexColumnNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementSourceOneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeSequentialIndexSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IndexBackref;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IndexedCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.DenormalizedTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitEntityNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.TableSpecificationSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EmbeddableSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal.GeneratedGeneration;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.CascadeStyleSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.FallbackBeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CustomType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitAnyKeyColumnNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitAnyDiscriminatorColumnNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AnyMappingSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ForeignKeyDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.SimpleToOneFkSecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ColumnSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AbstractSingleColumnStandardBasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.InLineViewSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.TableSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.Orderable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.Sortable;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PrimitiveArray;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeSourceArray;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IdentifierBag;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Bag;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.NaturalIdUniqueKeyBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AttributeContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSourceAny;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSourceOneToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSourceManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSourceEmbedded;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSourceBasic;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SecondaryTableSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitDiscriminatorColumnNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.VersionAttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal.SourceGeneration;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitBasicColumnNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.IdentifierSourceNonAggregatedComposite;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.CompositeIdentifierSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.IdentifierSourceAggregatedComposite;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.EntityNaming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitIdentifierColumnNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.IdentifierSourceSimple;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UnionSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.LocalMetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.DependantValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.JoinedSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Subclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SingleTableSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.IdentifiableTypeSource;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.FilterSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNamedNativeQueryType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNamedQueryType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.Caching;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SortableValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EntitySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ObjectNameNormalizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class ModelBinder
{
    private static final CoreMessageLogger log;
    private final MetadataBuildingContext metadataBuildingContext;
    private final Database database;
    private final ObjectNameNormalizer objectNameNormalizer;
    private final ImplicitNamingStrategy implicitNamingStrategy;
    private final RelationalObjectBinder relationalObjectBinder;
    private static final String ID_MAPPER_PATH_PART = "<_identifierMapper>";
    
    public static ModelBinder prepare(final MetadataBuildingContext context) {
        return new ModelBinder(context);
    }
    
    public ModelBinder(final MetadataBuildingContext context) {
        this.metadataBuildingContext = context;
        this.database = context.getMetadataCollector().getDatabase();
        this.objectNameNormalizer = new ObjectNameNormalizer() {
            @Override
            protected MetadataBuildingContext getBuildingContext() {
                return context;
            }
        };
        this.implicitNamingStrategy = context.getBuildingOptions().getImplicitNamingStrategy();
        this.relationalObjectBinder = new RelationalObjectBinder(context);
    }
    
    @Remove
    @Deprecated(since = "6.2")
    public static boolean useEntityWhereClauseForCollections(final MetadataBuildingContext buildingContext) {
        final Object explicitSetting = buildingContext.getBuildingOptions().getServiceRegistry().requireService(ConfigurationService.class).getSettings().get("hibernate.use_entity_where_clause_for_collections");
        if (explicitSetting != null) {
            DeprecationLogger.DEPRECATION_LOGGER.deprecatedSettingNoReplacement("hibernate.use_entity_where_clause_for_collections");
            return ConfigurationHelper.toBoolean(explicitSetting, true);
        }
        return true;
    }
    
    public void bindEntityHierarchy(final EntityHierarchySourceImpl hierarchySource) {
        final RootClass rootEntityDescriptor = new RootClass(hierarchySource.getRootEntityMappingDocument());
        this.bindRootEntity(hierarchySource, rootEntityDescriptor);
        hierarchySource.getRoot().getLocalMetadataBuildingContext().getMetadataCollector().addEntityBinding(rootEntityDescriptor);
        switch (hierarchySource.getHierarchyInheritanceType()) {
            case DISCRIMINATED: {
                this.bindDiscriminatorSubclassEntities(hierarchySource.getRoot(), rootEntityDescriptor);
                break;
            }
            case JOINED: {
                this.bindJoinedSubclassEntities(hierarchySource.getRoot(), rootEntityDescriptor);
                break;
            }
            case UNION: {
                this.bindUnionSubclassEntities(hierarchySource.getRoot(), rootEntityDescriptor);
                break;
            }
        }
    }
    
    private void bindRootEntity(final EntityHierarchySourceImpl hierarchySource, final RootClass rootEntityDescriptor) {
        final MappingDocument mappingDocument = hierarchySource.getRoot().sourceMappingDocument();
        this.bindBasicEntityValues(mappingDocument, hierarchySource.getRoot(), rootEntityDescriptor);
        final Table primaryTable = this.bindEntityTableSpecification(mappingDocument, hierarchySource.getRoot().getPrimaryTable(), null, hierarchySource.getRoot(), rootEntityDescriptor);
        rootEntityDescriptor.setTable(primaryTable);
        if (ModelBinder.log.isDebugEnabled()) {
            ModelBinder.log.debugf("Mapping class: %s -> %s", rootEntityDescriptor.getEntityName(), primaryTable.getName());
        }
        rootEntityDescriptor.setOptimisticLockStyle(hierarchySource.getOptimisticLockStyle());
        rootEntityDescriptor.setMutable(hierarchySource.isMutable());
        rootEntityDescriptor.setWhere(hierarchySource.getWhere());
        rootEntityDescriptor.setExplicitPolymorphism(hierarchySource.isExplicitPolymorphism());
        this.bindEntityIdentifier(mappingDocument, hierarchySource, rootEntityDescriptor);
        if (hierarchySource.getVersionAttributeSource() != null) {
            this.bindEntityVersion(mappingDocument, hierarchySource, rootEntityDescriptor);
        }
        if (hierarchySource.getDiscriminatorSource() != null) {
            this.bindEntityDiscriminator(mappingDocument, hierarchySource, rootEntityDescriptor);
        }
        this.applyCaching(mappingDocument, hierarchySource.getCaching(), rootEntityDescriptor);
        if (rootEntityDescriptor.getIdentifier() instanceof SortableValue) {
            ((SortableValue)rootEntityDescriptor.getIdentifier()).sortProperties();
        }
        rootEntityDescriptor.createPrimaryKey();
        this.bindAllEntityAttributes(mappingDocument, hierarchySource.getRoot(), rootEntityDescriptor);
        if (hierarchySource.getNaturalIdCaching() != null && hierarchySource.getNaturalIdCaching().getRequested() == TruthValue.TRUE) {
            rootEntityDescriptor.setNaturalIdCacheRegionName(hierarchySource.getNaturalIdCaching().getRegion());
        }
    }
    
    private void applyCaching(final MappingDocument mappingDocument, final Caching caching, final RootClass rootEntityDescriptor) {
        if (isCacheEnabled(mappingDocument, caching)) {
            rootEntityDescriptor.setCacheConcurrencyStrategy(getConcurrencyStrategy(mappingDocument, caching).getExternalName());
            rootEntityDescriptor.setCacheRegionName((caching == null) ? null : caching.getRegion());
            rootEntityDescriptor.setLazyPropertiesCacheable(caching == null || caching.isCacheLazyProperties());
            rootEntityDescriptor.setCached(true);
        }
    }
    
    private static AccessType getConcurrencyStrategy(final MappingDocument mappingDocument, final Caching caching) {
        return (caching == null || caching.getAccessType() == null) ? mappingDocument.getBuildingOptions().getImplicitCacheAccessType() : caching.getAccessType();
    }
    
    private static boolean isCacheEnabled(final MappingDocument mappingDocument, final Caching caching) {
        switch (mappingDocument.getBuildingOptions().getSharedCacheMode()) {
            case UNSPECIFIED:
            case ENABLE_SELECTIVE: {
                return caching != null && caching.getRequested().toBoolean(false);
            }
            case NONE: {
                return false;
            }
            case ALL: {
                return true;
            }
            case DISABLE_SELECTIVE: {
                return caching == null || caching.getRequested().toBoolean(true);
            }
            default: {
                throw new AssertionFailure("unknown SharedCacheMode");
            }
        }
    }
    
    private void bindEntityIdentifier(final MappingDocument mappingDocument, final EntityHierarchySourceImpl hierarchySource, final RootClass rootEntityDescriptor) {
        switch (hierarchySource.getIdentifierSource().getNature()) {
            case SIMPLE: {
                this.bindSimpleEntityIdentifier(mappingDocument, hierarchySource, rootEntityDescriptor);
                break;
            }
            case AGGREGATED_COMPOSITE: {
                this.bindAggregatedCompositeEntityIdentifier(mappingDocument, hierarchySource, rootEntityDescriptor);
                break;
            }
            case NON_AGGREGATED_COMPOSITE: {
                this.bindNonAggregatedCompositeEntityIdentifier(mappingDocument, hierarchySource, rootEntityDescriptor);
                break;
            }
            default: {
                throw new MappingException(String.format(Locale.ENGLISH, "Unexpected entity identifier nature [%s] for entity %s", hierarchySource.getIdentifierSource().getNature(), hierarchySource.getRoot().getEntityNamingSource().getEntityName()), mappingDocument.getOrigin());
            }
        }
    }
    
    private void bindBasicEntityValues(final MappingDocument sourceDocument, final AbstractEntitySourceImpl entitySource, final PersistentClass entityDescriptor) {
        entityDescriptor.setEntityName(entitySource.getEntityNamingSource().getEntityName());
        entityDescriptor.setJpaEntityName(entitySource.getEntityNamingSource().getJpaEntityName());
        entityDescriptor.setClassName(entitySource.getEntityNamingSource().getClassName());
        entityDescriptor.setDiscriminatorValue((entitySource.getDiscriminatorMatchValue() != null) ? entitySource.getDiscriminatorMatchValue() : entityDescriptor.getEntityName());
        if (StringHelper.isNotEmpty(entitySource.getProxy())) {
            final String qualifiedProxyName = sourceDocument.qualifyClassName(entitySource.getProxy());
            entityDescriptor.setProxyInterfaceName(qualifiedProxyName);
            entityDescriptor.setLazy(true);
        }
        else if (entitySource.isLazy()) {
            entityDescriptor.setProxyInterfaceName(entityDescriptor.getClassName());
            entityDescriptor.setLazy(true);
        }
        else {
            entityDescriptor.setProxyInterfaceName(null);
            entityDescriptor.setLazy(false);
        }
        entityDescriptor.setAbstract(entitySource.isAbstract());
        sourceDocument.getMetadataCollector().addImport(entitySource.getEntityNamingSource().getEntityName(), entitySource.getEntityNamingSource().getEntityName());
        if (sourceDocument.getMappingDefaults().isAutoImportEnabled() && entitySource.getEntityNamingSource().getEntityName().indexOf(46) > 0) {
            sourceDocument.getMetadataCollector().addImport(StringHelper.unqualify(entitySource.getEntityNamingSource().getEntityName()), entitySource.getEntityNamingSource().getEntityName());
        }
        entityDescriptor.setDynamicInsert(entitySource.isDynamicInsert());
        entityDescriptor.setDynamicUpdate(entitySource.isDynamicUpdate());
        entityDescriptor.setBatchSize(entitySource.getBatchSize());
        entityDescriptor.setSelectBeforeUpdate(entitySource.isSelectBeforeUpdate());
        if (StringHelper.isNotEmpty(entitySource.getCustomPersisterClassName())) {
            try {
                entityDescriptor.setEntityPersisterClass(sourceDocument.getBootstrapContext().getClassLoaderAccess().classForName(entitySource.getCustomPersisterClassName()));
            }
            catch (final ClassLoadingException e) {
                throw new MappingException(String.format(Locale.ENGLISH, "Unable to load specified persister class : %s", entitySource.getCustomPersisterClassName()), e, sourceDocument.getOrigin());
            }
        }
        bindCustomSql(entitySource, entityDescriptor);
        final JdbcEnvironment jdbcEnvironment = sourceDocument.getMetadataCollector().getDatabase().getJdbcEnvironment();
        for (final String tableName : entitySource.getSynchronizedTableNames()) {
            final Identifier physicalTableName = sourceDocument.getBuildingOptions().getPhysicalNamingStrategy().toPhysicalTableName(jdbcEnvironment.getIdentifierHelper().toIdentifier(tableName), jdbcEnvironment);
            entityDescriptor.addSynchronizedTable(physicalTableName.render(jdbcEnvironment.getDialect()));
        }
        for (final FilterSource filterSource : entitySource.getFilterSources()) {
            String condition = filterSource.getCondition();
            if (condition == null) {
                final FilterDefinition filterDefinition = sourceDocument.getMetadataCollector().getFilterDefinition(filterSource.getName());
                if (filterDefinition != null) {
                    condition = filterDefinition.getDefaultFilterCondition();
                }
            }
            entityDescriptor.addFilter(filterSource.getName(), condition, filterSource.shouldAutoInjectAliases(), filterSource.getAliasToTableMap(), filterSource.getAliasToEntityMap());
        }
        for (JaxbHbmNamedQueryType namedQuery : entitySource.getNamedQueries()) {
            NamedQueryBinder.processNamedQuery((HbmLocalMetadataBuildingContext)sourceDocument, namedQuery, entitySource.getEntityNamingSource().getEntityName());
        }
        for (JaxbHbmNamedNativeQueryType namedQuery2 : entitySource.getNamedNativeQueries()) {
            NamedQueryBinder.processNamedNativeQuery((HbmLocalMetadataBuildingContext)sourceDocument, namedQuery2, entitySource.getEntityNamingSource().getEntityName());
        }
        entityDescriptor.setMetaAttributes(entitySource.getToolingHintContext().getMetaAttributeMap());
    }
    
    private void bindDiscriminatorSubclassEntities(final AbstractEntitySourceImpl entitySource, final PersistentClass superEntityDescriptor) {
        for (final IdentifiableTypeSource subType : entitySource.getSubTypes()) {
            final SingleTableSubclass subEntityDescriptor = new SingleTableSubclass(superEntityDescriptor, this.metadataBuildingContext);
            subEntityDescriptor.setCached(superEntityDescriptor.isCached());
            this.bindDiscriminatorSubclassEntity((SubclassEntitySourceImpl)subType, subEntityDescriptor);
            superEntityDescriptor.addSubclass(subEntityDescriptor);
            entitySource.getLocalMetadataBuildingContext().getMetadataCollector().addEntityBinding(subEntityDescriptor);
        }
    }
    
    private void bindDiscriminatorSubclassEntity(final SubclassEntitySourceImpl entitySource, final SingleTableSubclass entityDescriptor) {
        this.bindBasicEntityValues(entitySource.sourceMappingDocument(), entitySource, entityDescriptor);
        final String superEntityName = ((EntitySource)entitySource.getSuperType()).getEntityNamingSource().getEntityName();
        final InFlightMetadataCollector.EntityTableXref superEntityTableXref = entitySource.getLocalMetadataBuildingContext().getMetadataCollector().getEntityTableXref(superEntityName);
        if (superEntityTableXref == null) {
            throw new MappingException(String.format(Locale.ENGLISH, "Unable to locate entity table xref for entity [%s] super-type [%s]", entityDescriptor.getEntityName(), superEntityName), entitySource.origin());
        }
        entitySource.getLocalMetadataBuildingContext().getMetadataCollector().addEntityTableXref(entitySource.getEntityNamingSource().getEntityName(), this.database.toIdentifier(entitySource.getLocalMetadataBuildingContext().getMetadataCollector().getLogicalTableName(entityDescriptor.getTable())), entityDescriptor.getTable(), superEntityTableXref);
        this.bindAllEntityAttributes(entitySource.sourceMappingDocument(), entitySource, entityDescriptor);
        this.bindDiscriminatorSubclassEntities(entitySource, entityDescriptor);
    }
    
    private void bindJoinedSubclassEntities(final AbstractEntitySourceImpl entitySource, final PersistentClass superEntityDescriptor) {
        for (final IdentifiableTypeSource subType : entitySource.getSubTypes()) {
            final JoinedSubclass subEntityDescriptor = new JoinedSubclass(superEntityDescriptor, this.metadataBuildingContext);
            subEntityDescriptor.setCached(superEntityDescriptor.isCached());
            this.bindJoinedSubclassEntity((JoinedSubclassEntitySourceImpl)subType, subEntityDescriptor);
            superEntityDescriptor.addSubclass(subEntityDescriptor);
            entitySource.getLocalMetadataBuildingContext().getMetadataCollector().addEntityBinding(subEntityDescriptor);
        }
    }
    
    private void bindJoinedSubclassEntity(final JoinedSubclassEntitySourceImpl entitySource, final JoinedSubclass entityDescriptor) {
        final MappingDocument mappingDocument = entitySource.sourceMappingDocument();
        this.bindBasicEntityValues(mappingDocument, entitySource, entityDescriptor);
        final Table primaryTable = this.bindEntityTableSpecification(mappingDocument, entitySource.getPrimaryTable(), null, entitySource, entityDescriptor);
        entityDescriptor.setTable(primaryTable);
        if (ModelBinder.log.isDebugEnabled()) {
            ModelBinder.log.debugf("Mapping joined-subclass: %s -> %s", entityDescriptor.getEntityName(), primaryTable.getName());
        }
        final DependantValue keyBinding = new DependantValue(mappingDocument, primaryTable, entityDescriptor.getIdentifier());
        if (mappingDocument.getBuildingOptions().useNationalizedCharacterData()) {
            keyBinding.makeNationalized();
        }
        entityDescriptor.setKey(keyBinding);
        keyBinding.setCascadeDeleteEnabled(entitySource.isCascadeDeleteEnabled());
        this.relationalObjectBinder.bindColumns(mappingDocument, entitySource.getPrimaryKeyColumnSources(), keyBinding, false, new RelationalObjectBinder.ColumnNamingDelegate() {
            int count = 0;
            
            @Override
            public Identifier determineImplicitName(final LocalMetadataBuildingContext context) {
                return primaryTable.getPrimaryKey().getColumn(this.count++).getNameIdentifier(ModelBinder.this.metadataBuildingContext);
            }
        });
        keyBinding.sortProperties();
        keyBinding.setForeignKeyName(entitySource.getExplicitForeignKeyName());
        entityDescriptor.createPrimaryKey();
        entityDescriptor.createForeignKey();
        this.bindAllEntityAttributes(entitySource.sourceMappingDocument(), entitySource, entityDescriptor);
        this.bindJoinedSubclassEntities(entitySource, entityDescriptor);
    }
    
    private void bindUnionSubclassEntities(final EntitySource entitySource, final PersistentClass superEntityDescriptor) {
        for (final IdentifiableTypeSource subType : entitySource.getSubTypes()) {
            final UnionSubclass subEntityDescriptor = new UnionSubclass(superEntityDescriptor, this.metadataBuildingContext);
            subEntityDescriptor.setCached(superEntityDescriptor.isCached());
            this.bindUnionSubclassEntity((SubclassEntitySourceImpl)subType, subEntityDescriptor);
            superEntityDescriptor.addSubclass(subEntityDescriptor);
            entitySource.getLocalMetadataBuildingContext().getMetadataCollector().addEntityBinding(subEntityDescriptor);
        }
    }
    
    private void bindUnionSubclassEntity(final SubclassEntitySourceImpl entitySource, final UnionSubclass entityDescriptor) {
        final MappingDocument mappingDocument = entitySource.sourceMappingDocument();
        this.bindBasicEntityValues(mappingDocument, entitySource, entityDescriptor);
        final Table primaryTable = this.bindEntityTableSpecification(mappingDocument, entitySource.getPrimaryTable(), entityDescriptor.getSuperclass().getTable(), entitySource, entityDescriptor);
        entityDescriptor.setTable(primaryTable);
        if (ModelBinder.log.isDebugEnabled()) {
            ModelBinder.log.debugf("Mapping union-subclass: %s -> %s", entityDescriptor.getEntityName(), primaryTable.getName());
        }
        this.bindAllEntityAttributes(entitySource.sourceMappingDocument(), entitySource, entityDescriptor);
        this.bindUnionSubclassEntities(entitySource, entityDescriptor);
    }
    
    private void bindSimpleEntityIdentifier(final MappingDocument sourceDocument, final EntityHierarchySourceImpl hierarchySource, final RootClass rootEntityDescriptor) {
        final IdentifierSourceSimple idSource = (IdentifierSourceSimple)hierarchySource.getIdentifierSource();
        final BasicValue idValue = new BasicValue(sourceDocument, rootEntityDescriptor.getTable());
        rootEntityDescriptor.setIdentifier(idValue);
        bindSimpleValueType(sourceDocument, idSource.getIdentifierAttributeSource().getTypeInformation(), idValue);
        final String propertyName = idSource.getIdentifierAttributeSource().getName();
        if (propertyName == null || !rootEntityDescriptor.hasPojoRepresentation()) {
            if (!idValue.isTypeSpecified()) {
                throw new MappingException("must specify an identifier type: " + rootEntityDescriptor.getEntityName(), sourceDocument.getOrigin());
            }
        }
        else {
            idValue.setTypeUsingReflection(rootEntityDescriptor.getClassName(), propertyName);
        }
        this.relationalObjectBinder.bindColumnsAndFormulas(sourceDocument, ((RelationalValueSourceContainer)idSource.getIdentifierAttributeSource()).getRelationalValueSources(), idValue, false, context -> {
            context.getBuildingOptions().getImplicitNamingStrategy().determineIdentifierColumnName(new ImplicitIdentifierColumnNameSource() {
                final /* synthetic */ EntityHierarchySourceImpl val$hierarchySource;
                final /* synthetic */ IdentifierSourceSimple val$idSource;
                final /* synthetic */ LocalMetadataBuildingContext val$context;
                
                @Override
                public EntityNaming getEntityNaming() {
                    return this.val$hierarchySource.getRoot().getEntityNamingSource();
                }
                
                @Override
                public AttributePath getIdentifierAttributePath() {
                    return this.val$idSource.getIdentifierAttributeSource().getAttributePath();
                }
                
                @Override
                public MetadataBuildingContext getBuildingContext() {
                    return this.val$context;
                }
            });
            return this.database.toIdentifier(propertyName);
        });
        if (propertyName != null) {
            final Property prop = new Property();
            prop.setValue(idValue);
            this.bindProperty(sourceDocument, idSource.getIdentifierAttributeSource(), prop);
            rootEntityDescriptor.setIdentifierProperty(prop);
            rootEntityDescriptor.setDeclaredIdentifierProperty(prop);
        }
        this.makeIdentifier(sourceDocument, idSource.getIdentifierGeneratorDescriptor(), idSource.getUnsavedValue(), idValue);
    }
    
    private void makeIdentifier(final MappingDocument sourceDocument, final IdentifierGeneratorDefinition generator, final String unsavedValue, final SimpleValue identifierValue) {
        if (generator != null) {
            final Map<String, Object> params = new HashMap<String, Object>();
            String generatorName = generator.getStrategy();
            final IdentifierGeneratorDefinition generatorDef = sourceDocument.getMetadataCollector().getIdentifierGenerator(generatorName);
            if (generatorDef != null) {
                generatorName = generatorDef.getStrategy();
                params.putAll(generatorDef.getParameters());
            }
            identifierValue.setIdentifierGeneratorStrategy(generatorName);
            params.put("identifier_normalizer", this.objectNameNormalizer);
            params.putAll(generator.getParameters());
            identifierValue.setIdentifierGeneratorParameters(params);
        }
        if (StringHelper.isNotEmpty(unsavedValue)) {
            identifierValue.setNullValue(unsavedValue);
        }
        else if ("assigned".equals(identifierValue.getIdentifierGeneratorStrategy())) {
            identifierValue.setNullValue("undefined");
        }
        else {
            identifierValue.setNullValue(null);
        }
    }
    
    private void bindAggregatedCompositeEntityIdentifier(final MappingDocument mappingDocument, final EntityHierarchySourceImpl hierarchySource, final RootClass rootEntityDescriptor) {
        final IdentifierSourceAggregatedComposite identifierSource = (IdentifierSourceAggregatedComposite)hierarchySource.getIdentifierSource();
        final Component cid = new Component(mappingDocument, rootEntityDescriptor);
        cid.setKey(true);
        rootEntityDescriptor.setIdentifier(cid);
        final String idClassName = this.extractIdClassName(identifierSource);
        final String idPropertyName = identifierSource.getIdentifierAttributeSource().getName();
        final String pathPart = (idPropertyName == null) ? "<id>" : idPropertyName;
        this.bindComponent(mappingDocument, hierarchySource.getRoot().getAttributeRoleBase().append(pathPart).getFullPath(), identifierSource.getEmbeddableSource(), cid, idClassName, rootEntityDescriptor.getClassName(), idPropertyName, idPropertyName == null, idClassName == null && idPropertyName == null, identifierSource.getEmbeddableSource().isDynamic());
        this.finishBindingCompositeIdentifier(mappingDocument, rootEntityDescriptor, identifierSource, cid, idPropertyName);
    }
    
    private String extractIdClassName(final IdentifierSourceAggregatedComposite identifierSource) {
        if (identifierSource.getEmbeddableSource().getTypeDescriptor() == null) {
            return null;
        }
        return identifierSource.getEmbeddableSource().getTypeDescriptor().getName();
    }
    
    private void bindNonAggregatedCompositeEntityIdentifier(final MappingDocument mappingDocument, final EntityHierarchySourceImpl hierarchySource, final RootClass rootEntityDescriptor) {
        final IdentifierSourceNonAggregatedComposite identifierSource = (IdentifierSourceNonAggregatedComposite)hierarchySource.getIdentifierSource();
        final Component cid = new Component(mappingDocument, rootEntityDescriptor);
        cid.setKey(true);
        rootEntityDescriptor.setIdentifier(cid);
        final String idClassName = this.extractIdClassName(identifierSource);
        this.bindComponent(mappingDocument, hierarchySource.getRoot().getAttributeRoleBase().append("<id>").getFullPath(), identifierSource.getEmbeddableSource(), cid, idClassName, rootEntityDescriptor.getClassName(), null, true, idClassName == null, false);
        if (idClassName != null) {
            final Component mapper = new Component(mappingDocument, rootEntityDescriptor);
            this.bindComponent(mappingDocument, hierarchySource.getRoot().getAttributeRoleBase().append("<_identifierMapper>").getFullPath(), identifierSource.getEmbeddableSource(), mapper, rootEntityDescriptor.getClassName(), null, null, true, true, false);
            rootEntityDescriptor.setIdentifierMapper(mapper);
            rootEntityDescriptor.setDeclaredIdentifierMapper(mapper);
            final Property property = new Property();
            property.setName("_identifierMapper");
            property.setUpdateable(false);
            property.setInsertable(false);
            property.setValue(mapper);
            property.setPropertyAccessorName("embedded");
            rootEntityDescriptor.addProperty(property);
        }
        this.finishBindingCompositeIdentifier(mappingDocument, rootEntityDescriptor, identifierSource, cid, null);
    }
    
    private String extractIdClassName(final IdentifierSourceNonAggregatedComposite identifierSource) {
        if (identifierSource.getIdClassSource() == null) {
            return null;
        }
        if (identifierSource.getIdClassSource().getTypeDescriptor() == null) {
            return null;
        }
        return identifierSource.getIdClassSource().getTypeDescriptor().getName();
    }
    
    private void finishBindingCompositeIdentifier(final MappingDocument sourceDocument, final RootClass rootEntityDescriptor, final CompositeIdentifierSource identifierSource, final Component cid, final String propertyName) {
        if (propertyName == null) {
            rootEntityDescriptor.setEmbeddedIdentifier(cid.isEmbedded());
            if (cid.isEmbedded()) {
                cid.setDynamic(!rootEntityDescriptor.hasPojoRepresentation());
            }
        }
        else {
            final Property prop = new Property();
            prop.setValue(cid);
            this.bindProperty(sourceDocument, ((IdentifierSourceAggregatedComposite)identifierSource).getIdentifierAttributeSource(), prop);
            rootEntityDescriptor.setIdentifierProperty(prop);
            rootEntityDescriptor.setDeclaredIdentifierProperty(prop);
        }
        this.makeIdentifier(sourceDocument, identifierSource.getIdentifierGeneratorDescriptor(), null, cid);
    }
    
    private void bindEntityVersion(final MappingDocument sourceDocument, final EntityHierarchySourceImpl hierarchySource, final RootClass rootEntityDescriptor) {
        final VersionAttributeSource versionAttributeSource = hierarchySource.getVersionAttributeSource();
        final BasicValue versionValue = new BasicValue(sourceDocument, rootEntityDescriptor.getTable());
        versionValue.makeVersion();
        bindSimpleValueType(sourceDocument, versionAttributeSource.getTypeInformation(), versionValue);
        this.relationalObjectBinder.bindColumnsAndFormulas(sourceDocument, versionAttributeSource.getRelationalValueSources(), versionValue, false, context -> this.implicitNamingStrategy.determineBasicColumnName(versionAttributeSource));
        final Property property = new Property();
        property.setValue(versionValue);
        this.bindProperty(sourceDocument, versionAttributeSource, property);
        if (versionAttributeSource.getUnsavedValue() != null) {
            versionValue.setNullValue(versionAttributeSource.getUnsavedValue());
        }
        else {
            versionValue.setNullValue("undefined");
        }
        if (versionAttributeSource.getSource().equals("db")) {
            property.setValueGeneratorCreator(context -> new SourceGeneration(SourceType.DB, property.getType().getReturnedClass(), context));
        }
        rootEntityDescriptor.setVersion(property);
        rootEntityDescriptor.setDeclaredVersion(property);
        rootEntityDescriptor.addProperty(property);
    }
    
    private void bindEntityDiscriminator(final MappingDocument sourceDocument, final EntityHierarchySourceImpl hierarchySource, final RootClass rootEntityDescriptor) {
        final BasicValue discriminatorValue = new BasicValue(sourceDocument, rootEntityDescriptor.getTable());
        rootEntityDescriptor.setDiscriminator(discriminatorValue);
        String typeName = hierarchySource.getDiscriminatorSource().getExplicitHibernateTypeName();
        if (typeName == null) {
            typeName = "string";
        }
        bindSimpleValueType(sourceDocument, new HibernateTypeSourceImpl(typeName), discriminatorValue);
        this.relationalObjectBinder.bindColumnOrFormula(sourceDocument, hierarchySource.getDiscriminatorSource().getDiscriminatorRelationalValueSource(), discriminatorValue, false, context -> this.implicitNamingStrategy.determineDiscriminatorColumnName(hierarchySource.getDiscriminatorSource()));
        rootEntityDescriptor.setPolymorphic(true);
        rootEntityDescriptor.setDiscriminatorInsertable(hierarchySource.getDiscriminatorSource().isInserted());
        final boolean force = hierarchySource.getDiscriminatorSource().isForced() || sourceDocument.getBuildingOptions().shouldImplicitlyForceDiscriminatorInSelect();
        rootEntityDescriptor.setForceDiscriminator(force);
    }
    
    private void bindAllEntityAttributes(final MappingDocument mappingDocument, final EntitySource entitySource, final PersistentClass entityDescriptor) {
        final InFlightMetadataCollector.EntityTableXref entityTableXref = mappingDocument.getMetadataCollector().getEntityTableXref(entityDescriptor.getEntityName());
        if (entityTableXref == null) {
            throw new AssertionFailure(String.format(Locale.ENGLISH, "Unable to locate EntityTableXref for entity [%s] : %s", entityDescriptor.getEntityName(), mappingDocument.getOrigin()));
        }
        for (final SecondaryTableSource secondaryTableSource : entitySource.getSecondaryTableMap().values()) {
            final Join secondaryTableJoin = new Join();
            secondaryTableJoin.setPersistentClass(entityDescriptor);
            this.bindSecondaryTable(mappingDocument, secondaryTableSource, secondaryTableJoin, entityTableXref);
            entityDescriptor.addJoin(secondaryTableJoin);
        }
        for (final AttributeSource attributeSource : entitySource.attributeSources()) {
            if (attributeSource instanceof PluralAttributeSource) {
                final Property attribute = this.createPluralAttribute(mappingDocument, (PluralAttributeSource)attributeSource, entityDescriptor);
                attribute.setOptional(true);
                entityDescriptor.addProperty(attribute);
            }
            else if (attributeSource instanceof SingularAttributeSourceBasic) {
                final SingularAttributeSourceBasic basicAttributeSource = (SingularAttributeSourceBasic)attributeSource;
                final Identifier tableName = this.determineTable(mappingDocument, basicAttributeSource.getName(), basicAttributeSource);
                final Join secondaryTableJoin2 = entityTableXref.locateJoin(tableName);
                Table table;
                AttributeContainer attributeContainer;
                if (secondaryTableJoin2 == null) {
                    table = entityDescriptor.getTable();
                    attributeContainer = entityDescriptor;
                }
                else {
                    table = secondaryTableJoin2.getTable();
                    attributeContainer = secondaryTableJoin2;
                }
                final Property attribute2 = this.createBasicAttribute(mappingDocument, basicAttributeSource, new BasicValue(mappingDocument, table), entityDescriptor.getClassName());
                attribute2.setOptional(isOptional(secondaryTableJoin2, attribute2));
                attributeContainer.addProperty(attribute2);
                this.handleNaturalIdBinding(mappingDocument, entityDescriptor, attribute2, basicAttributeSource.getNaturalIdMutability());
            }
            else if (attributeSource instanceof SingularAttributeSourceEmbedded) {
                final SingularAttributeSourceEmbedded embeddedAttributeSource = (SingularAttributeSourceEmbedded)attributeSource;
                final Identifier tableName = this.determineTable(mappingDocument, embeddedAttributeSource);
                final Join secondaryTableJoin2 = entityTableXref.locateJoin(tableName);
                Table table;
                AttributeContainer attributeContainer;
                if (secondaryTableJoin2 == null) {
                    table = entityDescriptor.getTable();
                    attributeContainer = entityDescriptor;
                }
                else {
                    table = secondaryTableJoin2.getTable();
                    attributeContainer = secondaryTableJoin2;
                }
                final Property attribute2 = this.createEmbeddedAttribute(mappingDocument, (SingularAttributeSourceEmbedded)attributeSource, new Component(mappingDocument, table, entityDescriptor), entityDescriptor.getClassName());
                attribute2.setOptional(isOptional(secondaryTableJoin2, attribute2));
                attributeContainer.addProperty(attribute2);
                this.handleNaturalIdBinding(mappingDocument, entityDescriptor, attribute2, embeddedAttributeSource.getNaturalIdMutability());
            }
            else if (attributeSource instanceof SingularAttributeSourceManyToOne) {
                final SingularAttributeSourceManyToOne manyToOneAttributeSource = (SingularAttributeSourceManyToOne)attributeSource;
                final Identifier tableName = this.determineTable(mappingDocument, manyToOneAttributeSource.getName(), manyToOneAttributeSource);
                final Join secondaryTableJoin2 = entityTableXref.locateJoin(tableName);
                Table table;
                AttributeContainer attributeContainer;
                if (secondaryTableJoin2 == null) {
                    table = entityDescriptor.getTable();
                    attributeContainer = entityDescriptor;
                }
                else {
                    table = secondaryTableJoin2.getTable();
                    attributeContainer = secondaryTableJoin2;
                }
                final Property attribute2 = this.createManyToOneAttribute(mappingDocument, manyToOneAttributeSource, new ManyToOne(mappingDocument, table), entityDescriptor.getClassName());
                attribute2.setOptional(isOptional(secondaryTableJoin2, attribute2));
                attributeContainer.addProperty(attribute2);
                this.handleNaturalIdBinding(mappingDocument, entityDescriptor, attribute2, manyToOneAttributeSource.getNaturalIdMutability());
            }
            else if (attributeSource instanceof SingularAttributeSourceOneToOne) {
                final SingularAttributeSourceOneToOne oneToOneAttributeSource = (SingularAttributeSourceOneToOne)attributeSource;
                final Table table2 = entityDescriptor.getTable();
                final Property attribute3 = this.createOneToOneAttribute(mappingDocument, oneToOneAttributeSource, new OneToOne(mappingDocument, table2, entityDescriptor), entityDescriptor.getClassName());
                attribute3.setOptional(attribute3.getValue().isNullable());
                entityDescriptor.addProperty(attribute3);
                this.handleNaturalIdBinding(mappingDocument, entityDescriptor, attribute3, oneToOneAttributeSource.getNaturalIdMutability());
            }
            else {
                if (!(attributeSource instanceof SingularAttributeSourceAny)) {
                    continue;
                }
                final SingularAttributeSourceAny anyAttributeSource = (SingularAttributeSourceAny)attributeSource;
                final Identifier tableName = this.determineTable(mappingDocument, anyAttributeSource.getName(), anyAttributeSource.getKeySource().getRelationalValueSources());
                final Join secondaryTableJoin2 = entityTableXref.locateJoin(tableName);
                Table table;
                AttributeContainer attributeContainer;
                if (secondaryTableJoin2 == null) {
                    table = entityDescriptor.getTable();
                    attributeContainer = entityDescriptor;
                }
                else {
                    table = secondaryTableJoin2.getTable();
                    attributeContainer = secondaryTableJoin2;
                }
                final Property attribute2 = this.createAnyAssociationAttribute(mappingDocument, anyAttributeSource, new Any(mappingDocument, table), entityDescriptor.getEntityName());
                attribute2.setOptional(isOptional(secondaryTableJoin2, attribute2));
                attributeContainer.addProperty(attribute2);
                this.handleNaturalIdBinding(mappingDocument, entityDescriptor, attribute2, anyAttributeSource.getNaturalIdMutability());
            }
        }
    }
    
    private static boolean isOptional(final Join secondaryTableJoin, final Property attribute) {
        return (secondaryTableJoin != null && secondaryTableJoin.isOptional()) || attribute.getValue().isNullable();
    }
    
    private void handleNaturalIdBinding(final MappingDocument mappingDocument, final PersistentClass entityBinding, final Property attributeBinding, final NaturalIdMutability naturalIdMutability) {
        if (naturalIdMutability == NaturalIdMutability.NOT_NATURAL_ID) {
            return;
        }
        attributeBinding.setNaturalIdentifier(true);
        if (naturalIdMutability == NaturalIdMutability.IMMUTABLE) {
            attributeBinding.setUpdateable(false);
        }
        NaturalIdUniqueKeyBinder ukBinder = mappingDocument.getMetadataCollector().locateNaturalIdUniqueKeyBinder(entityBinding.getEntityName());
        if (ukBinder == null) {
            ukBinder = new NaturalIdUniqueKeyBinderImpl(mappingDocument, entityBinding);
            mappingDocument.getMetadataCollector().registerNaturalIdUniqueKeyBinder(entityBinding.getEntityName(), ukBinder);
        }
        ukBinder.addAttributeBinding(attributeBinding);
    }
    
    private Property createPluralAttribute(final MappingDocument sourceDocument, final PluralAttributeSource attributeSource, final PersistentClass entityDescriptor) {
        Collection collectionBinding;
        if (attributeSource instanceof PluralAttributeSourceListImpl) {
            collectionBinding = new List(sourceDocument, entityDescriptor);
            this.bindCollectionMetadata(sourceDocument, attributeSource, collectionBinding);
            this.registerSecondPass(new PluralAttributeListSecondPass(sourceDocument, (IndexedPluralAttributeSource)attributeSource, (List)collectionBinding), sourceDocument);
        }
        else if (attributeSource instanceof PluralAttributeSourceSetImpl) {
            collectionBinding = new Set(sourceDocument, entityDescriptor);
            this.bindCollectionMetadata(sourceDocument, attributeSource, collectionBinding);
            this.registerSecondPass(new PluralAttributeSetSecondPass(sourceDocument, attributeSource, collectionBinding), sourceDocument);
        }
        else if (attributeSource instanceof PluralAttributeSourceMapImpl) {
            collectionBinding = new ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map(sourceDocument, entityDescriptor);
            this.bindCollectionMetadata(sourceDocument, attributeSource, collectionBinding);
            this.registerSecondPass(new PluralAttributeMapSecondPass(sourceDocument, (IndexedPluralAttributeSource)attributeSource, (ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map)collectionBinding), sourceDocument);
        }
        else if (attributeSource instanceof PluralAttributeSourceBagImpl) {
            collectionBinding = new Bag(sourceDocument, entityDescriptor);
            this.bindCollectionMetadata(sourceDocument, attributeSource, collectionBinding);
            this.registerSecondPass(new PluralAttributeBagSecondPass(sourceDocument, attributeSource, collectionBinding), sourceDocument);
        }
        else if (attributeSource instanceof PluralAttributeSourceIdBagImpl) {
            collectionBinding = new IdentifierBag(sourceDocument, entityDescriptor);
            this.bindCollectionMetadata(sourceDocument, attributeSource, collectionBinding);
            this.registerSecondPass(new PluralAttributeIdBagSecondPass(sourceDocument, attributeSource, collectionBinding), sourceDocument);
        }
        else if (attributeSource instanceof PluralAttributeSourceArrayImpl) {
            final PluralAttributeSourceArray arraySource = (PluralAttributeSourceArray)attributeSource;
            collectionBinding = new Array(sourceDocument, entityDescriptor);
            this.bindCollectionMetadata(sourceDocument, attributeSource, collectionBinding);
            ((Array)collectionBinding).setElementClassName(sourceDocument.qualifyClassName(arraySource.getElementClass()));
            this.registerSecondPass(new PluralAttributeArraySecondPass(sourceDocument, arraySource, (Array)collectionBinding), sourceDocument);
        }
        else {
            if (!(attributeSource instanceof PluralAttributeSourcePrimitiveArrayImpl)) {
                throw new AssertionFailure("Unexpected PluralAttributeSource type : " + attributeSource.getClass().getName());
            }
            collectionBinding = new PrimitiveArray(sourceDocument, entityDescriptor);
            this.bindCollectionMetadata(sourceDocument, attributeSource, collectionBinding);
            this.registerSecondPass(new PluralAttributePrimitiveArraySecondPass(sourceDocument, (IndexedPluralAttributeSource)attributeSource, (PrimitiveArray)collectionBinding), sourceDocument);
        }
        sourceDocument.getMetadataCollector().addCollectionBinding(collectionBinding);
        final Property attribute = new Property();
        attribute.setValue(collectionBinding);
        this.bindProperty(sourceDocument, attributeSource, attribute);
        return attribute;
    }
    
    private void bindCollectionMetadata(final MappingDocument mappingDocument, final PluralAttributeSource source, final Collection binding) {
        binding.setRole(source.getAttributeRole().getFullPath());
        binding.setInverse(source.isInverse());
        binding.setMutable(source.isMutable());
        binding.setOptimisticLocked(source.isIncludedInOptimisticLocking());
        if (source.getCustomPersisterClassName() != null) {
            binding.setCollectionPersisterClass(mappingDocument.getBootstrapContext().getClassLoaderAccess().classForName(mappingDocument.qualifyClassName(source.getCustomPersisterClassName())));
        }
        this.applyCaching(mappingDocument, source.getCaching(), binding);
        String typeName = source.getTypeInformation().getName();
        final Map<Object, Object> typeParameters = new HashMap<Object, Object>();
        if (typeName != null) {
            final TypeDefinition typeDef = mappingDocument.getMetadataCollector().getTypeDefinition(typeName);
            if (typeDef != null) {
                typeName = typeDef.getTypeImplementorClass().getName();
                if (typeDef.getParameters() != null) {
                    typeParameters.putAll(typeDef.getParameters());
                }
            }
            else {
                typeName = mappingDocument.qualifyClassName(typeName);
            }
        }
        if (source.getTypeInformation().getParameters() != null) {
            typeParameters.putAll(source.getTypeInformation().getParameters());
        }
        binding.setTypeName(typeName);
        binding.setTypeParameters(typeParameters);
        if (source.getFetchCharacteristics().getFetchTiming() == FetchTiming.DELAYED) {
            binding.setLazy(true);
            binding.setExtraLazy(source.getFetchCharacteristics().isExtraLazy());
        }
        else {
            binding.setLazy(false);
        }
        switch (source.getFetchCharacteristics().getFetchStyle()) {
            case SELECT: {
                binding.setFetchMode(FetchMode.SELECT);
                break;
            }
            case JOIN: {
                binding.setFetchMode(FetchMode.JOIN);
                break;
            }
            case BATCH: {
                binding.setFetchMode(FetchMode.SELECT);
                binding.setBatchSize(source.getFetchCharacteristics().getBatchSize());
                break;
            }
            case SUBSELECT: {
                binding.setFetchMode(FetchMode.SELECT);
                binding.setSubselectLoadable(true);
                binding.getOwner().setSubselectLoadableCollections(true);
                break;
            }
            default: {
                throw new AssertionFailure("Unexpected FetchStyle : " + source.getFetchCharacteristics().getFetchStyle().name());
            }
        }
        for (final String name : source.getSynchronizedTableNames()) {
            binding.getSynchronizedTables().add(name);
        }
        binding.setLoaderName(source.getCustomLoaderName());
        if (source.getCustomSqlInsert() != null) {
            binding.setCustomSQLInsert(source.getCustomSqlInsert().getSql(), source.getCustomSqlInsert().isCallable(), source.getCustomSqlInsert().getCheckStyle());
        }
        if (source.getCustomSqlUpdate() != null) {
            binding.setCustomSQLUpdate(source.getCustomSqlUpdate().getSql(), source.getCustomSqlUpdate().isCallable(), source.getCustomSqlUpdate().getCheckStyle());
        }
        if (source.getCustomSqlDelete() != null) {
            binding.setCustomSQLDelete(source.getCustomSqlDelete().getSql(), source.getCustomSqlDelete().isCallable(), source.getCustomSqlDelete().getCheckStyle());
        }
        if (source.getCustomSqlDeleteAll() != null) {
            binding.setCustomSQLDeleteAll(source.getCustomSqlDeleteAll().getSql(), source.getCustomSqlDeleteAll().isCallable(), source.getCustomSqlDeleteAll().getCheckStyle());
        }
        if (source instanceof Sortable) {
            final Sortable sortable = (Sortable)source;
            if (sortable.isSorted()) {
                binding.setSorted(true);
                if (!sortable.getComparatorName().equals("natural")) {
                    binding.setComparatorClassName(sortable.getComparatorName());
                }
            }
            else {
                binding.setSorted(false);
            }
        }
        if (source instanceof Orderable && ((Orderable)source).isOrdered()) {
            binding.setOrderBy(((Orderable)source).getOrder());
        }
        final String cascadeStyle = source.getCascadeStyleName();
        if (cascadeStyle != null && cascadeStyle.contains("delete-orphan")) {
            binding.setOrphanDelete(true);
        }
        for (final FilterSource filterSource : source.getFilterSources()) {
            String condition = filterSource.getCondition();
            if (condition == null) {
                final FilterDefinition filterDefinition = mappingDocument.getMetadataCollector().getFilterDefinition(filterSource.getName());
                if (filterDefinition != null) {
                    condition = filterDefinition.getDefaultFilterCondition();
                }
            }
            binding.addFilter(filterSource.getName(), condition, filterSource.shouldAutoInjectAliases(), filterSource.getAliasToTableMap(), filterSource.getAliasToEntityMap());
        }
    }
    
    private void applyCaching(final MappingDocument mappingDocument, final Caching caching, final Collection collection) {
        if (isCacheEnabled(mappingDocument, caching)) {
            collection.setCacheConcurrencyStrategy(getConcurrencyStrategy(mappingDocument, caching).getExternalName());
            collection.setCacheRegionName((caching == null) ? null : caching.getRegion());
        }
    }
    
    private Identifier determineTable(final MappingDocument sourceDocument, final String attributeName, final RelationalValueSourceContainer relationalValueSourceContainer) {
        return this.determineTable(sourceDocument, attributeName, relationalValueSourceContainer.getRelationalValueSources());
    }
    
    private Identifier determineTable(final MappingDocument mappingDocument, final SingularAttributeSourceEmbedded embeddedAttributeSource) {
        Identifier tableName = null;
        for (final AttributeSource attributeSource : embeddedAttributeSource.getEmbeddableSource().attributeSources()) {
            Identifier determinedName;
            if (attributeSource instanceof RelationalValueSourceContainer) {
                determinedName = this.determineTable(mappingDocument, embeddedAttributeSource.getAttributeRole().getFullPath(), (RelationalValueSourceContainer)attributeSource);
            }
            else if (attributeSource instanceof SingularAttributeSourceEmbedded) {
                determinedName = this.determineTable(mappingDocument, (SingularAttributeSourceEmbedded)attributeSource);
            }
            else {
                if (!(attributeSource instanceof SingularAttributeSourceAny)) {
                    continue;
                }
                determinedName = this.determineTable(mappingDocument, attributeSource.getAttributeRole().getFullPath(), ((SingularAttributeSourceAny)attributeSource).getKeySource().getRelationalValueSources());
            }
            if (Objects.equals(tableName, determinedName)) {
                continue;
            }
            if (tableName != null) {
                throw new MappingException(String.format(Locale.ENGLISH, "Attribute [%s] referenced columns from multiple tables: %s, %s", embeddedAttributeSource.getAttributeRole().getFullPath(), tableName, determinedName), mappingDocument.getOrigin());
            }
            tableName = determinedName;
        }
        return tableName;
    }
    
    private Identifier determineTable(final MappingDocument mappingDocument, final String attributeName, final java.util.List<RelationalValueSource> relationalValueSources) {
        String tableName = null;
        for (final RelationalValueSource relationalValueSource : relationalValueSources) {
            if (Objects.equals(tableName, relationalValueSource.getContainingTableName())) {
                continue;
            }
            if (tableName != null) {
                throw new MappingException(String.format(Locale.ENGLISH, "Attribute [%s] referenced columns from multiple tables: %s, %s", attributeName, tableName, relationalValueSource.getContainingTableName()), mappingDocument.getOrigin());
            }
            tableName = relationalValueSource.getContainingTableName();
        }
        return this.database.toIdentifier(tableName);
    }
    
    private void bindSecondaryTable(final MappingDocument mappingDocument, final SecondaryTableSource secondaryTableSource, final Join secondaryTableJoin, final InFlightMetadataCollector.EntityTableXref entityTableXref) {
        final PersistentClass persistentClass = secondaryTableJoin.getPersistentClass();
        final Identifier catalogName = this.determineCatalogName(secondaryTableSource.getTableSource());
        final Identifier schemaName = this.determineSchemaName(secondaryTableSource.getTableSource());
        final Namespace namespace = this.database.locateNamespace(catalogName, schemaName);
        Identifier logicalTableName;
        Table secondaryTable;
        if (secondaryTableSource.getTableSource() instanceof TableSource) {
            final TableSource tableSource = (TableSource)secondaryTableSource.getTableSource();
            logicalTableName = this.database.toIdentifier(tableSource.getExplicitTableName());
            secondaryTable = namespace.locateTable(logicalTableName);
            if (secondaryTable == null) {
                secondaryTable = namespace.createTable(logicalTableName, identifier -> new Table(mappingDocument.getCurrentContributorName(), namespace, identifier, false));
            }
            else {
                secondaryTable.setAbstract(false);
            }
            secondaryTable.setComment(tableSource.getComment());
        }
        else {
            final InLineViewSource inLineViewSource = (InLineViewSource)secondaryTableSource.getTableSource();
            secondaryTable = new Table(this.metadataBuildingContext.getCurrentContributorName(), namespace, inLineViewSource.getSelectStatement(), false);
            logicalTableName = Identifier.toIdentifier(inLineViewSource.getLogicalName());
        }
        secondaryTableJoin.setTable(secondaryTable);
        entityTableXref.addSecondaryTable(mappingDocument, logicalTableName, secondaryTableJoin);
        bindCustomSql(secondaryTableSource, secondaryTableJoin);
        secondaryTableJoin.setInverse(secondaryTableSource.isInverse());
        secondaryTableJoin.setOptional(secondaryTableSource.isOptional());
        if (ModelBinder.log.isDebugEnabled()) {
            ModelBinder.log.debugf("Mapping entity secondary-table: %s -> %s", persistentClass.getEntityName(), secondaryTable.getName());
        }
        final DependantValue keyBinding = new DependantValue(mappingDocument, secondaryTable, persistentClass.getIdentifier());
        if (mappingDocument.getBuildingOptions().useNationalizedCharacterData()) {
            keyBinding.makeNationalized();
        }
        secondaryTableJoin.setKey(keyBinding);
        keyBinding.setCascadeDeleteEnabled(secondaryTableSource.isCascadeDeleteEnabled());
        this.relationalObjectBinder.bindColumns(mappingDocument, secondaryTableSource.getPrimaryKeyColumnSources(), keyBinding, secondaryTableSource.isOptional(), new RelationalObjectBinder.ColumnNamingDelegate() {
            int count = 0;
            
            @Override
            public Identifier determineImplicitName(final LocalMetadataBuildingContext context) {
                return entityTableXref.getPrimaryTable().getPrimaryKey().getColumn(this.count++).getNameIdentifier(ModelBinder.this.metadataBuildingContext);
            }
        });
        keyBinding.sortProperties();
        keyBinding.setForeignKeyName(secondaryTableSource.getExplicitForeignKeyName());
        if (secondaryTable.getSubselect() == null) {
            secondaryTableJoin.createPrimaryKey();
            secondaryTableJoin.createForeignKey();
        }
    }
    
    private Property createEmbeddedAttribute(final MappingDocument sourceDocument, final SingularAttributeSourceEmbedded embeddedSource, final Component componentBinding, final String containingClassName) {
        final String attributeName = embeddedSource.getName();
        this.bindComponent(sourceDocument, embeddedSource.getEmbeddableSource(), componentBinding, containingClassName, attributeName, embeddedSource.isVirtualAttribute());
        this.prepareValueTypeViaReflection(sourceDocument, componentBinding, componentBinding.getComponentClassName(), attributeName, embeddedSource.getAttributeRole());
        componentBinding.createForeignKey();
        final Property attribute = new Property();
        attribute.setValue(componentBinding);
        this.bindProperty(sourceDocument, embeddedSource, attribute);
        if (embeddedSource.isVirtualAttribute()) {
            attribute.setPropertyAccessorName("embedded");
        }
        return attribute;
    }
    
    private Property createBasicAttribute(final MappingDocument sourceDocument, final SingularAttributeSourceBasic attributeSource, final SimpleValue value, final String containingClassName) {
        final String attributeName = attributeSource.getName();
        bindSimpleValueType(sourceDocument, attributeSource.getTypeInformation(), value);
        this.relationalObjectBinder.bindColumnsAndFormulas(sourceDocument, attributeSource.getRelationalValueSources(), value, attributeSource.areValuesNullableByDefault(), context -> this.implicitNamingStrategy.determineBasicColumnName(attributeSource));
        this.prepareValueTypeViaReflection(sourceDocument, value, containingClassName, attributeName, attributeSource.getAttributeRole());
        this.resolveLob(attributeSource, value);
        value.createForeignKey();
        final Property property = new Property();
        property.setValue(value);
        property.setLob(value.isLob());
        this.bindProperty(sourceDocument, attributeSource, property);
        return property;
    }
    
    private void resolveLob(final SingularAttributeSourceBasic attributeSource, final SimpleValue value) {
        if (!value.isLob() && value.getTypeName() != null) {
            final BasicType<?> basicType = attributeSource.getBuildingContext().getMetadataCollector().getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(value.getTypeName());
            if (basicType instanceof AbstractSingleColumnStandardBasicType && isLob(basicType.getJdbcType().getDdlTypeCode(), null)) {
                value.makeLob();
            }
        }
        if (!value.isLob()) {
            for (final RelationalValueSource relationalValueSource : attributeSource.getRelationalValueSources()) {
                if (relationalValueSource instanceof ColumnSource && isLob(null, ((ColumnSource)relationalValueSource).getSqlType())) {
                    value.makeLob();
                }
            }
        }
    }
    
    private static boolean isLob(final Integer sqlType, final String sqlTypeName) {
        if (sqlType != null) {
            switch (sqlType) {
                case 2004:
                case 2005:
                case 2011: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        else {
            if (sqlTypeName == null) {
                return false;
            }
            final String lowerCase = sqlTypeName.toLowerCase(Locale.ROOT);
            switch (lowerCase) {
                case "blob":
                case "clob":
                case "nclob": {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
    }
    
    private Property createOneToOneAttribute(final MappingDocument sourceDocument, final SingularAttributeSourceOneToOne oneToOneSource, final OneToOne oneToOneBinding, final String containingClassName) {
        this.bindOneToOne(sourceDocument, oneToOneSource, oneToOneBinding);
        this.prepareValueTypeViaReflection(sourceDocument, oneToOneBinding, containingClassName, oneToOneSource.getName(), oneToOneSource.getAttributeRole());
        final String propertyRef = oneToOneBinding.getReferencedPropertyName();
        if (propertyRef != null) {
            this.handlePropertyReference(sourceDocument, oneToOneBinding.getReferencedEntityName(), propertyRef, "<one-to-one name=\"" + oneToOneSource.getName() + "\"/>");
        }
        this.metadataBuildingContext.getMetadataCollector().addSecondPass(new SimpleToOneFkSecondPass(oneToOneBinding));
        final Property prop = new Property();
        prop.setValue(oneToOneBinding);
        this.bindProperty(sourceDocument, oneToOneSource, prop);
        return prop;
    }
    
    private void handlePropertyReference(final MappingDocument mappingDocument, final String referencedEntityName, final String referencedPropertyName, final String sourceElementSynopsis) {
        final PersistentClass entityBinding = mappingDocument.getMetadataCollector().getEntityBinding(referencedEntityName);
        if (entityBinding == null) {
            this.registerDelayedPropertyReferenceHandler(new DelayedPropertyReferenceHandlerImpl(referencedEntityName, referencedPropertyName, true, sourceElementSynopsis, mappingDocument.getOrigin()), mappingDocument);
        }
        else {
            final Property propertyBinding = entityBinding.getReferencedProperty(referencedPropertyName);
            if (propertyBinding == null) {
                this.registerDelayedPropertyReferenceHandler(new DelayedPropertyReferenceHandlerImpl(referencedEntityName, referencedPropertyName, true, sourceElementSynopsis, mappingDocument.getOrigin()), mappingDocument);
            }
            else {
                ModelBinder.log.tracef("Property [%s.%s] referenced by property-ref [%s] was available - no need for delayed handling", referencedEntityName, referencedPropertyName, sourceElementSynopsis);
                ((SimpleValue)propertyBinding.getValue()).setAlternateUniqueKey(true);
            }
        }
    }
    
    private void registerDelayedPropertyReferenceHandler(final DelayedPropertyReferenceHandlerImpl handler, final MetadataBuildingContext buildingContext) {
        ModelBinder.log.tracef("Property [%s.%s] referenced by property-ref [%s] was not yet available - creating delayed handler", handler.referencedEntityName, handler.referencedPropertyName, handler.sourceElementSynopsis);
        buildingContext.getMetadataCollector().addDelayedPropertyReferenceHandler(handler);
    }
    
    public void bindOneToOne(final MappingDocument sourceDocument, final SingularAttributeSourceOneToOne oneToOneSource, final OneToOne oneToOneBinding) {
        oneToOneBinding.setPropertyName(oneToOneSource.getName());
        this.relationalObjectBinder.bindFormulas(sourceDocument, oneToOneSource.getFormulaSources(), oneToOneBinding);
        if (oneToOneSource.isConstrained()) {
            if (oneToOneSource.getCascadeStyleName() != null && oneToOneSource.getCascadeStyleName().contains("delete-orphan")) {
                throw new MappingException(String.format(Locale.ENGLISH, "one-to-one attribute [%s] cannot specify orphan delete cascading as it is constrained", oneToOneSource.getAttributeRole().getFullPath()), sourceDocument.getOrigin());
            }
            oneToOneBinding.setConstrained(true);
            oneToOneBinding.setForeignKeyType(ForeignKeyDirection.FROM_PARENT);
        }
        else {
            oneToOneBinding.setForeignKeyType(ForeignKeyDirection.TO_PARENT);
        }
        oneToOneBinding.setLazy(oneToOneSource.getFetchCharacteristics().getFetchTiming() == FetchTiming.DELAYED);
        oneToOneBinding.setFetchMode((oneToOneSource.getFetchCharacteristics().getFetchStyle() == FetchStyle.SELECT) ? FetchMode.SELECT : FetchMode.JOIN);
        oneToOneBinding.setUnwrapProxy(oneToOneSource.getFetchCharacteristics().isUnwrapProxies());
        if (StringHelper.isNotEmpty(oneToOneSource.getReferencedEntityAttributeName())) {
            oneToOneBinding.setReferencedPropertyName(oneToOneSource.getReferencedEntityAttributeName());
            oneToOneBinding.setReferenceToPrimaryKey(false);
        }
        else {
            oneToOneBinding.setReferenceToPrimaryKey(true);
        }
        oneToOneBinding.setReferencedEntityName(oneToOneSource.getReferencedEntityName());
        if (oneToOneSource.isEmbedXml() == Boolean.TRUE) {
            DeprecationLogger.DEPRECATION_LOGGER.logDeprecationOfEmbedXmlSupport();
        }
        if (StringHelper.isNotEmpty(oneToOneSource.getExplicitForeignKeyName())) {
            oneToOneBinding.setForeignKeyName(oneToOneSource.getExplicitForeignKeyName());
        }
        oneToOneBinding.setCascadeDeleteEnabled(oneToOneSource.isCascadeDeleteEnabled());
    }
    
    private Property createManyToOneAttribute(final MappingDocument sourceDocument, final SingularAttributeSourceManyToOne manyToOneSource, final ManyToOne manyToOneBinding, final String containingClassName) {
        final String attributeName = manyToOneSource.getName();
        String referencedEntityName;
        if (manyToOneSource.getReferencedEntityName() != null) {
            referencedEntityName = manyToOneSource.getReferencedEntityName();
        }
        else {
            final Class<?> reflectedPropertyClass = Helper.reflectedPropertyClass(sourceDocument, containingClassName, attributeName);
            if (reflectedPropertyClass != null) {
                referencedEntityName = reflectedPropertyClass.getName();
            }
            else {
                this.prepareValueTypeViaReflection(sourceDocument, manyToOneBinding, containingClassName, attributeName, manyToOneSource.getAttributeRole());
                referencedEntityName = manyToOneBinding.getTypeName();
            }
        }
        if (manyToOneSource.isUnique()) {
            manyToOneBinding.markAsLogicalOneToOne();
        }
        this.bindManyToOneAttribute(sourceDocument, manyToOneSource, manyToOneBinding, referencedEntityName);
        final String propertyRef = manyToOneBinding.getReferencedPropertyName();
        if (propertyRef != null) {
            this.handlePropertyReference(sourceDocument, manyToOneBinding.getReferencedEntityName(), propertyRef, "<many-to-one name=\"" + manyToOneSource.getName() + "\"/>");
        }
        final Property prop = new Property();
        prop.setValue(manyToOneBinding);
        this.bindProperty(sourceDocument, manyToOneSource, prop);
        if (StringHelper.isNotEmpty(manyToOneSource.getCascadeStyleName()) && manyToOneSource.getCascadeStyleName().contains("delete-orphan") && !manyToOneBinding.isLogicalOneToOne()) {
            throw new MappingException(String.format(Locale.ENGLISH, "many-to-one attribute [%s] specified delete-orphan but is not specified as unique; remove delete-orphan cascading or specify unique=\"true\"", manyToOneSource.getAttributeRole().getFullPath()), sourceDocument.getOrigin());
        }
        return prop;
    }
    
    private void bindManyToOneAttribute(final MappingDocument sourceDocument, final SingularAttributeSourceManyToOne manyToOneSource, final ManyToOne manyToOneBinding, final String referencedEntityName) {
        manyToOneBinding.setReferencedEntityName(referencedEntityName);
        if (StringHelper.isNotEmpty(manyToOneSource.getReferencedEntityAttributeName())) {
            manyToOneBinding.setReferencedPropertyName(manyToOneSource.getReferencedEntityAttributeName());
            manyToOneBinding.setReferenceToPrimaryKey(false);
        }
        else {
            manyToOneBinding.setReferenceToPrimaryKey(true);
        }
        manyToOneBinding.setLazy(manyToOneSource.getFetchCharacteristics().getFetchTiming() == FetchTiming.DELAYED);
        manyToOneBinding.setUnwrapProxy(manyToOneSource.getFetchCharacteristics().isUnwrapProxies());
        manyToOneBinding.setFetchMode((manyToOneSource.getFetchCharacteristics().getFetchStyle() == FetchStyle.SELECT) ? FetchMode.SELECT : FetchMode.JOIN);
        if (manyToOneSource.isEmbedXml() == Boolean.TRUE) {
            DeprecationLogger.DEPRECATION_LOGGER.logDeprecationOfEmbedXmlSupport();
        }
        manyToOneBinding.setIgnoreNotFound(manyToOneSource.isIgnoreNotFound());
        if (StringHelper.isNotEmpty(manyToOneSource.getExplicitForeignKeyName())) {
            manyToOneBinding.setForeignKeyName(manyToOneSource.getExplicitForeignKeyName());
        }
        final ManyToOneColumnBinder columnBinder = new ManyToOneColumnBinder(sourceDocument, manyToOneSource, manyToOneBinding, referencedEntityName);
        final boolean canBindColumnsImmediately = columnBinder.canProcessImmediately();
        if (canBindColumnsImmediately) {
            columnBinder.doSecondPass(null);
        }
        else {
            sourceDocument.getMetadataCollector().addSecondPass(columnBinder);
        }
        if (!manyToOneSource.isIgnoreNotFound()) {
            final ManyToOneFkSecondPass fkSecondPass = new ManyToOneFkSecondPass(sourceDocument, manyToOneSource, manyToOneBinding, referencedEntityName);
            if (canBindColumnsImmediately && fkSecondPass.canProcessImmediately()) {
                fkSecondPass.doSecondPass(null);
            }
            else {
                sourceDocument.getMetadataCollector().addSecondPass(fkSecondPass);
            }
        }
        manyToOneBinding.setCascadeDeleteEnabled(manyToOneSource.isCascadeDeleteEnabled());
    }
    
    private Property createAnyAssociationAttribute(final MappingDocument sourceDocument, final SingularAttributeSourceAny anyMapping, final Any anyBinding, final String entityName) {
        final String attributeName = anyMapping.getName();
        this.bindAny(sourceDocument, anyMapping, anyBinding, anyMapping.getAttributeRole());
        this.prepareValueTypeViaReflection(sourceDocument, anyBinding, entityName, attributeName, anyMapping.getAttributeRole());
        anyBinding.createForeignKey();
        final Property prop = new Property();
        prop.setValue(anyBinding);
        this.bindProperty(sourceDocument, anyMapping, prop);
        return prop;
    }
    
    private void bindAny(final MappingDocument sourceDocument, final AnyMappingSource anyMapping, final Any anyBinding, final AttributeRole attributeRole) {
        anyBinding.setLazy(anyMapping.isLazy());
        final TypeResolution keyTypeResolution = resolveType(sourceDocument, anyMapping.getKeySource().getTypeSource());
        if (keyTypeResolution != null) {
            anyBinding.setIdentifierType(keyTypeResolution.typeName);
        }
        final TypeResolution discriminatorTypeResolution = resolveType(sourceDocument, anyMapping.getDiscriminatorSource().getTypeSource());
        String discriminatorTypeName;
        BasicType<?> discriminatorType;
        if (discriminatorTypeResolution != null && discriminatorTypeResolution.typeName != null) {
            discriminatorTypeName = discriminatorTypeResolution.typeName;
            discriminatorType = this.resolveExplicitlyNamedAnyDiscriminatorType(discriminatorTypeResolution.typeName, discriminatorTypeResolution.parameters, anyBinding.getMetaMapping());
        }
        else {
            discriminatorTypeName = StandardBasicTypes.STRING.getName();
            discriminatorType = this.metadataBuildingContext.getBootstrapContext().getTypeConfiguration().getBasicTypeRegistry().resolve((BasicTypeReference<?>)StandardBasicTypes.STRING);
        }
        anyBinding.setMetaType(discriminatorTypeName);
        final HashMap<Object, String> discriminatorValueToEntityNameMap = new HashMap<Object, String>();
        anyMapping.getDiscriminatorSource().getValueMappings().forEach((discriminatorValueString, entityName) -> {
            try {
                final Object discriminatorValue = discriminatorType.getJavaTypeDescriptor().fromString(discriminatorValueString);
                discriminatorValueToEntityNameMap.put(discriminatorValue, entityName);
            }
            catch (final Exception e) {
                new MappingException(String.format(Locale.ENGLISH, "Unable to interpret <meta-value value=\"%s\" class=\"%s\"/> defined as part of <any/> attribute [%s]", discriminatorValueString, entityName, attributeRole.getFullPath()), e, sourceDocument.getOrigin());
                throw;
            }
            return;
        });
        anyBinding.setMetaValues(discriminatorValueToEntityNameMap);
        this.relationalObjectBinder.bindColumnOrFormula(sourceDocument, anyMapping.getDiscriminatorSource().getRelationalValueSource(), anyBinding.getMetaMapping(), true, context -> this.implicitNamingStrategy.determineAnyDiscriminatorColumnName(anyMapping.getDiscriminatorSource()));
        this.relationalObjectBinder.bindColumnsAndFormulas(sourceDocument, anyMapping.getKeySource().getRelationalValueSources(), anyBinding.getKeyMapping(), true, context -> this.implicitNamingStrategy.determineAnyKeyColumnName(anyMapping.getKeySource()));
    }
    
    private BasicType<?> resolveExplicitlyNamedAnyDiscriminatorType(final String typeName, final Map<String, String> parameters, final Any.MetaValue discriminatorMapping) {
        final BootstrapContext bootstrapContext = this.metadataBuildingContext.getBootstrapContext();
        final TypeConfiguration typeConfiguration = bootstrapContext.getTypeConfiguration();
        if (CollectionHelper.isEmpty(parameters)) {
            final BasicType<?> basicTypeByName = typeConfiguration.getBasicTypeRegistry().getRegisteredType(typeName);
            if (basicTypeByName != null) {
                return basicTypeByName;
            }
        }
        final TypeDefinition typeDefinition = this.metadataBuildingContext.getTypeDefinitionRegistry().resolve(typeName);
        if (typeDefinition != null) {
            final BasicValue.Resolution<?> resolution = typeDefinition.resolve(parameters, null, this.metadataBuildingContext, typeConfiguration.getCurrentBaseSqlTypeIndicators());
            if (resolution.getCombinedTypeParameters() != null) {
                discriminatorMapping.setTypeParameters(resolution.getCombinedTypeParameters());
            }
            return resolution.getLegacyResolvedBasicType();
        }
        final ClassLoaderService classLoaderService = bootstrapContext.getServiceRegistry().requireService(ClassLoaderService.class);
        try {
            final Object typeInstance = this.typeInstance(typeName, classLoaderService.classForName(typeName));
            if (typeInstance instanceof ParameterizedType && parameters != null) {
                final Properties properties = new Properties();
                properties.putAll(parameters);
                ((ParameterizedType)typeInstance).setParameterValues(properties);
            }
            if (typeInstance instanceof UserType) {
                return new CustomType<Object>((UserType<?>)typeInstance, typeConfiguration);
            }
            return (BasicType)typeInstance;
        }
        catch (final ClassLoadingException e) {
            ModelBinder.log.debugf("Unable to load explicit any-discriminator type name as Java Class - %s", typeName);
            throw new ru.elementcraft.commons.__libraries__.org.hibernate.MappingException(String.format(Locale.ROOT, "Unable to resolve explicit any-discriminator type name - %s", typeName));
        }
    }
    
    private Object typeInstance(final String typeName, final Class<?> typeJavaType) {
        if (!this.metadataBuildingContext.getBuildingOptions().isAllowExtensionsInCdi()) {
            return FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(typeJavaType);
        }
        final String beanName = typeName + ":" + TypeDefinition.NAME_COUNTER.getAndIncrement();
        return this.metadataBuildingContext.getBootstrapContext().getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean(beanName, typeJavaType).getBeanInstance();
    }
    
    private void prepareValueTypeViaReflection(final MappingDocument sourceDocument, final Value value, final String containingClassName, final String propertyName, final AttributeRole attributeRole) {
        if (StringHelper.isEmpty(propertyName)) {
            throw new MappingException(String.format(Locale.ENGLISH, "Attribute mapping must define a name attribute: containingClassName=[%s], propertyName=[%s], role=[%s]", containingClassName, propertyName, attributeRole.getFullPath()), sourceDocument.getOrigin());
        }
        try {
            value.setTypeUsingReflection(containingClassName, propertyName);
        }
        catch (final ru.elementcraft.commons.__libraries__.org.hibernate.MappingException ome) {
            throw new MappingException(String.format(Locale.ENGLISH, "Error calling Value#setTypeUsingReflection: containingClassName=[%s], propertyName=[%s], role=[%s]", containingClassName, propertyName, attributeRole.getFullPath()), ome, sourceDocument.getOrigin());
        }
    }
    
    private void bindProperty(final MappingDocument mappingDocument, final AttributeSource propertySource, final Property property) {
        property.setName(propertySource.getName());
        property.setPropertyAccessorName(StringHelper.isNotEmpty(propertySource.getPropertyAccessorName()) ? propertySource.getPropertyAccessorName() : mappingDocument.getMappingDefaults().getImplicitPropertyAccessorName());
        if (propertySource instanceof CascadeStyleSource) {
            final CascadeStyleSource cascadeStyleSource = (CascadeStyleSource)propertySource;
            property.setCascade(StringHelper.isNotEmpty(cascadeStyleSource.getCascadeStyleName()) ? cascadeStyleSource.getCascadeStyleName() : mappingDocument.getMappingDefaults().getImplicitCascadeStyleName());
        }
        property.setOptimisticLocked(propertySource.isIncludedInOptimisticLocking());
        if (propertySource.isSingular()) {
            final SingularAttributeSource singularAttributeSource = (SingularAttributeSource)propertySource;
            property.setInsertable(singularAttributeSource.isInsertable());
            property.setUpdateable(singularAttributeSource.isUpdatable());
            property.setLazy(singularAttributeSource.isBytecodeLazy());
            handleGenerationTiming(mappingDocument, propertySource, property, singularAttributeSource.getGenerationTiming());
        }
        property.setMetaAttributes(propertySource.getToolingHintContext().getMetaAttributeMap());
        if (ModelBinder.log.isDebugEnabled()) {
            ModelBinder.log.debug("Mapped property: " + propertySource.getName() + " -> [" + this.columns(property.getValue()));
        }
    }
    
    private static void handleGenerationTiming(final MappingDocument mappingDocument, final AttributeSource propertySource, final Property property, final GenerationTiming timing) {
        if (timing != null) {
            if ((timing == GenerationTiming.INSERT || timing == GenerationTiming.UPDATE) && property.getValue() instanceof SimpleValue && ((SimpleValue)property.getValue()).isVersion()) {
                throw new MappingException("'generated' attribute cannot be 'insert' or 'update' for version/timestamp property", mappingDocument.getOrigin());
            }
            if (timing != GenerationTiming.NEVER) {
                property.setValueGeneratorCreator(context -> new GeneratedGeneration(timing.getEquivalent()));
                if (property.isInsertable() && timing.includesInsert()) {
                    ModelBinder.log.debugf("Property [%s] specified %s generation, setting insertable to false : %s", propertySource.getName(), timing.name(), mappingDocument.getOrigin());
                    property.setInsertable(false);
                }
                if (property.isUpdateable() && timing.includesUpdate()) {
                    ModelBinder.log.debugf("Property [%s] specified ALWAYS generation, setting updateable to false : %s", propertySource.getName(), mappingDocument.getOrigin());
                    property.setUpdateable(false);
                }
            }
        }
    }
    
    private void bindComponent(final MappingDocument sourceDocument, final EmbeddableSource embeddableSource, final Component component, final String containingClassName, final String propertyName, final boolean isVirtual) {
        final String fullRole = embeddableSource.getAttributeRoleBase().getFullPath();
        final String explicitComponentClassName = this.extractExplicitComponentClassName(embeddableSource);
        this.bindComponent(sourceDocument, fullRole, embeddableSource, component, explicitComponentClassName, containingClassName, propertyName, isVirtual, isVirtual, embeddableSource.isDynamic());
    }
    
    private String extractExplicitComponentClassName(final EmbeddableSource embeddableSource) {
        if (embeddableSource.getTypeDescriptor() == null) {
            return null;
        }
        return embeddableSource.getTypeDescriptor().getName();
    }
    
    private void bindComponent(final MappingDocument sourceDocument, final String role, final EmbeddableSource embeddableSource, final Component componentBinding, String explicitComponentClassName, final String containingClassName, final String propertyName, final boolean isComponentEmbedded, final boolean isVirtual, final boolean isDynamic) {
        componentBinding.setMetaAttributes(embeddableSource.getToolingHintContext().getMetaAttributeMap());
        componentBinding.setRoleName(role);
        componentBinding.setEmbedded(isComponentEmbedded);
        if (isDynamic) {
            ModelBinder.log.debugf("Binding dynamic-component [%s]", role);
            componentBinding.setDynamic(true);
        }
        else if (isVirtual) {
            if (componentBinding.getOwner().hasPojoRepresentation()) {
                ModelBinder.log.debugf("Binding virtual component [%s] to owner class [%s]", role, componentBinding.getOwner().getClassName());
                componentBinding.setComponentClassName(componentBinding.getOwner().getClassName());
            }
            else {
                ModelBinder.log.debugf("Binding virtual component [%s] as dynamic", role);
                componentBinding.setDynamic(true);
            }
        }
        else {
            ModelBinder.log.debugf("Binding component [%s]", role);
            if (StringHelper.isNotEmpty(explicitComponentClassName)) {
                try {
                    final Class<Object> componentClass = sourceDocument.getBootstrapContext().getClassLoaderAccess().classForName(explicitComponentClassName);
                    if (CompositeUserType.class.isAssignableFrom(componentClass)) {
                        componentBinding.setTypeName(explicitComponentClassName);
                        CompositeUserType<?> compositeUserType;
                        if (!sourceDocument.getBuildingOptions().isAllowExtensionsInCdi()) {
                            compositeUserType = FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance((Class<CompositeUserType<?>>)componentClass);
                        }
                        else {
                            compositeUserType = sourceDocument.getBootstrapContext().getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean((Class<CompositeUserType<?>>)componentClass).getBeanInstance();
                        }
                        explicitComponentClassName = compositeUserType.embeddable().getName();
                    }
                }
                catch (final ClassLoadingException ex) {
                    ModelBinder.log.debugf(ex, "Could load component class [%s]", explicitComponentClassName);
                }
                ModelBinder.log.debugf("Binding component [%s] to explicitly specified class", role, explicitComponentClassName);
                componentBinding.setComponentClassName(explicitComponentClassName);
            }
            else if (componentBinding.getOwner().hasPojoRepresentation()) {
                ModelBinder.log.tracef("Attempting to determine component class by reflection %s", role);
                Class<?> reflectedComponentClass;
                if (StringHelper.isNotEmpty(containingClassName) && StringHelper.isNotEmpty(propertyName)) {
                    reflectedComponentClass = Helper.reflectedPropertyClass(sourceDocument, containingClassName, propertyName);
                }
                else {
                    reflectedComponentClass = null;
                }
                if (reflectedComponentClass == null) {
                    ModelBinder.log.debugf("Unable to determine component class name via reflection, and explicit class name not given; role=[%s]", role);
                }
                else {
                    componentBinding.setComponentClassName(reflectedComponentClass.getName());
                }
            }
            else {
                componentBinding.setDynamic(true);
            }
        }
        this.bindAllCompositeAttributes(sourceDocument, embeddableSource, componentBinding);
        if (embeddableSource.getParentReferenceAttributeName() != null) {
            componentBinding.setParentProperty(embeddableSource.getParentReferenceAttributeName());
        }
        if (embeddableSource.isUnique()) {
            final ArrayList<Column> cols = new ArrayList<Column>();
            for (final Selectable selectable : componentBinding.getSelectables()) {
                if (selectable instanceof Column) {
                    cols.add((Column)selectable);
                }
            }
            componentBinding.getOwner().getTable().createUniqueKey(cols, this.metadataBuildingContext);
        }
    }
    
    private void bindAllCompositeAttributes(final MappingDocument sourceDocument, final EmbeddableSource embeddableSource, final Component component) {
        for (final AttributeSource attributeSource : embeddableSource.attributeSources()) {
            Property attribute;
            if (attributeSource instanceof SingularAttributeSourceBasic) {
                attribute = this.createBasicAttribute(sourceDocument, (SingularAttributeSourceBasic)attributeSource, new BasicValue(sourceDocument, component.getTable()), component.getComponentClassName());
            }
            else if (attributeSource instanceof SingularAttributeSourceEmbedded) {
                attribute = this.createEmbeddedAttribute(sourceDocument, (SingularAttributeSourceEmbedded)attributeSource, new Component(sourceDocument, component), component.getComponentClassName());
            }
            else if (attributeSource instanceof SingularAttributeSourceManyToOne) {
                attribute = this.createManyToOneAttribute(sourceDocument, (SingularAttributeSourceManyToOne)attributeSource, new ManyToOne(sourceDocument, component.getTable()), component.getComponentClassName());
            }
            else if (attributeSource instanceof SingularAttributeSourceOneToOne) {
                attribute = this.createOneToOneAttribute(sourceDocument, (SingularAttributeSourceOneToOne)attributeSource, new OneToOne(sourceDocument, component.getTable(), component.getOwner()), component.getComponentClassName());
            }
            else if (attributeSource instanceof SingularAttributeSourceAny) {
                attribute = this.createAnyAssociationAttribute(sourceDocument, (SingularAttributeSourceAny)attributeSource, new Any(sourceDocument, component.getTable()), component.getComponentClassName());
            }
            else {
                if (!(attributeSource instanceof PluralAttributeSource)) {
                    throw new AssertionFailure(String.format(Locale.ENGLISH, "Unexpected AttributeSource sub-type [%s] as part of composite [%s]", attributeSource.getClass().getName(), attributeSource.getAttributeRole().getFullPath()));
                }
                attribute = this.createPluralAttribute(sourceDocument, (PluralAttributeSource)attributeSource, component.getOwner());
            }
            attribute.setOptional(attribute.getValue().isNullable());
            component.addProperty(attribute);
        }
    }
    
    private static void bindSimpleValueType(final MappingDocument mappingDocument, final HibernateTypeSource typeSource, final SimpleValue simpleValue) {
        if (mappingDocument.getBuildingOptions().useNationalizedCharacterData()) {
            simpleValue.makeNationalized();
        }
        final TypeResolution typeResolution = resolveType(mappingDocument, typeSource);
        if (typeResolution == null) {
            return;
        }
        if (CollectionHelper.isNotEmpty(typeResolution.parameters)) {
            simpleValue.setTypeParameters(typeResolution.parameters);
            if (simpleValue instanceof BasicValue) {
                ((BasicValue)simpleValue).setExplicitTypeParams(typeResolution.parameters);
            }
        }
        if (typeResolution.typeName != null) {
            simpleValue.setTypeName(typeResolution.typeName);
        }
    }
    
    private static TypeResolution resolveType(final MappingDocument sourceDocument, final HibernateTypeSource typeSource) {
        if (StringHelper.isEmpty(typeSource.getName())) {
            return null;
        }
        String typeName = typeSource.getName();
        final TypeDefinition typeDefinition = sourceDocument.getMetadataCollector().getTypeDefinition(typeName);
        final Map<String, String> typeParameters = new HashMap<String, String>();
        if (typeDefinition != null) {
            typeName = typeDefinition.getTypeImplementorClass().getName();
            if (typeDefinition.getParameters() != null) {
                typeParameters.putAll(typeDefinition.getParameters());
            }
        }
        if (typeSource.getParameters() != null) {
            typeParameters.putAll(typeSource.getParameters());
        }
        return new TypeResolution(typeName, typeParameters);
    }
    
    private Table bindEntityTableSpecification(final MappingDocument mappingDocument, final TableSpecificationSource tableSpecSource, final Table denormalizedSuperTable, final EntitySource entitySource, final PersistentClass entityDescriptor) {
        final Namespace namespace = this.database.locateNamespace(this.determineCatalogName(tableSpecSource), this.determineSchemaName(tableSpecSource));
        final boolean isTable = tableSpecSource instanceof TableSource;
        final boolean isAbstract = entityDescriptor.isAbstract() != null && entityDescriptor.isAbstract();
        Identifier logicalTableName;
        Table table;
        if (isTable) {
            final TableSource tableSource = (TableSource)tableSpecSource;
            if (StringHelper.isNotEmpty(tableSource.getExplicitTableName())) {
                logicalTableName = this.database.toIdentifier(tableSource.getExplicitTableName());
            }
            else {
                final ImplicitEntityNameSource implicitNamingSource = new ImplicitEntityNameSource() {
                    @Override
                    public EntityNaming getEntityNaming() {
                        return entitySource.getEntityNamingSource();
                    }
                    
                    @Override
                    public MetadataBuildingContext getBuildingContext() {
                        return mappingDocument;
                    }
                };
                logicalTableName = mappingDocument.getBuildingOptions().getImplicitNamingStrategy().determinePrimaryTableName(implicitNamingSource);
            }
            if (denormalizedSuperTable == null) {
                table = namespace.createTable(logicalTableName, identifier -> new Table(mappingDocument.getCurrentContributorName(), namespace, identifier, isAbstract));
            }
            else {
                table = namespace.createDenormalizedTable(logicalTableName, physicalTableName -> new DenormalizedTable(mappingDocument.getCurrentContributorName(), namespace, physicalTableName, isAbstract, denormalizedSuperTable));
            }
        }
        else {
            final InLineViewSource inLineViewSource = (InLineViewSource)tableSpecSource;
            final String subselect = inLineViewSource.getSelectStatement();
            logicalTableName = this.database.toIdentifier(inLineViewSource.getLogicalName());
            if (denormalizedSuperTable == null) {
                table = new Table(mappingDocument.getCurrentContributorName(), namespace, subselect, isAbstract);
            }
            else {
                table = new DenormalizedTable(mappingDocument.getCurrentContributorName(), namespace, subselect, isAbstract, denormalizedSuperTable);
            }
            table.setName(logicalTableName.render());
        }
        InFlightMetadataCollector.EntityTableXref superEntityTableXref = null;
        if (entitySource.getSuperType() != null) {
            final String superEntityName = ((EntitySource)entitySource.getSuperType()).getEntityNamingSource().getEntityName();
            superEntityTableXref = mappingDocument.getMetadataCollector().getEntityTableXref(superEntityName);
            if (superEntityTableXref == null) {
                throw new MappingException(String.format(Locale.ENGLISH, "Unable to locate entity table xref for entity [%s] super-type [%s]", entityDescriptor.getEntityName(), superEntityName), mappingDocument.getOrigin());
            }
        }
        mappingDocument.getMetadataCollector().addEntityTableXref(entitySource.getEntityNamingSource().getEntityName(), logicalTableName, table, superEntityTableXref);
        if (isTable) {
            final TableSource tableSource2 = (TableSource)tableSpecSource;
            table.setRowId(tableSource2.getRowId());
            if (StringHelper.isNotEmpty(tableSource2.getCheckConstraint())) {
                table.addCheckConstraint(tableSource2.getCheckConstraint());
            }
        }
        table.setComment(tableSpecSource.getComment());
        mappingDocument.getMetadataCollector().addTableNameBinding(logicalTableName, table);
        return table;
    }
    
    private Identifier determineCatalogName(final TableSpecificationSource tableSpecSource) {
        if (StringHelper.isNotEmpty(tableSpecSource.getExplicitCatalogName())) {
            return this.database.toIdentifier(tableSpecSource.getExplicitCatalogName());
        }
        return null;
    }
    
    private Identifier determineSchemaName(final TableSpecificationSource tableSpecSource) {
        if (StringHelper.isNotEmpty(tableSpecSource.getExplicitSchemaName())) {
            return this.database.toIdentifier(tableSpecSource.getExplicitSchemaName());
        }
        return null;
    }
    
    private static void bindCustomSql(final EntitySource entitySource, final PersistentClass entityDescriptor) {
        if (entitySource.getCustomSqlInsert() != null) {
            entityDescriptor.setCustomSQLInsert(entitySource.getCustomSqlInsert().getSql(), entitySource.getCustomSqlInsert().isCallable(), entitySource.getCustomSqlInsert().getCheckStyle());
        }
        if (entitySource.getCustomSqlUpdate() != null) {
            entityDescriptor.setCustomSQLUpdate(entitySource.getCustomSqlUpdate().getSql(), entitySource.getCustomSqlUpdate().isCallable(), entitySource.getCustomSqlUpdate().getCheckStyle());
        }
        if (entitySource.getCustomSqlDelete() != null) {
            entityDescriptor.setCustomSQLDelete(entitySource.getCustomSqlDelete().getSql(), entitySource.getCustomSqlDelete().isCallable(), entitySource.getCustomSqlDelete().getCheckStyle());
        }
        entityDescriptor.setLoaderName(entitySource.getCustomLoaderName());
    }
    
    private static void bindCustomSql(final SecondaryTableSource secondaryTableSource, final Join secondaryTable) {
        if (secondaryTableSource.getCustomSqlInsert() != null) {
            secondaryTable.setCustomSQLInsert(secondaryTableSource.getCustomSqlInsert().getSql(), secondaryTableSource.getCustomSqlInsert().isCallable(), secondaryTableSource.getCustomSqlInsert().getCheckStyle());
        }
        if (secondaryTableSource.getCustomSqlUpdate() != null) {
            secondaryTable.setCustomSQLUpdate(secondaryTableSource.getCustomSqlUpdate().getSql(), secondaryTableSource.getCustomSqlUpdate().isCallable(), secondaryTableSource.getCustomSqlUpdate().getCheckStyle());
        }
        if (secondaryTableSource.getCustomSqlDelete() != null) {
            secondaryTable.setCustomSQLDelete(secondaryTableSource.getCustomSqlDelete().getSql(), secondaryTableSource.getCustomSqlDelete().isCallable(), secondaryTableSource.getCustomSqlDelete().getCheckStyle());
        }
    }
    
    private void registerSecondPass(final SecondPass secondPass, final MetadataBuildingContext context) {
        context.getMetadataCollector().addSecondPass(secondPass);
    }
    
    private void createIndexBackRef(final MappingDocument mappingDocument, final IndexedPluralAttributeSource pluralAttributeSource, final IndexedCollection collectionBinding) {
        if (collectionBinding.isOneToMany() && !collectionBinding.getKey().isNullable() && !collectionBinding.isInverse()) {
            final String entityName = ((OneToMany)collectionBinding.getElement()).getReferencedEntityName();
            final PersistentClass referenced = mappingDocument.getMetadataCollector().getEntityBinding(entityName);
            final IndexBackref backref = new IndexBackref();
            backref.setName("_" + collectionBinding.getOwnerEntityName() + "." + pluralAttributeSource.getName() + "IndexBackref");
            backref.setOptional(true);
            backref.setUpdateable(false);
            backref.setSelectable(false);
            backref.setCollectionRole(collectionBinding.getRole());
            backref.setEntityName(collectionBinding.getOwner().getEntityName());
            backref.setValue(collectionBinding.getIndex());
            referenced.addProperty(backref);
        }
    }
    
    public void bindListOrArrayIndex(final MappingDocument mappingDocument, final IndexedPluralAttributeSource attributeSource, final List collectionBinding) {
        final PluralAttributeSequentialIndexSource indexSource = (PluralAttributeSequentialIndexSource)attributeSource.getIndexSource();
        final BasicValue indexBinding = new BasicValue(mappingDocument, collectionBinding.getCollectionTable());
        bindSimpleValueType(mappingDocument, indexSource.getTypeInformation(), indexBinding);
        this.relationalObjectBinder.bindColumnsAndFormulas(mappingDocument, indexSource.getRelationalValueSources(), indexBinding, attributeSource.getElementSource() instanceof PluralAttributeElementSourceOneToMany, context -> context.getBuildingOptions().getImplicitNamingStrategy().determineListIndexColumnName(new ImplicitIndexColumnNameSource() {
            final /* synthetic */ IndexedPluralAttributeSource val$attributeSource;
            final /* synthetic */ LocalMetadataBuildingContext val$context;
            
            @Override
            public AttributePath getPluralAttributePath() {
                return this.val$attributeSource.getAttributePath();
            }
            
            @Override
            public MetadataBuildingContext getBuildingContext() {
                return this.val$context;
            }
        }));
        collectionBinding.setIndex(indexBinding);
        collectionBinding.setBaseIndex(indexSource.getBase());
    }
    
    private void bindMapKey(final MappingDocument mappingDocument, final IndexedPluralAttributeSource pluralAttributeSource, final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map collectionBinding) {
        if (pluralAttributeSource.getIndexSource() instanceof PluralAttributeMapKeySourceBasic) {
            final PluralAttributeMapKeySourceBasic mapKeySource = (PluralAttributeMapKeySourceBasic)pluralAttributeSource.getIndexSource();
            final BasicValue value = new BasicValue(mappingDocument, collectionBinding.getCollectionTable());
            bindSimpleValueType(mappingDocument, mapKeySource.getTypeInformation(), value);
            if (!value.isTypeSpecified()) {
                throw new MappingException("map index element must specify a type: " + pluralAttributeSource.getAttributeRole().getFullPath(), mappingDocument.getOrigin());
            }
            this.relationalObjectBinder.bindColumnsAndFormulas(mappingDocument, mapKeySource.getRelationalValueSources(), value, true, context -> this.database.toIdentifier("idx"));
            collectionBinding.setIndex(value);
        }
        else if (pluralAttributeSource.getIndexSource() instanceof PluralAttributeMapKeySourceEmbedded) {
            final PluralAttributeMapKeySourceEmbedded mapKeySource2 = (PluralAttributeMapKeySourceEmbedded)pluralAttributeSource.getIndexSource();
            final Component componentBinding = new Component(mappingDocument, collectionBinding);
            this.bindComponent(mappingDocument, mapKeySource2.getEmbeddableSource(), componentBinding, null, pluralAttributeSource.getName(), false);
            collectionBinding.setIndex(componentBinding);
        }
        else if (pluralAttributeSource.getIndexSource() instanceof PluralAttributeMapKeyManyToManySource) {
            final PluralAttributeMapKeyManyToManySource mapKeySource3 = (PluralAttributeMapKeyManyToManySource)pluralAttributeSource.getIndexSource();
            final ManyToOne mapKeyBinding = new ManyToOne(mappingDocument, collectionBinding.getCollectionTable());
            mapKeyBinding.setReferencedEntityName(mapKeySource3.getReferencedEntityName());
            this.relationalObjectBinder.bindColumnsAndFormulas(mappingDocument, mapKeySource3.getRelationalValueSources(), mapKeyBinding, true, context -> this.implicitNamingStrategy.determineMapKeyColumnName(new ImplicitMapKeyColumnNameSource() {
                final /* synthetic */ IndexedPluralAttributeSource val$pluralAttributeSource;
                final /* synthetic */ LocalMetadataBuildingContext val$context;
                
                @Override
                public AttributePath getPluralAttributePath() {
                    return this.val$pluralAttributeSource.getAttributePath();
                }
                
                @Override
                public MetadataBuildingContext getBuildingContext() {
                    return this.val$context;
                }
            }));
            collectionBinding.setIndex(mapKeyBinding);
        }
        else if (pluralAttributeSource.getIndexSource() instanceof PluralAttributeMapKeyManyToAnySource) {
            final PluralAttributeMapKeyManyToAnySource mapKeySource4 = (PluralAttributeMapKeyManyToAnySource)pluralAttributeSource.getIndexSource();
            final Any mapKeyBinding2 = new Any(mappingDocument, collectionBinding.getCollectionTable());
            this.bindAny(mappingDocument, mapKeySource4, mapKeyBinding2, pluralAttributeSource.getAttributeRole().append("key"));
            collectionBinding.setIndex(mapKeyBinding2);
        }
    }
    
    private String columns(final Value value) {
        final StringBuilder builder = new StringBuilder();
        for (final Selectable selectable : value.getSelectables()) {
            if (builder.length() > 0) {
                builder.append(", ");
            }
            builder.append(selectable.getText());
        }
        return builder.toString();
    }
    
    static {
        log = CoreLogging.messageLogger(ModelBinder.class);
    }
    
    private static class TypeResolution
    {
        private final String typeName;
        private final Map<String, String> parameters;
        
        public TypeResolution(final String typeName, final Map<String, String> parameters) {
            this.typeName = typeName;
            this.parameters = parameters;
        }
    }
    
    public static final class DelayedPropertyReferenceHandlerImpl implements InFlightMetadataCollector.DelayedPropertyReferenceHandler
    {
        public final String referencedEntityName;
        public final String referencedPropertyName;
        public final boolean isUnique;
        private final String sourceElementSynopsis;
        public final Origin propertyRefOrigin;
        
        public DelayedPropertyReferenceHandlerImpl(final String referencedEntityName, final String referencedPropertyName, final boolean isUnique, final String sourceElementSynopsis, final Origin propertyRefOrigin) {
            this.referencedEntityName = referencedEntityName;
            this.referencedPropertyName = referencedPropertyName;
            this.isUnique = isUnique;
            this.sourceElementSynopsis = sourceElementSynopsis;
            this.propertyRefOrigin = propertyRefOrigin;
        }
        
        @Override
        public void process(final InFlightMetadataCollector metadataCollector) {
            ModelBinder.log.tracef("Performing delayed property-ref handling [%s, %s, %s]", this.referencedEntityName, this.referencedPropertyName, this.sourceElementSynopsis);
            final PersistentClass entityBinding = metadataCollector.getEntityBinding(this.referencedEntityName);
            if (entityBinding == null) {
                throw new MappingException(String.format(Locale.ENGLISH, "property-ref [%s] referenced an unmapped entity [%s]", this.sourceElementSynopsis, this.referencedEntityName), this.propertyRefOrigin);
            }
            final Property propertyBinding = entityBinding.getReferencedProperty(this.referencedPropertyName);
            if (propertyBinding == null) {
                throw new MappingException(String.format(Locale.ENGLISH, "property-ref [%s] referenced an unknown entity property [%s#%s]", this.sourceElementSynopsis, this.referencedEntityName, this.referencedPropertyName), this.propertyRefOrigin);
            }
            if (this.isUnique) {
                ((SimpleValue)propertyBinding.getValue()).setAlternateUniqueKey(true);
            }
        }
    }
    
    private abstract class AbstractPluralAttributeSecondPass implements SecondPass
    {
        private final MappingDocument mappingDocument;
        private final PluralAttributeSource pluralAttributeSource;
        private final Collection collectionBinding;
        
        protected AbstractPluralAttributeSecondPass(final MappingDocument mappingDocument, final PluralAttributeSource pluralAttributeSource, final Collection collectionBinding) {
            this.mappingDocument = mappingDocument;
            this.pluralAttributeSource = pluralAttributeSource;
            this.collectionBinding = collectionBinding;
        }
        
        public MappingDocument getMappingDocument() {
            return this.mappingDocument;
        }
        
        public PluralAttributeSource getPluralAttributeSource() {
            return this.pluralAttributeSource;
        }
        
        public Collection getCollectionBinding() {
            return this.collectionBinding;
        }
        
        @Override
        public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws ru.elementcraft.commons.__libraries__.org.hibernate.MappingException {
            this.bindCollectionTable();
            this.bindCollectionKey();
            this.bindCollectionIdentifier();
            this.bindCollectionIndex();
            this.bindCollectionElement();
            this.createBackReferences();
            this.collectionBinding.createAllKeys();
            if (ModelBinder.log.isDebugEnabled()) {
                ModelBinder.log.debugf("Mapped collection : %s", this.getPluralAttributeSource().getAttributeRole().getFullPath());
                ModelBinder.log.debugf("   + table -> %s", this.getCollectionBinding().getTable().getName());
                ModelBinder.log.debugf("   + key -> %s", ModelBinder.this.columns(this.getCollectionBinding().getKey()));
                if (this.getCollectionBinding().isIndexed()) {
                    ModelBinder.log.debugf("   + index -> %s", ModelBinder.this.columns(((IndexedCollection)this.getCollectionBinding()).getIndex()));
                }
                if (this.getCollectionBinding().isOneToMany()) {
                    ModelBinder.log.debugf("   + one-to-many -> %s", ((OneToMany)this.getCollectionBinding().getElement()).getReferencedEntityName());
                }
                else {
                    ModelBinder.log.debugf("   + element -> %s", ModelBinder.this.columns(this.getCollectionBinding().getElement()));
                }
            }
        }
        
        private void bindCollectionTable() {
            if (this.pluralAttributeSource.getElementSource() instanceof PluralAttributeElementSourceOneToMany) {
                final PluralAttributeElementSourceOneToMany elementSource = (PluralAttributeElementSourceOneToMany)this.pluralAttributeSource.getElementSource();
                final PersistentClass persistentClass = this.getReferencedEntityBinding(elementSource.getReferencedEntityName());
                this.collectionBinding.setCollectionTable(persistentClass.getTable());
            }
            else {
                final TableSpecificationSource tableSpecSource = this.pluralAttributeSource.getCollectionTableSpecificationSource();
                final Identifier logicalCatalogName = ModelBinder.this.determineCatalogName(tableSpecSource);
                final Identifier logicalSchemaName = ModelBinder.this.determineSchemaName(tableSpecSource);
                final Namespace namespace = ModelBinder.this.database.locateNamespace(logicalCatalogName, logicalSchemaName);
                Table collectionTable;
                if (tableSpecSource instanceof TableSource) {
                    final TableSource tableSource = (TableSource)tableSpecSource;
                    Identifier logicalName;
                    if (StringHelper.isNotEmpty(tableSource.getExplicitTableName())) {
                        logicalName = Identifier.toIdentifier(tableSource.getExplicitTableName(), this.mappingDocument.getMappingDefaults().shouldImplicitlyQuoteIdentifiers());
                    }
                    else {
                        final EntityNaming ownerEntityNaming = new EntityNamingSourceImpl(this.collectionBinding.getOwner().getEntityName(), this.collectionBinding.getOwner().getClassName(), this.collectionBinding.getOwner().getJpaEntityName());
                        final ImplicitCollectionTableNameSource implicitNamingSource = new ImplicitCollectionTableNameSource() {
                            @Override
                            public Identifier getOwningPhysicalTableName() {
                                return AbstractPluralAttributeSecondPass.this.collectionBinding.getOwner().getTable().getNameIdentifier();
                            }
                            
                            @Override
                            public EntityNaming getOwningEntityNaming() {
                                return ownerEntityNaming;
                            }
                            
                            @Override
                            public AttributePath getOwningAttributePath() {
                                return AbstractPluralAttributeSecondPass.this.pluralAttributeSource.getAttributePath();
                            }
                            
                            @Override
                            public MetadataBuildingContext getBuildingContext() {
                                return AbstractPluralAttributeSecondPass.this.mappingDocument;
                            }
                        };
                        logicalName = this.mappingDocument.getBuildingOptions().getImplicitNamingStrategy().determineCollectionTableName(implicitNamingSource);
                    }
                    collectionTable = namespace.createTable(logicalName, identifier -> new Table(ModelBinder.this.metadataBuildingContext.getCurrentContributorName(), namespace, identifier, false));
                }
                else {
                    collectionTable = new Table(ModelBinder.this.metadataBuildingContext.getCurrentContributorName(), namespace, ((InLineViewSource)tableSpecSource).getSelectStatement(), false);
                }
                this.collectionBinding.setCollectionTable(collectionTable);
            }
            if (ModelBinder.log.isDebugEnabled()) {
                ModelBinder.log.debugf("Mapping collection: %s -> %s", this.collectionBinding.getRole(), this.collectionBinding.getCollectionTable().getName());
            }
            if (this.pluralAttributeSource.getCollectionTableComment() != null) {
                this.collectionBinding.getCollectionTable().setComment(this.pluralAttributeSource.getCollectionTableComment());
            }
            if (this.pluralAttributeSource.getCollectionTableCheck() != null) {
                this.collectionBinding.getCollectionTable().addCheckConstraint(this.pluralAttributeSource.getCollectionTableCheck());
            }
        }
        
        protected void createBackReferences() {
            if (this.collectionBinding.isOneToMany() && !this.collectionBinding.isInverse() && !this.collectionBinding.getKey().isNullable()) {
                final String entityName = ((OneToMany)this.collectionBinding.getElement()).getReferencedEntityName();
                final PersistentClass referenced = this.getReferencedEntityBinding(entityName);
                final Backref backref = new Backref();
                backref.setName("_" + this.collectionBinding.getOwnerEntityName() + "." + this.pluralAttributeSource.getName() + "Backref");
                backref.setOptional(true);
                backref.setUpdateable(false);
                backref.setSelectable(false);
                backref.setCollectionRole(this.collectionBinding.getRole());
                backref.setEntityName(this.collectionBinding.getOwner().getEntityName());
                backref.setValue(this.collectionBinding.getKey());
                referenced.addProperty(backref);
                if (ModelBinder.log.isDebugEnabled()) {
                    ModelBinder.log.debugf("Added virtual backref property [%s] : %s", backref.getName(), this.pluralAttributeSource.getAttributeRole().getFullPath());
                }
            }
        }
        
        protected void bindCollectionKey() {
            final PluralAttributeKeySource keySource = this.getPluralAttributeSource().getKeySource();
            final String referencedPropertyName = keySource.getReferencedPropertyName();
            this.getCollectionBinding().setReferencedPropertyName(referencedPropertyName);
            final PersistentClass owner = this.getCollectionBinding().getOwner();
            final KeyValue keyVal = (KeyValue)((referencedPropertyName == null) ? owner.getIdentifier() : owner.getRecursiveProperty(referencedPropertyName).getValue());
            final DependantValue key = new DependantValue(this.mappingDocument, this.getCollectionBinding().getCollectionTable(), keyVal);
            key.setForeignKeyName(keySource.getExplicitForeignKeyName());
            key.setCascadeDeleteEnabled(this.getPluralAttributeSource().getKeySource().isCascadeDeleteEnabled());
            ModelBinder.this.relationalObjectBinder.bindColumnsAndFormulas(this.mappingDocument, this.getPluralAttributeSource().getKeySource().getRelationalValueSources(), key, this.getPluralAttributeSource().getKeySource().areValuesNullableByDefault(), context -> context.getMetadataCollector().getDatabase().toIdentifier("id"));
            key.sortProperties();
            key.createForeignKey();
            this.getCollectionBinding().setKey(key);
            key.setNullable(this.getPluralAttributeSource().getKeySource().areValuesNullableByDefault());
            key.setUpdateable(this.getPluralAttributeSource().getKeySource().areValuesIncludedInUpdateByDefault());
        }
        
        protected void bindCollectionIdentifier() {
            final CollectionIdSource idSource = this.getPluralAttributeSource().getCollectionIdSource();
            if (idSource != null) {
                final IdentifierCollection idBagBinding = (IdentifierCollection)this.getCollectionBinding();
                final BasicValue idBinding = new BasicValue(this.mappingDocument, idBagBinding.getCollectionTable());
                ModelBinder.bindSimpleValueType(this.mappingDocument, idSource.getTypeInformation(), idBinding);
                ModelBinder.this.relationalObjectBinder.bindColumn(this.mappingDocument, idSource.getColumnSource(), idBinding, false, context -> ModelBinder.this.database.toIdentifier("id"));
                idBagBinding.setIdentifier(idBinding);
                ModelBinder.this.makeIdentifier(this.mappingDocument, new IdentifierGeneratorDefinition(idSource.getGeneratorName(), idSource.getParameters()), null, idBinding);
            }
        }
        
        protected void bindCollectionIndex() {
        }
        
        protected void bindCollectionElement() {
            if (ModelBinder.log.isDebugEnabled()) {
                ModelBinder.log.debugf("Binding [%s] element type for a [%s]", this.getPluralAttributeSource().getElementSource().getNature(), this.getPluralAttributeSource().getNature());
            }
            if (this.getPluralAttributeSource().getElementSource() instanceof PluralAttributeElementSourceBasic) {
                final PluralAttributeElementSourceBasic elementSource = (PluralAttributeElementSourceBasic)this.getPluralAttributeSource().getElementSource();
                final BasicValue elementBinding = new BasicValue(this.getMappingDocument(), this.getCollectionBinding().getCollectionTable());
                ModelBinder.bindSimpleValueType(this.getMappingDocument(), elementSource.getExplicitHibernateTypeSource(), elementBinding);
                ModelBinder.this.relationalObjectBinder.bindColumnsAndFormulas(this.mappingDocument, elementSource.getRelationalValueSources(), elementBinding, elementSource.areValuesNullableByDefault(), context -> context.getMetadataCollector().getDatabase().toIdentifier("elt"));
                this.getCollectionBinding().setElement(elementBinding);
                this.getCollectionBinding().setWhere(this.getPluralAttributeSource().getWhere());
            }
            else if (this.getPluralAttributeSource().getElementSource() instanceof PluralAttributeElementSourceEmbedded) {
                final PluralAttributeElementSourceEmbedded elementSource2 = (PluralAttributeElementSourceEmbedded)this.getPluralAttributeSource().getElementSource();
                final Component elementBinding2 = new Component(this.getMappingDocument(), this.getCollectionBinding());
                final EmbeddableSource embeddableSource = elementSource2.getEmbeddableSource();
                ModelBinder.this.bindComponent(this.mappingDocument, embeddableSource, elementBinding2, null, embeddableSource.getAttributePathBase().getProperty(), false);
                this.getCollectionBinding().setElement(elementBinding2);
                this.getCollectionBinding().setWhere(this.getPluralAttributeSource().getWhere());
            }
            else if (this.getPluralAttributeSource().getElementSource() instanceof PluralAttributeElementSourceOneToMany) {
                final PluralAttributeElementSourceOneToMany elementSource3 = (PluralAttributeElementSourceOneToMany)this.getPluralAttributeSource().getElementSource();
                final OneToMany elementBinding3 = new OneToMany(this.getMappingDocument(), this.getCollectionBinding().getOwner());
                this.collectionBinding.setElement(elementBinding3);
                final PersistentClass referencedEntityBinding = this.getReferencedEntityBinding(elementSource3.getReferencedEntityName());
                if (ModelBinder.useEntityWhereClauseForCollections(ModelBinder.this.metadataBuildingContext)) {
                    this.collectionBinding.setWhere(StringHelper.getNonEmptyOrConjunctionIfBothNonEmpty(referencedEntityBinding.getWhere(), this.getPluralAttributeSource().getWhere()));
                }
                else {
                    this.collectionBinding.setWhere(this.getPluralAttributeSource().getWhere());
                }
                elementBinding3.setReferencedEntityName(referencedEntityBinding.getEntityName());
                elementBinding3.setAssociatedClass(referencedEntityBinding);
                elementBinding3.setIgnoreNotFound(elementSource3.isIgnoreNotFound());
            }
            else if (this.getPluralAttributeSource().getElementSource() instanceof PluralAttributeElementSourceManyToMany) {
                final PluralAttributeElementSourceManyToMany elementSource4 = (PluralAttributeElementSourceManyToMany)this.getPluralAttributeSource().getElementSource();
                final ManyToOne elementBinding4 = new ManyToOne(this.getMappingDocument(), this.getCollectionBinding().getCollectionTable());
                ModelBinder.this.relationalObjectBinder.bindColumnsAndFormulas(this.getMappingDocument(), elementSource4.getRelationalValueSources(), elementBinding4, false, context -> context.getMetadataCollector().getDatabase().toIdentifier("elt"));
                elementBinding4.setLazy(elementSource4.getFetchCharacteristics().getFetchTiming() != FetchTiming.IMMEDIATE);
                elementBinding4.setFetchMode((elementSource4.getFetchCharacteristics().getFetchStyle() == FetchStyle.SELECT) ? FetchMode.SELECT : FetchMode.JOIN);
                elementBinding4.setForeignKeyName(elementSource4.getExplicitForeignKeyName());
                elementBinding4.setReferencedEntityName(elementSource4.getReferencedEntityName());
                if (StringHelper.isNotEmpty(elementSource4.getReferencedEntityAttributeName())) {
                    elementBinding4.setReferencedPropertyName(elementSource4.getReferencedEntityAttributeName());
                    elementBinding4.setReferenceToPrimaryKey(false);
                }
                else {
                    elementBinding4.setReferenceToPrimaryKey(true);
                }
                this.getCollectionBinding().setElement(elementBinding4);
                final PersistentClass referencedEntityBinding = this.getReferencedEntityBinding(elementSource4.getReferencedEntityName());
                this.getCollectionBinding().setWhere(this.getPluralAttributeSource().getWhere());
                if (ModelBinder.useEntityWhereClauseForCollections(ModelBinder.this.metadataBuildingContext)) {
                    this.getCollectionBinding().setManyToManyWhere(StringHelper.getNonEmptyOrConjunctionIfBothNonEmpty(referencedEntityBinding.getWhere(), elementSource4.getWhere()));
                }
                else {
                    this.getCollectionBinding().setManyToManyWhere(elementSource4.getWhere());
                }
                this.getCollectionBinding().setManyToManyOrdering(elementSource4.getOrder());
                if ((!CollectionHelper.isEmpty(elementSource4.getFilterSources()) || elementSource4.getWhere() != null) && this.getCollectionBinding().getFetchMode() == FetchMode.JOIN && elementBinding4.getFetchMode() != FetchMode.JOIN) {
                    throw new MappingException(String.format(Locale.ENGLISH, "many-to-many defining filter or where without join fetching is not valid within collection [%s] using join fetching", this.getPluralAttributeSource().getAttributeRole().getFullPath()), this.getMappingDocument().getOrigin());
                }
                for (final FilterSource filterSource : elementSource4.getFilterSources()) {
                    if (filterSource.getName() == null) {
                        if (ModelBinder.log.isDebugEnabled()) {
                            ModelBinder.log.debugf("Encountered filter with no name associated with many-to-many [%s]; skipping", this.getPluralAttributeSource().getAttributeRole().getFullPath());
                        }
                    }
                    else {
                        if (filterSource.getCondition() == null) {
                            throw new MappingException(String.format(Locale.ENGLISH, "No filter condition found for filter [%s] associated with many-to-many [%s]", filterSource.getName(), this.getPluralAttributeSource().getAttributeRole().getFullPath()), this.getMappingDocument().getOrigin());
                        }
                        if (ModelBinder.log.isDebugEnabled()) {
                            ModelBinder.log.debugf("Applying many-to-many filter [%s] as [%s] to collection [%s]", filterSource.getName(), filterSource.getCondition(), this.getPluralAttributeSource().getAttributeRole().getFullPath());
                        }
                        this.getCollectionBinding().addManyToManyFilter(filterSource.getName(), filterSource.getCondition(), filterSource.shouldAutoInjectAliases(), filterSource.getAliasToTableMap(), filterSource.getAliasToEntityMap());
                    }
                }
            }
            else if (this.getPluralAttributeSource().getElementSource() instanceof PluralAttributeElementSourceManyToAny) {
                final PluralAttributeElementSourceManyToAny elementSource5 = (PluralAttributeElementSourceManyToAny)this.getPluralAttributeSource().getElementSource();
                final Any elementBinding5 = new Any(this.getMappingDocument(), this.getCollectionBinding().getCollectionTable());
                ModelBinder.this.bindAny(this.mappingDocument, elementSource5, elementBinding5, this.getPluralAttributeSource().getAttributeRole().append("element"));
                this.getCollectionBinding().setElement(elementBinding5);
                this.getCollectionBinding().setWhere(this.getPluralAttributeSource().getWhere());
            }
        }
        
        private PersistentClass getReferencedEntityBinding(final String referencedEntityName) {
            final PersistentClass entityBinding = this.mappingDocument.getMetadataCollector().getEntityBinding(referencedEntityName);
            if (entityBinding == null) {
                throw new MappingException(String.format(Locale.ENGLISH, "Collection [%s] references an unmapped entity [%s]", this.getPluralAttributeSource().getAttributeRole().getFullPath(), referencedEntityName), this.getMappingDocument().getOrigin());
            }
            return entityBinding;
        }
    }
    
    private class PluralAttributeListSecondPass extends AbstractPluralAttributeSecondPass
    {
        public PluralAttributeListSecondPass(final MappingDocument sourceDocument, final IndexedPluralAttributeSource attributeSource, final List collectionBinding) {
            super(sourceDocument, attributeSource, collectionBinding);
        }
        
        @Override
        public IndexedPluralAttributeSource getPluralAttributeSource() {
            return (IndexedPluralAttributeSource)super.getPluralAttributeSource();
        }
        
        @Override
        public List getCollectionBinding() {
            return (List)super.getCollectionBinding();
        }
        
        @Override
        protected void bindCollectionIndex() {
            ModelBinder.this.bindListOrArrayIndex(this.getMappingDocument(), this.getPluralAttributeSource(), this.getCollectionBinding());
        }
        
        @Override
        protected void createBackReferences() {
            super.createBackReferences();
            ModelBinder.this.createIndexBackRef(this.getMappingDocument(), this.getPluralAttributeSource(), this.getCollectionBinding());
        }
    }
    
    private class PluralAttributeSetSecondPass extends AbstractPluralAttributeSecondPass
    {
        public PluralAttributeSetSecondPass(final MappingDocument sourceDocument, final PluralAttributeSource attributeSource, final Collection collectionBinding) {
            super(sourceDocument, attributeSource, collectionBinding);
        }
    }
    
    private class PluralAttributeMapSecondPass extends AbstractPluralAttributeSecondPass
    {
        public PluralAttributeMapSecondPass(final MappingDocument sourceDocument, final IndexedPluralAttributeSource attributeSource, final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map collectionBinding) {
            super(sourceDocument, attributeSource, collectionBinding);
        }
        
        @Override
        public IndexedPluralAttributeSource getPluralAttributeSource() {
            return (IndexedPluralAttributeSource)super.getPluralAttributeSource();
        }
        
        @Override
        public ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map getCollectionBinding() {
            return (ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map)super.getCollectionBinding();
        }
        
        @Override
        protected void bindCollectionIndex() {
            ModelBinder.this.bindMapKey(this.getMappingDocument(), this.getPluralAttributeSource(), this.getCollectionBinding());
        }
        
        @Override
        protected void createBackReferences() {
            super.createBackReferences();
            boolean indexIsFormula = false;
            for (final Selectable selectable : this.getCollectionBinding().getIndex().getSelectables()) {
                if (selectable.isFormula()) {
                    indexIsFormula = true;
                    break;
                }
            }
            if (this.getCollectionBinding().isOneToMany() && !this.getCollectionBinding().getKey().isNullable() && !this.getCollectionBinding().isInverse() && !indexIsFormula) {
                final String entityName = ((OneToMany)this.getCollectionBinding().getElement()).getReferencedEntityName();
                final PersistentClass referenced = this.getMappingDocument().getMetadataCollector().getEntityBinding(entityName);
                final IndexBackref backref = new IndexBackref();
                backref.setName("_" + this.getCollectionBinding().getOwnerEntityName() + "." + this.getPluralAttributeSource().getName() + "IndexBackref");
                backref.setOptional(true);
                backref.setUpdateable(false);
                backref.setSelectable(false);
                backref.setCollectionRole(this.getCollectionBinding().getRole());
                backref.setEntityName(this.getCollectionBinding().getOwner().getEntityName());
                backref.setValue(this.getCollectionBinding().getIndex());
                referenced.addProperty(backref);
            }
        }
    }
    
    private class PluralAttributeBagSecondPass extends AbstractPluralAttributeSecondPass
    {
        public PluralAttributeBagSecondPass(final MappingDocument sourceDocument, final PluralAttributeSource attributeSource, final Collection collectionBinding) {
            super(sourceDocument, attributeSource, collectionBinding);
        }
    }
    
    private class PluralAttributeIdBagSecondPass extends AbstractPluralAttributeSecondPass
    {
        public PluralAttributeIdBagSecondPass(final MappingDocument sourceDocument, final PluralAttributeSource attributeSource, final Collection collectionBinding) {
            super(sourceDocument, attributeSource, collectionBinding);
        }
    }
    
    private class PluralAttributeArraySecondPass extends AbstractPluralAttributeSecondPass
    {
        public PluralAttributeArraySecondPass(final MappingDocument sourceDocument, final IndexedPluralAttributeSource attributeSource, final Array collectionBinding) {
            super(sourceDocument, attributeSource, collectionBinding);
        }
        
        @Override
        public IndexedPluralAttributeSource getPluralAttributeSource() {
            return (IndexedPluralAttributeSource)super.getPluralAttributeSource();
        }
        
        @Override
        public Array getCollectionBinding() {
            return (Array)super.getCollectionBinding();
        }
        
        @Override
        protected void bindCollectionIndex() {
            ModelBinder.this.bindListOrArrayIndex(this.getMappingDocument(), this.getPluralAttributeSource(), this.getCollectionBinding());
        }
        
        @Override
        protected void createBackReferences() {
            super.createBackReferences();
            ModelBinder.this.createIndexBackRef(this.getMappingDocument(), this.getPluralAttributeSource(), this.getCollectionBinding());
        }
    }
    
    private class PluralAttributePrimitiveArraySecondPass extends AbstractPluralAttributeSecondPass
    {
        public PluralAttributePrimitiveArraySecondPass(final MappingDocument sourceDocument, final IndexedPluralAttributeSource attributeSource, final PrimitiveArray collectionBinding) {
            super(sourceDocument, attributeSource, collectionBinding);
        }
        
        @Override
        public IndexedPluralAttributeSource getPluralAttributeSource() {
            return (IndexedPluralAttributeSource)super.getPluralAttributeSource();
        }
        
        @Override
        public PrimitiveArray getCollectionBinding() {
            return (PrimitiveArray)super.getCollectionBinding();
        }
        
        @Override
        protected void bindCollectionIndex() {
            ModelBinder.this.bindListOrArrayIndex(this.getMappingDocument(), this.getPluralAttributeSource(), this.getCollectionBinding());
        }
        
        @Override
        protected void createBackReferences() {
            super.createBackReferences();
            ModelBinder.this.createIndexBackRef(this.getMappingDocument(), this.getPluralAttributeSource(), this.getCollectionBinding());
        }
    }
    
    private class ManyToOneColumnBinder implements ImplicitColumnNamingSecondPass
    {
        private final MappingDocument mappingDocument;
        private final SingularAttributeSourceManyToOne manyToOneSource;
        private final ManyToOne manyToOneBinding;
        private final String referencedEntityName;
        private final boolean allColumnsNamed;
        
        public ManyToOneColumnBinder(final MappingDocument mappingDocument, final SingularAttributeSourceManyToOne manyToOneSource, final ManyToOne manyToOneBinding, final String referencedEntityName) {
            this.mappingDocument = mappingDocument;
            this.manyToOneSource = manyToOneSource;
            this.manyToOneBinding = manyToOneBinding;
            this.referencedEntityName = referencedEntityName;
            boolean allNamed = true;
            for (final RelationalValueSource relationalValueSource : manyToOneSource.getRelationalValueSources()) {
                if (relationalValueSource instanceof ColumnSource && ((ColumnSource)relationalValueSource).getName() == null) {
                    allNamed = false;
                    break;
                }
            }
            this.allColumnsNamed = allNamed;
        }
        
        public boolean canProcessImmediately() {
            if (this.allColumnsNamed) {
                return true;
            }
            final PersistentClass referencedEntityBinding = this.mappingDocument.getMetadataCollector().getEntityBinding(this.referencedEntityName);
            return referencedEntityBinding != null && this.manyToOneSource.getReferencedEntityAttributeName() == null;
        }
        
        @Override
        public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws ru.elementcraft.commons.__libraries__.org.hibernate.MappingException {
            if (this.allColumnsNamed) {
                ModelBinder.this.relationalObjectBinder.bindColumnsAndFormulas(this.mappingDocument, this.manyToOneSource.getRelationalValueSources(), this.manyToOneBinding, this.manyToOneSource.areValuesNullableByDefault(), context -> {
                    throw new AssertionFailure("Should not be called");
                });
            }
            else {
                final PersistentClass referencedEntityBinding = this.mappingDocument.getMetadataCollector().getEntityBinding(this.referencedEntityName);
                if (referencedEntityBinding == null) {
                    throw new AssertionFailure("Unable to locate referenced entity mapping [" + this.referencedEntityName + "] in order to process many-to-one FK : " + this.manyToOneSource.getAttributeRole().getFullPath());
                }
                ModelBinder.this.relationalObjectBinder.bindColumnsAndFormulas(this.mappingDocument, this.manyToOneSource.getRelationalValueSources(), this.manyToOneBinding, this.manyToOneSource.areValuesNullableByDefault(), context -> ModelBinder.this.implicitNamingStrategy.determineBasicColumnName(new ImplicitBasicColumnNameSource() {
                    final /* synthetic */ LocalMetadataBuildingContext val$context;
                    
                    @Override
                    public AttributePath getAttributePath() {
                        return ManyToOneColumnBinder.this.manyToOneSource.getAttributePath();
                    }
                    
                    @Override
                    public boolean isCollectionElement() {
                        return false;
                    }
                    
                    @Override
                    public MetadataBuildingContext getBuildingContext() {
                        return this.val$context;
                    }
                }));
            }
        }
    }
    
    private static class ManyToOneFkSecondPass extends FkSecondPass
    {
        private final MappingDocument mappingDocument;
        private final ManyToOne manyToOneBinding;
        private final String referencedEntityName;
        private final String referencedEntityAttributeName;
        
        public ManyToOneFkSecondPass(final MappingDocument mappingDocument, final SingularAttributeSourceManyToOne manyToOneSource, final ManyToOne manyToOneBinding, final String referencedEntityName) {
            super(manyToOneBinding, null);
            if (referencedEntityName == null) {
                throw new MappingException("entity name referenced by many-to-one required [" + manyToOneSource.getAttributeRole().getFullPath(), mappingDocument.getOrigin());
            }
            this.mappingDocument = mappingDocument;
            this.manyToOneBinding = manyToOneBinding;
            this.referencedEntityName = referencedEntityName;
            this.referencedEntityAttributeName = manyToOneSource.getReferencedEntityAttributeName();
        }
        
        @Override
        public String getReferencedEntityName() {
            return this.referencedEntityName;
        }
        
        @Override
        public boolean isInPrimaryKey() {
            return false;
        }
        
        @Override
        public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws ru.elementcraft.commons.__libraries__.org.hibernate.MappingException {
            if (this.referencedEntityAttributeName == null) {
                this.manyToOneBinding.createForeignKey();
            }
            else {
                this.manyToOneBinding.createPropertyRefConstraints(this.mappingDocument.getMetadataCollector().getEntityBindingMap());
            }
        }
        
        public boolean canProcessImmediately() {
            final PersistentClass referencedEntityBinding = this.mappingDocument.getMetadataCollector().getEntityBinding(this.referencedEntityName);
            return referencedEntityBinding != null && this.referencedEntityAttributeName != null;
        }
    }
    
    private static class NaturalIdUniqueKeyBinderImpl implements NaturalIdUniqueKeyBinder
    {
        private final MappingDocument mappingDocument;
        private final PersistentClass entityBinding;
        private final java.util.List<Property> attributeBindings;
        
        public NaturalIdUniqueKeyBinderImpl(final MappingDocument mappingDocument, final PersistentClass entityBinding) {
            this.attributeBindings = new ArrayList<Property>();
            this.mappingDocument = mappingDocument;
            this.entityBinding = entityBinding;
        }
        
        @Override
        public void addAttributeBinding(final Property attributeBinding) {
            this.attributeBindings.add(attributeBinding);
        }
        
        @Override
        public void process() {
            ModelBinder.log.debugf("Binding natural-id UniqueKey for entity : %s", this.entityBinding.getEntityName());
            final java.util.List<Identifier> columnNames = new ArrayList<Identifier>();
            final UniqueKey uk = new UniqueKey();
            uk.setTable(this.entityBinding.getTable());
            for (final Property attributeBinding : this.attributeBindings) {
                for (final Selectable selectable : attributeBinding.getSelectables()) {
                    if (selectable instanceof Column) {
                        final Column column = (Column)selectable;
                        uk.addColumn(column);
                        columnNames.add(column.getNameIdentifier(this.mappingDocument));
                    }
                }
                uk.addColumns(attributeBinding.getValue());
            }
            final Identifier ukName = this.mappingDocument.getBuildingOptions().getImplicitNamingStrategy().determineUniqueKeyName(new ImplicitUniqueKeyNameSource() {
                @Override
                public Identifier getTableName() {
                    return NaturalIdUniqueKeyBinderImpl.this.entityBinding.getTable().getNameIdentifier();
                }
                
                @Override
                public java.util.List<Identifier> getColumnNames() {
                    return columnNames;
                }
                
                @Override
                public MetadataBuildingContext getBuildingContext() {
                    return NaturalIdUniqueKeyBinderImpl.this.mappingDocument;
                }
                
                @Override
                public Identifier getUserProvidedIdentifier() {
                    final String name = uk.getName();
                    return (name == null) ? null : Identifier.toIdentifier(name);
                }
            });
            uk.setName(ukName.render(this.mappingDocument.getMetadataCollector().getDatabase().getDialect()));
            this.entityBinding.getTable().addUniqueKey(uk);
        }
    }
}
