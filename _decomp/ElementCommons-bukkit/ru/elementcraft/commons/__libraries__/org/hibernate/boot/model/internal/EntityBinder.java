// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.EntityNaming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitEntityNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.NamingStrategyHelper;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.lang.invoke.SerializedLambda;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Filters;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Access;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SecondaryRows;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SecondaryRow;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ConstraintMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.TableOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheConcurrencyStrategy;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.QueryCacheLayout;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Cacheable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SharedCacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Cache;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NaturalIdCache;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLRestriction;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Where;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ConcreteProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Proxy;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.DiscriminatorValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.NamedEntityGraphDefinition;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedEntityGraphs;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedEntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Persister;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Synchronize;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Subselect;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Loader;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.HQLSelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLSelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLDeleteAll;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLDeletes;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLUpdates;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExecuteUpdateResultCheckStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLInserts;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Immutable;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Mutability;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Polymorphism;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OptimisticLockType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OptimisticLocking;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SelectBeforeUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.DynamicUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.DynamicInsert;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.ReflectionManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.internal.CallbackDefinitionResolverLegacyImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UnionSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SingleTableSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.InheritanceType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Inheritance;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.DiscriminatorFormula;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.DiscriminatorColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ForeignKey;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PrimaryKeyJoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PrimaryKeyJoinColumns;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.DependantValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.JoinedSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.View;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.RowId;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.UniqueConstraint;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SecondaryTables;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SecondaryTable;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SyntheticProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.IdClass;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Tables;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Table;
import java.util.Set;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.TypeBinder;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TypeBinderType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.CheckConstraint;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Check;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Checks;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SoftDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SoftDeletable;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AssociationOverride;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AssociationOverrides;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeOverride;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeOverrides;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Subclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheLayout;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Filter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.PolymorphismType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class EntityBinder
{
    private static final CoreMessageLogger LOG;
    private static final String NATURAL_ID_CACHE_SUFFIX = "##NaturalId";
    private MetadataBuildingContext context;
    private String name;
    private XClass annotatedClass;
    private PersistentClass persistentClass;
    private PolymorphismType polymorphismType;
    private boolean lazy;
    private XClass proxyClass;
    private String where;
    private final Map<String, Join> secondaryTables;
    private final Map<String, Object> secondaryTableJoins;
    private final Map<String, Join> secondaryTablesFromAnnotation;
    private final Map<String, Object> secondaryTableFromAnnotationJoins;
    private final List<Filter> filters;
    private boolean ignoreIdAnnotations;
    private AccessType propertyAccessType;
    private boolean wrapIdsInEmbeddedComponents;
    private String subselect;
    private boolean isCached;
    private String cacheConcurrentStrategy;
    private String cacheRegion;
    private boolean cacheLazyProperty;
    private String naturalIdCacheRegion;
    private CacheLayout queryCacheLayout;
    
    public static void bindEntityClass(final XClass clazzToProcess, final Map<XClass, InheritanceState> inheritanceStates, final Map<String, IdentifierGeneratorDefinition> generators, final MetadataBuildingContext context) {
        if (EntityBinder.LOG.isDebugEnabled()) {
            EntityBinder.LOG.debugf("Binding entity from annotated class: %s", clazzToProcess.getName());
        }
        final InheritanceState inheritanceState = inheritanceStates.get(clazzToProcess);
        final PersistentClass superEntity = getSuperEntity(clazzToProcess, inheritanceStates, context, inheritanceState);
        final PersistentClass persistentClass = makePersistentClass(inheritanceState, superEntity, context);
        checkOverrides(clazzToProcess, superEntity);
        final EntityBinder entityBinder = new EntityBinder(clazzToProcess, persistentClass, context);
        entityBinder.bindEntity();
        entityBinder.bindSubselect();
        entityBinder.bindTables(inheritanceState, superEntity);
        entityBinder.bindCustomSql();
        entityBinder.bindSynchronize();
        entityBinder.bindFilters();
        entityBinder.handleCheckConstraints();
        final PropertyHolder holder = PropertyHolderBuilder.buildPropertyHolder(clazzToProcess, persistentClass, entityBinder, context, inheritanceStates);
        entityBinder.handleInheritance(inheritanceState, superEntity, holder);
        entityBinder.handleIdentifier(holder, inheritanceStates, generators, inheritanceState);
        final InFlightMetadataCollector collector = context.getMetadataCollector();
        if (persistentClass instanceof RootClass) {
            collector.addSecondPass(new CreateKeySecondPass((RootClass)persistentClass));
            bindSoftDelete(clazzToProcess, (RootClass)persistentClass, context);
        }
        if (persistentClass instanceof Subclass) {
            assert superEntity != null;
            superEntity.addSubclass((Subclass)persistentClass);
        }
        collector.addEntityBinding(persistentClass);
        collector.addSecondPass(new SecondaryTableFromAnnotationSecondPass(entityBinder, holder, clazzToProcess));
        collector.addSecondPass(new SecondaryTableSecondPass(entityBinder, holder, clazzToProcess));
        entityBinder.processComplementaryTableDefinitions();
        bindCallbacks(clazzToProcess, persistentClass, context);
        entityBinder.callTypeBinders(persistentClass);
    }
    
    private void bindTables(final InheritanceState inheritanceState, final PersistentClass superEntity) {
        this.handleClassTable(inheritanceState, superEntity);
        this.handleSecondaryTables();
    }
    
    private static void checkOverrides(final XClass clazzToProcess, final PersistentClass superEntity) {
        if (superEntity != null) {
            final AttributeOverrides overrides = clazzToProcess.getAnnotation(AttributeOverrides.class);
            if (overrides != null) {
                for (final AttributeOverride override : overrides.value()) {
                    checkOverride(superEntity, override.name(), clazzToProcess, AttributeOverride.class);
                }
            }
            final AttributeOverride override2 = clazzToProcess.getAnnotation(AttributeOverride.class);
            if (override2 != null) {
                checkOverride(superEntity, override2.name(), clazzToProcess, AttributeOverride.class);
            }
            final AssociationOverrides overrides2 = clazzToProcess.getAnnotation(AssociationOverrides.class);
            if (overrides2 != null) {
                for (final AssociationOverride override3 : overrides2.value()) {
                    checkOverride(superEntity, override3.name(), clazzToProcess, AssociationOverride.class);
                }
            }
            final AssociationOverride override4 = clazzToProcess.getAnnotation(AssociationOverride.class);
            if (override4 != null) {
                checkOverride(superEntity, override4.name(), clazzToProcess, AssociationOverride.class);
            }
        }
    }
    
    private static void checkOverride(final PersistentClass superEntity, final String name, final XClass clazzToProcess, final Class<?> overrideClass) {
        if (superEntity.hasProperty(StringHelper.root(name))) {
            throw new AnnotationException("Property '" + name + "' is inherited from entity '" + superEntity.getEntityName() + "' and may not be overridden using '@" + overrideClass.getSimpleName() + "' in entity subclass '" + clazzToProcess.getName());
        }
    }
    
    private static void bindSoftDelete(final XClass xClass, final RootClass rootClass, final MetadataBuildingContext context) {
        final SoftDelete softDelete = extractSoftDelete(xClass, rootClass, context);
        if (softDelete != null) {
            SoftDeleteHelper.bindSoftDeleteIndicator(softDelete, rootClass, rootClass.getRootTable(), context);
        }
    }
    
    private static SoftDelete extractSoftDelete(final XClass xClass, final RootClass rootClass, final MetadataBuildingContext context) {
        final SoftDelete fromClass = xClass.getAnnotation(SoftDelete.class);
        if (fromClass != null) {
            return fromClass;
        }
        for (MappedSuperclass mappedSuperclass = rootClass.getSuperMappedSuperclass(); mappedSuperclass != null; mappedSuperclass = mappedSuperclass.getSuperMappedSuperclass()) {
            final SoftDelete fromMappedSuperclass = mappedSuperclass.getMappedClass().getAnnotation(SoftDelete.class);
            if (fromMappedSuperclass != null) {
                return fromMappedSuperclass;
            }
        }
        return BinderHelper.extractFromPackage(SoftDelete.class, xClass, context);
    }
    
    private void handleCheckConstraints() {
        if (this.annotatedClass.isAnnotationPresent(Checks.class)) {
            for (final Check check : this.annotatedClass.getAnnotation(Checks.class).value()) {
                this.addCheckToEntity(check);
            }
        }
        else {
            final Check check2 = BinderHelper.getOverridableAnnotation(this.annotatedClass, Check.class, this.context);
            if (check2 != null) {
                this.addCheckToEntity(check2);
            }
        }
    }
    
    private void addCheckToEntity(final Check check) {
        final String name = check.name();
        final String constraint = check.constraints();
        this.persistentClass.addCheckConstraint(name.isEmpty() ? new CheckConstraint(constraint) : new CheckConstraint(name, constraint));
    }
    
    private void callTypeBinders(final PersistentClass persistentClass) {
        for (final Annotation containingAnnotation : HCANNHelper.findContainingAnnotations(this.annotatedClass, TypeBinderType.class)) {
            final TypeBinderType binderType = containingAnnotation.annotationType().getAnnotation(TypeBinderType.class);
            try {
                final TypeBinder binder = (TypeBinder)binderType.binder().newInstance();
                binder.bind(containingAnnotation, this.context, persistentClass);
            }
            catch (final Exception e) {
                throw new AnnotationException("error processing @TypeBinderType annotation '" + containingAnnotation, (Throwable)e);
            }
        }
    }
    
    private void handleIdentifier(final PropertyHolder propertyHolder, final Map<XClass, InheritanceState> inheritanceStates, final Map<String, IdentifierGeneratorDefinition> generators, final InheritanceState inheritanceState) {
        final InheritanceState.ElementsToProcess elementsToProcess = inheritanceState.postProcess(this.persistentClass, this);
        final Set<String> idPropertiesIfIdClass = this.handleIdClass(this.persistentClass, inheritanceState, this.context, propertyHolder, elementsToProcess, inheritanceStates);
        this.processIdPropertiesIfNotAlready(this.persistentClass, inheritanceState, this.context, propertyHolder, generators, idPropertiesIfIdClass, elementsToProcess, inheritanceStates);
    }
    
    private void processComplementaryTableDefinitions() {
        this.processComplementaryTableDefinitions(this.annotatedClass.getAnnotation(Table.class));
        this.processComplementaryTableDefinitions(this.annotatedClass.getAnnotation(Tables.class));
        this.processComplementaryTableDefinitions(this.annotatedClass.getAnnotation(ru.elementcraft.commons.__libraries__.jakarta.persistence.Table.class));
    }
    
    private Set<String> handleIdClass(final PersistentClass persistentClass, final InheritanceState inheritanceState, final MetadataBuildingContext context, final PropertyHolder propertyHolder, final InheritanceState.ElementsToProcess elementsToProcess, final Map<XClass, InheritanceState> inheritanceStates) {
        final Set<String> idPropertiesIfIdClass = new HashSet<String>();
        final boolean isIdClass = this.mapAsIdClass(inheritanceStates, inheritanceState, persistentClass, propertyHolder, elementsToProcess, idPropertiesIfIdClass, context);
        if (!isIdClass) {
            this.setWrapIdsInEmbeddedComponents(elementsToProcess.getIdPropertyCount() > 1);
        }
        return idPropertiesIfIdClass;
    }
    
    private boolean mapAsIdClass(final Map<XClass, InheritanceState> inheritanceStates, final InheritanceState inheritanceState, final PersistentClass persistentClass, final PropertyHolder propertyHolder, final InheritanceState.ElementsToProcess elementsToProcess, final Set<String> idPropertiesIfIdClass, final MetadataBuildingContext context) {
        final XClass classWithIdClass = inheritanceState.getClassWithIdClass(false);
        if (classWithIdClass == null) {
            return false;
        }
        final Class<?> idClassValue = classWithIdClass.getAnnotation(IdClass.class).value();
        final XClass compositeClass = context.getBootstrapContext().getReflectionManager().toXClass(idClassValue);
        final AccessType accessType = this.getPropertyAccessType();
        final PropertyData inferredData = new PropertyPreloadedData(accessType, "id", compositeClass);
        final PropertyData baseInferredData = new PropertyPreloadedData(accessType, "id", classWithIdClass);
        final AccessType propertyAccessor = this.getPropertyAccessor(compositeClass);
        final boolean isFakeIdClass = isIdClassPkOfTheAssociatedEntity(elementsToProcess, compositeClass, inferredData, baseInferredData, propertyAccessor, inheritanceStates, context);
        if (isFakeIdClass) {
            return false;
        }
        final boolean ignoreIdAnnotations = this.isIgnoreIdAnnotations();
        this.setIgnoreIdAnnotations(true);
        final Component idClassComponent = this.bindIdClass(inferredData, baseInferredData, propertyHolder, propertyAccessor, context, inheritanceStates);
        final Component mapper = this.createMapperProperty(inheritanceStates, persistentClass, propertyHolder, context, classWithIdClass, compositeClass, baseInferredData, propertyAccessor, true);
        if (idClassComponent.isSimpleRecord()) {
            mapper.setSimpleRecord(true);
        }
        this.setIgnoreIdAnnotations(ignoreIdAnnotations);
        for (final Property property : mapper.getProperties()) {
            idPropertiesIfIdClass.add(property.getName());
        }
        return true;
    }
    
    private Component createMapperProperty(final Map<XClass, InheritanceState> inheritanceStates, final PersistentClass persistentClass, final PropertyHolder propertyHolder, final MetadataBuildingContext context, final XClass classWithIdClass, final XClass compositeClass, final PropertyData baseInferredData, final AccessType propertyAccessor, final boolean isIdClass) {
        final Component mapper = this.createMapper(inheritanceStates, persistentClass, propertyHolder, context, classWithIdClass, compositeClass, baseInferredData, propertyAccessor, isIdClass);
        final Property mapperProperty = new SyntheticProperty();
        mapperProperty.setName("_identifierMapper");
        mapperProperty.setUpdateable(false);
        mapperProperty.setInsertable(false);
        mapperProperty.setPropertyAccessorName("embedded");
        mapperProperty.setValue(mapper);
        persistentClass.addProperty(mapperProperty);
        return mapper;
    }
    
    private Component createMapper(final Map<XClass, InheritanceState> inheritanceStates, final PersistentClass persistentClass, final PropertyHolder propertyHolder, final MetadataBuildingContext context, final XClass classWithIdClass, final XClass compositeClass, final PropertyData baseInferredData, final AccessType propertyAccessor, final boolean isIdClass) {
        final Component mapper = EmbeddableBinder.fillEmbeddable(propertyHolder, new PropertyPreloadedData(propertyAccessor, "_identifierMapper", compositeClass), baseInferredData, propertyAccessor, false, this, true, true, false, null, null, null, context, inheritanceStates, isIdClass);
        persistentClass.setIdentifierMapper(mapper);
        final MappedSuperclass superclass = BinderHelper.getMappedSuperclassOrNull(classWithIdClass, inheritanceStates, context);
        if (superclass != null) {
            superclass.setDeclaredIdentifierMapper(mapper);
        }
        else {
            persistentClass.setDeclaredIdentifierMapper(mapper);
        }
        return mapper;
    }
    
    private static PropertyData getUniqueIdPropertyFromBaseClass(final PropertyData inferredData, final PropertyData baseInferredData, final AccessType propertyAccessor, final MetadataBuildingContext context) {
        final List<PropertyData> baseClassElements = new ArrayList<PropertyData>();
        final PropertyContainer propContainer = new PropertyContainer(baseInferredData.getClassOrElement(), inferredData.getPropertyClass(), propertyAccessor);
        final int idPropertyCount = PropertyBinder.addElementsOfClass(baseClassElements, propContainer, context, 0);
        assert idPropertyCount == 1;
        return baseClassElements.get(0);
    }
    
    private static boolean isIdClassPkOfTheAssociatedEntity(final InheritanceState.ElementsToProcess elementsToProcess, final XClass compositeClass, final PropertyData inferredData, final PropertyData baseInferredData, final AccessType propertyAccessor, final Map<XClass, InheritanceState> inheritanceStates, final MetadataBuildingContext context) {
        if (elementsToProcess.getIdPropertyCount() != 1) {
            return false;
        }
        final PropertyData idPropertyOnBaseClass = getUniqueIdPropertyFromBaseClass(inferredData, baseInferredData, propertyAccessor, context);
        final InheritanceState state = inheritanceStates.get(idPropertyOnBaseClass.getClassOrElement());
        if (state == null) {
            return false;
        }
        final XClass associatedClassWithIdClass = state.getClassWithIdClass(true);
        if (associatedClassWithIdClass == null) {
            return BinderHelper.hasToOneAnnotation(idPropertyOnBaseClass.getProperty());
        }
        final IdClass idClass = associatedClassWithIdClass.getAnnotation(IdClass.class);
        return context.getBootstrapContext().getReflectionManager().toXClass((Class<Object>)idClass.value()).equals(compositeClass);
    }
    
    private Component bindIdClass(final PropertyData inferredData, final PropertyData baseInferredData, final PropertyHolder propertyHolder, final AccessType propertyAccessor, final MetadataBuildingContext buildingContext, final Map<XClass, InheritanceState> inheritanceStates) {
        propertyHolder.setInIdClass(true);
        final PersistentClass persistentClass = propertyHolder.getPersistentClass();
        if (!(persistentClass instanceof RootClass)) {
            throw new AnnotationException("Entity '" + persistentClass.getEntityName() + "' is a subclass in an entity inheritance hierarchy and may not redefine the identifier of the root entity");
        }
        final RootClass rootClass = (RootClass)persistentClass;
        final Component id = EmbeddableBinder.fillEmbeddable(propertyHolder, inferredData, baseInferredData, propertyAccessor, false, this, true, false, false, null, null, null, buildingContext, inheritanceStates, true);
        id.setKey(true);
        if (rootClass.getIdentifier() != null) {
            throw new AssertionFailure("Entity '" + persistentClass.getEntityName() + "' has an '@IdClass' and may not have an identifier property");
        }
        if (id.getPropertySpan() == 0) {
            throw new AnnotationException("Class '" + id.getComponentClassName() + " is the '@IdClass' for the entity '" + persistentClass.getEntityName() + "' but has no persistent properties");
        }
        rootClass.setIdentifier(id);
        handleIdGenerator(inferredData, buildingContext, id);
        rootClass.setEmbeddedIdentifier(inferredData.getPropertyClass() == null);
        propertyHolder.setInIdClass(null);
        return id;
    }
    
    private static void handleIdGenerator(final PropertyData inferredData, final MetadataBuildingContext buildingContext, final Component id) {
        if (buildingContext.getBootstrapContext().getJpaCompliance().isGlobalGeneratorScopeEnabled()) {
            buildingContext.getMetadataCollector().addSecondPass(new IdGeneratorResolverSecondPass(id, inferredData.getProperty(), "assigned", "", buildingContext));
        }
        else {
            GeneratorBinder.makeIdGenerator(id, inferredData.getProperty(), "assigned", "", buildingContext, Collections.emptyMap());
        }
    }
    
    private void handleSecondaryTables() {
        final SecondaryTable secTable = this.annotatedClass.getAnnotation(SecondaryTable.class);
        final SecondaryTables secTables = this.annotatedClass.getAnnotation(SecondaryTables.class);
        if (secTables != null) {
            for (final SecondaryTable tab : secTables.value()) {
                this.addJoin(tab, null, false);
            }
        }
        else if (secTable != null) {
            this.addJoin(secTable, null, false);
        }
    }
    
    private void handleClassTable(final InheritanceState inheritanceState, final PersistentClass superEntity) {
        final boolean hasTableAnnotation = this.annotatedClass.isAnnotationPresent(ru.elementcraft.commons.__libraries__.jakarta.persistence.Table.class);
        String table;
        String schema;
        String catalog;
        UniqueConstraint[] uniqueConstraints;
        if (hasTableAnnotation) {
            final ru.elementcraft.commons.__libraries__.jakarta.persistence.Table tableAnnotation = this.annotatedClass.getAnnotation(ru.elementcraft.commons.__libraries__.jakarta.persistence.Table.class);
            table = tableAnnotation.name();
            schema = tableAnnotation.schema();
            catalog = tableAnnotation.catalog();
            uniqueConstraints = tableAnnotation.uniqueConstraints();
        }
        else {
            schema = "";
            table = "";
            catalog = "";
            uniqueConstraints = new UniqueConstraint[0];
        }
        if (inheritanceState.hasTable()) {
            this.createTable(inheritanceState, superEntity, schema, table, catalog, uniqueConstraints);
        }
        else {
            if (hasTableAnnotation) {
                throw new AnnotationException("Entity '" + this.annotatedClass.getName() + "' is a subclass in a 'SINGLE_TABLE' hierarchy and may not be annotated '@Table' (the root class declares the table mapping for the hierarchy)");
            }
            this.bindTableForDiscriminatedSubclass(superEntity.getEntityName());
        }
    }
    
    private void createTable(final InheritanceState inheritanceState, final PersistentClass superEntity, final String schema, final String table, final String catalog, final UniqueConstraint[] uniqueConstraints) {
        final RowId rowId = this.annotatedClass.getAnnotation(RowId.class);
        final View view = this.annotatedClass.getAnnotation(View.class);
        this.bindTable(schema, catalog, table, uniqueConstraints, (rowId == null) ? null : rowId.value(), (view == null) ? null : view.query(), inheritanceState.hasDenormalizedTable() ? this.context.getMetadataCollector().getEntityTableXref(superEntity.getEntityName()) : null);
    }
    
    private void handleInheritance(final InheritanceState inheritanceState, final PersistentClass superEntity, final PropertyHolder propertyHolder) {
        boolean isJoinedSubclass = false;
        switch (inheritanceState.getType()) {
            case JOINED: {
                this.joinedInheritance(inheritanceState, superEntity, propertyHolder);
                isJoinedSubclass = inheritanceState.hasParents();
                break;
            }
            case SINGLE_TABLE: {
                this.singleTableInheritance(inheritanceState, propertyHolder);
                isJoinedSubclass = false;
                break;
            }
            case TABLE_PER_CLASS: {
                isJoinedSubclass = false;
                break;
            }
            default: {
                throw new AssertionFailure("Unrecognized InheritanceType");
            }
        }
        this.bindDiscriminatorValue();
        if (!isJoinedSubclass) {
            this.checkNoJoinColumns();
            this.checkNoOnDelete();
        }
    }
    
    private void singleTableInheritance(final InheritanceState inheritanceState, final PropertyHolder holder) {
        final AnnotatedDiscriminatorColumn discriminatorColumn = this.processSingleTableDiscriminatorProperties(inheritanceState);
        if (!inheritanceState.hasParents()) {
            final RootClass rootClass = (RootClass)this.persistentClass;
            if (inheritanceState.hasSiblings() || (discriminatorColumn != null && !discriminatorColumn.isImplicit())) {
                this.bindDiscriminatorColumnToRootPersistentClass(rootClass, discriminatorColumn, holder);
                if (this.context.getBuildingOptions().shouldImplicitlyForceDiscriminatorInSelect()) {
                    rootClass.setForceDiscriminator(true);
                }
            }
        }
    }
    
    private void joinedInheritance(final InheritanceState state, final PersistentClass superEntity, final PropertyHolder holder) {
        if (state.hasParents()) {
            final AnnotatedJoinColumns joinColumns = subclassJoinColumns(this.annotatedClass, superEntity, this.context);
            final JoinedSubclass jsc = (JoinedSubclass)this.persistentClass;
            final DependantValue key = new DependantValue(this.context, jsc.getTable(), jsc.getIdentifier());
            jsc.setKey(key);
            handleForeignKeys(this.annotatedClass, this.context, key);
            final OnDelete onDelete = this.annotatedClass.getAnnotation(OnDelete.class);
            key.setOnDeleteAction((onDelete == null) ? null : onDelete.action());
            this.context.getMetadataCollector().addSecondPass(new JoinedSubclassFkSecondPass(jsc, joinColumns, key, this.context));
            this.context.getMetadataCollector().addSecondPass(new CreateKeySecondPass(jsc));
        }
        final AnnotatedDiscriminatorColumn discriminatorColumn = this.processJoinedDiscriminatorProperties(state);
        if (!state.hasParents()) {
            final RootClass rootClass = (RootClass)this.persistentClass;
            if (discriminatorColumn != null && (state.hasSiblings() || !discriminatorColumn.isImplicit())) {
                this.bindDiscriminatorColumnToRootPersistentClass(rootClass, discriminatorColumn, holder);
                if (this.context.getBuildingOptions().shouldImplicitlyForceDiscriminatorInSelect()) {
                    rootClass.setForceDiscriminator(true);
                }
            }
        }
    }
    
    private void checkNoJoinColumns() {
        if (this.annotatedClass.isAnnotationPresent(PrimaryKeyJoinColumns.class) || this.annotatedClass.isAnnotationPresent(PrimaryKeyJoinColumn.class)) {
            throw new AnnotationException("Entity class '" + this.annotatedClass.getName() + "' may not specify a '@PrimaryKeyJoinColumn'");
        }
    }
    
    private void checkNoOnDelete() {
        if (this.annotatedClass.isAnnotationPresent(OnDelete.class)) {
            throw new AnnotationException("Entity class '" + this.annotatedClass.getName() + "' may not be annotated '@OnDelete'");
        }
    }
    
    private static void handleForeignKeys(final XClass clazzToProcess, final MetadataBuildingContext context, final DependantValue key) {
        final PrimaryKeyJoinColumn pkJoinColumn = clazzToProcess.getAnnotation(PrimaryKeyJoinColumn.class);
        final PrimaryKeyJoinColumns pkJoinColumns = clazzToProcess.getAnnotation(PrimaryKeyJoinColumns.class);
        final boolean noConstraintByDefault = context.getBuildingOptions().isNoConstraintByDefault();
        if ((pkJoinColumn != null && BinderHelper.noConstraint(pkJoinColumn.foreignKey(), noConstraintByDefault)) || (pkJoinColumns != null && BinderHelper.noConstraint(pkJoinColumns.foreignKey(), noConstraintByDefault))) {
            key.disableForeignKey();
        }
        else {
            final ForeignKey fk = clazzToProcess.getAnnotation(ForeignKey.class);
            if (fk != null && StringHelper.isNotEmpty(fk.name())) {
                key.setForeignKeyName(fk.name());
            }
            else {
                final ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey foreignKey = clazzToProcess.getAnnotation(ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey.class);
                if (BinderHelper.noConstraint(foreignKey, noConstraintByDefault)) {
                    key.disableForeignKey();
                }
                else if (foreignKey != null) {
                    key.setForeignKeyName(StringHelper.nullIfEmpty(foreignKey.name()));
                    key.setForeignKeyDefinition(StringHelper.nullIfEmpty(foreignKey.foreignKeyDefinition()));
                }
                else if (noConstraintByDefault) {
                    key.disableForeignKey();
                }
                else if (pkJoinColumns != null) {
                    key.setForeignKeyName(StringHelper.nullIfEmpty(pkJoinColumns.foreignKey().name()));
                    key.setForeignKeyDefinition(StringHelper.nullIfEmpty(pkJoinColumns.foreignKey().foreignKeyDefinition()));
                }
                else if (pkJoinColumn != null) {
                    key.setForeignKeyName(StringHelper.nullIfEmpty(pkJoinColumn.foreignKey().name()));
                    key.setForeignKeyDefinition(StringHelper.nullIfEmpty(pkJoinColumn.foreignKey().foreignKeyDefinition()));
                }
            }
        }
    }
    
    private void bindDiscriminatorColumnToRootPersistentClass(final RootClass rootClass, final AnnotatedDiscriminatorColumn discriminatorColumn, final PropertyHolder holder) {
        if (rootClass.getDiscriminator() == null) {
            if (discriminatorColumn == null) {
                throw new AssertionFailure("discriminator column should have been built");
            }
            final AnnotatedColumns columns = new AnnotatedColumns();
            columns.setPropertyHolder(holder);
            columns.setBuildingContext(this.context);
            columns.setJoins(this.secondaryTables);
            discriminatorColumn.setParent(columns);
            final BasicValue discriminatorColumnBinding = new BasicValue(this.context, rootClass.getTable());
            rootClass.setDiscriminator(discriminatorColumnBinding);
            discriminatorColumn.linkWithValue(discriminatorColumnBinding);
            discriminatorColumnBinding.setTypeName(discriminatorColumn.getDiscriminatorTypeName());
            rootClass.setPolymorphic(true);
            final String rootEntityName = rootClass.getEntityName();
            EntityBinder.LOG.tracev("Setting discriminator for entity {0}", rootEntityName);
            this.context.getMetadataCollector().addSecondPass(new NullableDiscriminatorColumnSecondPass(rootEntityName));
        }
    }
    
    private AnnotatedDiscriminatorColumn processSingleTableDiscriminatorProperties(final InheritanceState inheritanceState) {
        final DiscriminatorColumn discriminatorColumn = this.annotatedClass.getAnnotation(DiscriminatorColumn.class);
        final DiscriminatorFormula discriminatorFormula = BinderHelper.getOverridableAnnotation(this.annotatedClass, DiscriminatorFormula.class, this.context);
        if (!inheritanceState.hasParents() || this.annotatedClass.isAnnotationPresent(Inheritance.class)) {
            return AnnotatedDiscriminatorColumn.buildDiscriminatorColumn(discriminatorColumn, discriminatorFormula, null, "DTYPE", this.context);
        }
        if (discriminatorColumn != null) {
            throw new AnnotationException("Entity class '" + this.annotatedClass.getName() + "' is annotated '@DiscriminatorColumn' but it is not the root of the entity inheritance hierarchy");
        }
        if (discriminatorFormula != null) {
            throw new AnnotationException("Entity class '" + this.annotatedClass.getName() + "' is annotated '@DiscriminatorFormula' but it is not the root of the entity inheritance hierarchy");
        }
        return null;
    }
    
    private AnnotatedDiscriminatorColumn processJoinedDiscriminatorProperties(final InheritanceState inheritanceState) {
        if (this.annotatedClass.isAnnotationPresent(DiscriminatorFormula.class)) {
            throw new AnnotationException("Entity class '" + this.annotatedClass.getName() + "' has 'JOINED' inheritance and is annotated '@DiscriminatorFormula'");
        }
        final DiscriminatorColumn discriminatorColumn = this.annotatedClass.getAnnotation(DiscriminatorColumn.class);
        if (!inheritanceState.hasParents() || this.annotatedClass.isAnnotationPresent(Inheritance.class)) {
            return this.useDiscriminatorColumnForJoined(discriminatorColumn) ? AnnotatedDiscriminatorColumn.buildDiscriminatorColumn(discriminatorColumn, null, null, "DTYPE", this.context) : null;
        }
        if (discriminatorColumn != null) {
            throw new AnnotationException("Entity class '" + this.annotatedClass.getName() + "' is annotated '@DiscriminatorColumn' but it is not the root of the entity inheritance hierarchy");
        }
        return null;
    }
    
    private boolean useDiscriminatorColumnForJoined(final DiscriminatorColumn discriminatorColumn) {
        if (discriminatorColumn != null) {
            final boolean ignore = this.context.getBuildingOptions().ignoreExplicitDiscriminatorsForJoinedInheritance();
            if (ignore) {
                EntityBinder.LOG.debugf("Ignoring explicit @DiscriminatorColumn annotation on: %s", this.annotatedClass.getName());
            }
            return !ignore;
        }
        final boolean createImplicit = this.context.getBuildingOptions().createImplicitDiscriminatorsForJoinedInheritance();
        if (createImplicit) {
            EntityBinder.LOG.debugf("Inferring implicit @DiscriminatorColumn using defaults for: %s", this.annotatedClass.getName());
        }
        return createImplicit;
    }
    
    private void processIdPropertiesIfNotAlready(final PersistentClass persistentClass, final InheritanceState inheritanceState, final MetadataBuildingContext context, final PropertyHolder propertyHolder, final Map<String, IdentifierGeneratorDefinition> generators, final Set<String> idPropertiesIfIdClass, final InheritanceState.ElementsToProcess elementsToProcess, final Map<XClass, InheritanceState> inheritanceStates) {
        final Set<String> missingIdProperties = new HashSet<String>(idPropertiesIfIdClass);
        final Set<String> missingEntityProperties = new HashSet<String>();
        for (final PropertyData propertyAnnotatedElement : elementsToProcess.getElements()) {
            final String propertyName = propertyAnnotatedElement.getPropertyName();
            if (!idPropertiesIfIdClass.contains(propertyName)) {
                final XProperty property = propertyAnnotatedElement.getProperty();
                final boolean hasIdAnnotation = PropertyBinder.hasIdAnnotation(property);
                if (!idPropertiesIfIdClass.isEmpty() && !this.isIgnoreIdAnnotations() && hasIdAnnotation) {
                    missingEntityProperties.add(propertyName);
                }
                else {
                    final boolean subclassAndSingleTableStrategy = inheritanceState.getType() == InheritanceType.SINGLE_TABLE && inheritanceState.hasParents();
                    if (!hasIdAnnotation && property.isAnnotationPresent(GeneratedValue.class)) {
                        throw new AnnotationException("Property '" + BinderHelper.getPath(propertyHolder, propertyAnnotatedElement) + "' is annotated @GeneratedValue but is not part of an identifier");
                    }
                    PropertyBinder.processElementAnnotations(propertyHolder, subclassAndSingleTableStrategy ? Nullability.FORCED_NULL : Nullability.NO_CONSTRAINT, propertyAnnotatedElement, generators, this, false, false, false, context, inheritanceStates);
                }
            }
            else {
                missingIdProperties.remove(propertyName);
            }
        }
        if (!missingIdProperties.isEmpty()) {
            throw new AnnotationException("Entity '" + persistentClass.getEntityName() + "' has an '@IdClass' with properties " + getMissingPropertiesString(missingIdProperties) + " which do not match properties of the entity class");
        }
        if (!missingEntityProperties.isEmpty()) {
            throw new AnnotationException("Entity '" + persistentClass.getEntityName() + "' has '@Id' annotated properties " + getMissingPropertiesString(missingEntityProperties) + " which do not match properties of the specified '@IdClass'");
        }
    }
    
    private static String getMissingPropertiesString(final Set<String> propertyNames) {
        final StringBuilder sb = new StringBuilder();
        for (final String property : propertyNames) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("'").append(property).append("'");
        }
        return sb.toString();
    }
    
    private static PersistentClass makePersistentClass(final InheritanceState inheritanceState, final PersistentClass superEntity, final MetadataBuildingContext metadataBuildingContext) {
        if (!inheritanceState.hasParents()) {
            return new RootClass(metadataBuildingContext);
        }
        switch (inheritanceState.getType()) {
            case SINGLE_TABLE: {
                return new SingleTableSubclass(superEntity, metadataBuildingContext);
            }
            case JOINED: {
                return new JoinedSubclass(superEntity, metadataBuildingContext);
            }
            case TABLE_PER_CLASS: {
                return new UnionSubclass(superEntity, metadataBuildingContext);
            }
            default: {
                throw new AssertionFailure("Unknown inheritance type: " + inheritanceState.getType());
            }
        }
    }
    
    private static AnnotatedJoinColumns subclassJoinColumns(final XClass clazzToProcess, final PersistentClass superEntity, final MetadataBuildingContext context) {
        final AnnotatedJoinColumns joinColumns = new AnnotatedJoinColumns();
        joinColumns.setBuildingContext(context);
        final PrimaryKeyJoinColumns primaryKeyJoinColumns = clazzToProcess.getAnnotation(PrimaryKeyJoinColumns.class);
        if (primaryKeyJoinColumns != null) {
            final PrimaryKeyJoinColumn[] columns = primaryKeyJoinColumns.value();
            if (columns.length > 0) {
                for (final PrimaryKeyJoinColumn column : columns) {
                    AnnotatedJoinColumn.buildInheritanceJoinColumn(column, null, superEntity.getIdentifier(), joinColumns, context);
                }
            }
            else {
                AnnotatedJoinColumn.buildInheritanceJoinColumn(clazzToProcess.getAnnotation(PrimaryKeyJoinColumn.class), null, superEntity.getIdentifier(), joinColumns, context);
            }
        }
        else {
            AnnotatedJoinColumn.buildInheritanceJoinColumn(clazzToProcess.getAnnotation(PrimaryKeyJoinColumn.class), null, superEntity.getIdentifier(), joinColumns, context);
        }
        EntityBinder.LOG.trace("Subclass joined column(s) created");
        return joinColumns;
    }
    
    private static PersistentClass getSuperEntity(final XClass clazzToProcess, final Map<XClass, InheritanceState> inheritanceStates, final MetadataBuildingContext context, final InheritanceState inheritanceState) {
        final InheritanceState superState = InheritanceState.getInheritanceStateOfSuperEntity(clazzToProcess, inheritanceStates);
        if (superState == null) {
            return null;
        }
        final PersistentClass superEntity = context.getMetadataCollector().getEntityBinding(superState.getClazz().getName());
        if (superEntity == null && inheritanceState.hasParents()) {
            throw new AssertionFailure("Subclass has to be bound after its parent class: " + superState.getClazz().getName());
        }
        return superEntity;
    }
    
    private static void bindCallbacks(final XClass entityClass, final PersistentClass persistentClass, final MetadataBuildingContext context) {
        final ReflectionManager reflection = context.getBootstrapContext().getReflectionManager();
        for (final CallbackType callbackType : CallbackType.values()) {
            persistentClass.addCallbackDefinitions(CallbackDefinitionResolverLegacyImpl.resolveEntityCallbacks(reflection, entityClass, callbackType));
        }
        context.getMetadataCollector().addSecondPass(persistentClasses -> {
            persistentClass.getDeclaredProperties().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Property property = iterator.next();
                final Class<?> mappedClass = persistentClass.getMappedClass();
                if (property.isComposite()) {
                    CallbackType.values();
                    final CallbackType[] array;
                    int j = 0;
                    for (int length2 = array.length; j < length2; ++j) {
                        final CallbackType type = array[j];
                        property.addCallbackDefinitions(CallbackDefinitionResolverLegacyImpl.resolveEmbeddableCallbacks(reflection, mappedClass, property, type));
                    }
                }
            }
        });
    }
    
    public boolean wrapIdsInEmbeddedComponents() {
        return this.wrapIdsInEmbeddedComponents;
    }
    
    public EntityBinder() {
        this.secondaryTables = new HashMap<String, Join>();
        this.secondaryTableJoins = new HashMap<String, Object>();
        this.secondaryTablesFromAnnotation = new HashMap<String, Join>();
        this.secondaryTableFromAnnotationJoins = new HashMap<String, Object>();
        this.filters = new ArrayList<Filter>();
        this.propertyAccessType = AccessType.DEFAULT;
    }
    
    public EntityBinder(final XClass annotatedClass, final PersistentClass persistentClass, final MetadataBuildingContext context) {
        this.secondaryTables = new HashMap<String, Join>();
        this.secondaryTableJoins = new HashMap<String, Object>();
        this.secondaryTablesFromAnnotation = new HashMap<String, Join>();
        this.secondaryTableFromAnnotationJoins = new HashMap<String, Object>();
        this.filters = new ArrayList<Filter>();
        this.propertyAccessType = AccessType.DEFAULT;
        this.context = context;
        this.persistentClass = persistentClass;
        this.annotatedClass = annotatedClass;
    }
    
    public boolean isPropertyDefinedInSuperHierarchy(final String name) {
        return this.persistentClass != null && this.persistentClass.isPropertyDefinedInSuperHierarchy(name);
    }
    
    private void bindRowManagement() {
        final DynamicInsert dynamicInsertAnn = this.annotatedClass.getAnnotation(DynamicInsert.class);
        this.persistentClass.setDynamicInsert(dynamicInsertAnn != null && dynamicInsertAnn.value());
        final DynamicUpdate dynamicUpdateAnn = this.annotatedClass.getAnnotation(DynamicUpdate.class);
        this.persistentClass.setDynamicUpdate(dynamicUpdateAnn != null && dynamicUpdateAnn.value());
        if (this.persistentClass.useDynamicInsert() && this.annotatedClass.isAnnotationPresent(SQLInsert.class)) {
            throw new AnnotationException("Entity '" + this.name + "' is annotated both '@DynamicInsert' and '@SQLInsert'");
        }
        if (this.persistentClass.useDynamicUpdate() && this.annotatedClass.isAnnotationPresent(SQLUpdate.class)) {
            throw new AnnotationException("Entity '" + this.name + "' is annotated both '@DynamicUpdate' and '@SQLUpdate'");
        }
        final SelectBeforeUpdate selectBeforeUpdateAnn = this.annotatedClass.getAnnotation(SelectBeforeUpdate.class);
        this.persistentClass.setSelectBeforeUpdate(selectBeforeUpdateAnn != null && selectBeforeUpdateAnn.value());
    }
    
    private void bindOptimisticLocking() {
        final OptimisticLocking optimisticLockingAnn = this.annotatedClass.getAnnotation(OptimisticLocking.class);
        this.persistentClass.setOptimisticLockStyle(OptimisticLockStyle.fromLockType((optimisticLockingAnn == null) ? OptimisticLockType.VERSION : optimisticLockingAnn.type()));
    }
    
    private void bindPolymorphism() {
        final Polymorphism polymorphismAnn = this.annotatedClass.getAnnotation(Polymorphism.class);
        this.polymorphismType = ((polymorphismAnn == null) ? PolymorphismType.IMPLICIT : polymorphismAnn.type());
    }
    
    private void bindEntityAnnotation() {
        final Entity entity = this.annotatedClass.getAnnotation(Entity.class);
        if (entity == null) {
            throw new AssertionFailure("@Entity should never be missing");
        }
        final String entityName = entity.name();
        this.name = (entityName.isEmpty() ? StringHelper.unqualify(this.annotatedClass.getName()) : entityName);
    }
    
    public boolean isRootEntity() {
        return this.persistentClass instanceof RootClass;
    }
    
    public void bindEntity() {
        this.bindEntityAnnotation();
        this.bindRowManagement();
        this.bindOptimisticLocking();
        this.bindPolymorphism();
        this.bindProxy();
        this.bindConcreteProxy();
        this.bindWhere();
        this.bindCache();
        this.bindNaturalIdCache();
        this.bindFiltersInHierarchy();
        this.persistentClass.setAbstract(this.annotatedClass.isAbstract());
        this.persistentClass.setClassName(this.annotatedClass.getName());
        this.persistentClass.setJpaEntityName(this.name);
        this.persistentClass.setEntityName(this.annotatedClass.getName());
        this.persistentClass.setCached(this.isCached);
        this.persistentClass.setLazy(this.lazy);
        this.persistentClass.setQueryCacheLayout(this.queryCacheLayout);
        if (this.proxyClass != null) {
            this.persistentClass.setProxyInterfaceName(this.proxyClass.getName());
        }
        if (this.persistentClass instanceof RootClass) {
            this.bindRootEntity();
        }
        else if (!this.isMutable()) {
            throw new AnnotationException("Entity class '" + this.annotatedClass.getName() + "' is annotated '@Immutable' but it is a subclass in an entity inheritance hierarchy (only root classes may declare mutability)");
        }
        this.ensureNoMutabilityPlan();
        this.bindCustomPersister();
        this.bindCustomLoader();
        this.registerImportName();
        this.processNamedEntityGraphs();
    }
    
    private void ensureNoMutabilityPlan() {
        if (this.annotatedClass.isAnnotationPresent(Mutability.class)) {
            throw new MappingException("@Mutability is not allowed on entity");
        }
    }
    
    private boolean isMutable() {
        return !this.annotatedClass.isAnnotationPresent(Immutable.class);
    }
    
    private void registerImportName() {
        EntityBinder.LOG.debugf("Import with entity name %s", this.name);
        try {
            this.context.getMetadataCollector().addImport(this.name, this.persistentClass.getEntityName());
            final String entityName = this.persistentClass.getEntityName();
            if (!entityName.equals(this.name)) {
                this.context.getMetadataCollector().addImport(entityName, entityName);
            }
        }
        catch (final MappingException me) {
            throw new AnnotationException("Use of the same entity name twice: " + this.name, (Throwable)me);
        }
    }
    
    private void bindRootEntity() {
        final RootClass rootClass = (RootClass)this.persistentClass;
        rootClass.setMutable(this.isMutable());
        rootClass.setExplicitPolymorphism(this.polymorphismType == PolymorphismType.EXPLICIT);
        if (StringHelper.isNotEmpty(this.where)) {
            rootClass.setWhere(this.where);
        }
        if (this.cacheConcurrentStrategy != null) {
            rootClass.setCacheConcurrencyStrategy(this.cacheConcurrentStrategy);
            rootClass.setCacheRegionName(this.cacheRegion);
            rootClass.setLazyPropertiesCacheable(this.cacheLazyProperty);
        }
        rootClass.setNaturalIdCacheRegionName(this.naturalIdCacheRegion);
    }
    
    private void bindCustomSql() {
        final String primaryTableName = this.persistentClass.getTable().getName();
        SQLInsert sqlInsert = this.findMatchingSqlAnnotation(primaryTableName, SQLInsert.class, SQLInserts.class);
        if (sqlInsert == null) {
            sqlInsert = this.findMatchingSqlAnnotation("", SQLInsert.class, SQLInserts.class);
        }
        if (sqlInsert != null) {
            this.persistentClass.setCustomSQLInsert(sqlInsert.sql().trim(), sqlInsert.callable(), ExecuteUpdateResultCheckStyle.fromResultCheckStyle(sqlInsert.check()));
            if (sqlInsert.verify() != Expectation.class) {
                this.persistentClass.setInsertExpectation(ReflectHelper.getDefaultSupplier(sqlInsert.verify()));
            }
        }
        SQLUpdate sqlUpdate = this.findMatchingSqlAnnotation(primaryTableName, SQLUpdate.class, SQLUpdates.class);
        if (sqlUpdate == null) {
            sqlUpdate = this.findMatchingSqlAnnotation("", SQLUpdate.class, SQLUpdates.class);
        }
        if (sqlUpdate != null) {
            this.persistentClass.setCustomSQLUpdate(sqlUpdate.sql().trim(), sqlUpdate.callable(), ExecuteUpdateResultCheckStyle.fromResultCheckStyle(sqlUpdate.check()));
            if (sqlUpdate.verify() != Expectation.class) {
                this.persistentClass.setUpdateExpectation(ReflectHelper.getDefaultSupplier(sqlUpdate.verify()));
            }
        }
        SQLDelete sqlDelete = this.findMatchingSqlAnnotation(primaryTableName, SQLDelete.class, SQLDeletes.class);
        if (sqlDelete == null) {
            sqlDelete = this.findMatchingSqlAnnotation("", SQLDelete.class, SQLDeletes.class);
        }
        if (sqlDelete != null) {
            this.persistentClass.setCustomSQLDelete(sqlDelete.sql().trim(), sqlDelete.callable(), ExecuteUpdateResultCheckStyle.fromResultCheckStyle(sqlDelete.check()));
            if (sqlDelete.verify() != Expectation.class) {
                this.persistentClass.setDeleteExpectation(ReflectHelper.getDefaultSupplier(sqlDelete.verify()));
            }
        }
        final SQLDeleteAll sqlDeleteAll = this.annotatedClass.getAnnotation(SQLDeleteAll.class);
        if (sqlDeleteAll != null) {
            throw new AnnotationException("@SQLDeleteAll does not apply to entities: " + this.persistentClass.getEntityName());
        }
        final SQLSelect sqlSelect = BinderHelper.getOverridableAnnotation(this.annotatedClass, SQLSelect.class, this.context);
        if (sqlSelect != null) {
            final String loaderName = this.persistentClass.getEntityName() + "$SQLSelect";
            this.persistentClass.setLoaderName(loaderName);
            QueryBinder.bindNativeQuery(loaderName, sqlSelect, this.annotatedClass, this.context);
        }
        final HQLSelect hqlSelect = this.annotatedClass.getAnnotation(HQLSelect.class);
        if (hqlSelect != null) {
            final String loaderName2 = this.persistentClass.getEntityName() + "$HQLSelect";
            this.persistentClass.setLoaderName(loaderName2);
            QueryBinder.bindQuery(loaderName2, hqlSelect, this.context);
        }
    }
    
    private void bindCustomLoader() {
        final Loader loader = this.annotatedClass.getAnnotation(Loader.class);
        if (loader != null) {
            this.persistentClass.setLoaderName(loader.namedQuery());
        }
    }
    
    private void bindSubselect() {
        final Subselect subselect = this.annotatedClass.getAnnotation(Subselect.class);
        if (subselect != null) {
            this.subselect = subselect.value();
        }
    }
    
    private void bindFilters() {
        for (final Filter filter : this.filters) {
            String condition = filter.condition();
            if (condition.isEmpty()) {
                condition = this.getDefaultFilterCondition(filter.name());
            }
            this.persistentClass.addFilter(filter.name(), condition, filter.deduceAliasInjectionPoints(), BinderHelper.toAliasTableMap(filter.aliases()), BinderHelper.toAliasEntityMap(filter.aliases()));
        }
    }
    
    private String getDefaultFilterCondition(final String filterName) {
        final FilterDefinition definition = this.context.getMetadataCollector().getFilterDefinition(filterName);
        if (definition == null) {
            throw new AnnotationException("Entity '" + this.name + "' has a '@Filter' for an undefined filter named '" + filterName);
        }
        final String condition = definition.getDefaultFilterCondition();
        if (StringHelper.isEmpty(condition)) {
            throw new AnnotationException("Entity '" + this.name + "' has a '@Filter' with no 'condition' and no default condition was given by the '@FilterDef' named '" + filterName);
        }
        return condition;
    }
    
    private void bindSynchronize() {
        if (this.annotatedClass.isAnnotationPresent(Synchronize.class)) {
            final JdbcEnvironment jdbcEnvironment = this.context.getMetadataCollector().getDatabase().getJdbcEnvironment();
            final Synchronize synchronize = this.annotatedClass.getAnnotation(Synchronize.class);
            for (final String table : synchronize.value()) {
                final String physicalName = synchronize.logical() ? this.toPhysicalName(jdbcEnvironment, table) : table;
                this.persistentClass.addSynchronizedTable(physicalName);
            }
        }
    }
    
    private String toPhysicalName(final JdbcEnvironment jdbcEnvironment, final String logicalName) {
        final Identifier identifier = jdbcEnvironment.getIdentifierHelper().toIdentifier(logicalName);
        return this.context.getBuildingOptions().getPhysicalNamingStrategy().toPhysicalTableName(identifier, jdbcEnvironment).render(jdbcEnvironment.getDialect());
    }
    
    private void bindCustomPersister() {
        final Persister persisterAnn = this.annotatedClass.getAnnotation(Persister.class);
        if (persisterAnn != null) {
            final Class clazz = persisterAnn.impl();
            if (!EntityPersister.class.isAssignableFrom(clazz)) {
                throw new AnnotationException("Persister class '" + clazz.getName() + "' does not implement 'EntityPersister'");
            }
            this.persistentClass.setEntityPersisterClass(clazz);
        }
    }
    
    public PersistentClass getPersistentClass() {
        return this.persistentClass;
    }
    
    private void processNamedEntityGraphs() {
        this.processNamedEntityGraph(this.annotatedClass.getAnnotation(NamedEntityGraph.class));
        final NamedEntityGraphs graphs = this.annotatedClass.getAnnotation(NamedEntityGraphs.class);
        if (graphs != null) {
            for (final NamedEntityGraph graph : graphs.value()) {
                this.processNamedEntityGraph(graph);
            }
        }
    }
    
    private void processNamedEntityGraph(final NamedEntityGraph annotation) {
        if (annotation == null) {
            return;
        }
        this.context.getMetadataCollector().addNamedEntityGraph(new NamedEntityGraphDefinition(annotation, this.name, this.persistentClass.getEntityName()));
    }
    
    public void bindDiscriminatorValue() {
        final String discriminatorValue = this.annotatedClass.isAnnotationPresent(DiscriminatorValue.class) ? this.annotatedClass.getAnnotation(DiscriminatorValue.class).value() : null;
        if (StringHelper.isEmpty(discriminatorValue)) {
            final Value discriminator = this.persistentClass.getDiscriminator();
            if (discriminator == null) {
                this.persistentClass.setDiscriminatorValue(this.name);
            }
            else {
                if ("character".equals(discriminator.getType().getName())) {
                    throw new AnnotationException("Entity '" + this.name + "' has a discriminator of character type and must specify its '@DiscriminatorValue'");
                }
                if ("integer".equals(discriminator.getType().getName())) {
                    this.persistentClass.setDiscriminatorValue(String.valueOf(this.name.hashCode()));
                }
                else {
                    this.persistentClass.setDiscriminatorValue(this.name);
                }
            }
        }
        else {
            this.persistentClass.setDiscriminatorValue(discriminatorValue);
        }
    }
    
    public void bindProxy() {
        final Proxy proxy = this.annotatedClass.getAnnotation(Proxy.class);
        if (proxy != null) {
            this.lazy = proxy.lazy();
            this.proxyClass = (this.lazy ? this.proxyClass(proxy) : null);
        }
        else {
            this.lazy = true;
            this.proxyClass = this.annotatedClass;
        }
    }
    
    private XClass proxyClass(final Proxy proxy) {
        final ReflectionManager reflectionManager = this.context.getBootstrapContext().getReflectionManager();
        final XClass proxyClass = reflectionManager.toXClass(proxy.proxyClass());
        return BinderHelper.isDefault(proxyClass, this.context) ? this.annotatedClass : proxyClass;
    }
    
    public void bindConcreteProxy() {
        final ConcreteProxy concreteProxy = this.annotatedClass.getAnnotation(ConcreteProxy.class);
        if (concreteProxy != null) {
            if (this.persistentClass.getSuperclass() != null) {
                throw new AnnotationException("Entity class '" + this.persistentClass.getClassName() + "' is annotated '@ConcreteProxy' but it is not the root of the entity inheritance hierarchy");
            }
            this.persistentClass.getRootClass().setConcreteProxy(true);
        }
    }
    
    public void bindWhere() {
        final Where where = BinderHelper.getOverridableAnnotation(this.annotatedClass, Where.class, this.context);
        if (where != null) {
            this.where = where.clause();
        }
        final SQLRestriction restriction = BinderHelper.getOverridableAnnotation(this.annotatedClass, SQLRestriction.class, this.context);
        if (restriction != null) {
            this.where = restriction.value();
        }
    }
    
    public void setWrapIdsInEmbeddedComponents(final boolean wrapIdsInEmbeddedComponents) {
        this.wrapIdsInEmbeddedComponents = wrapIdsInEmbeddedComponents;
    }
    
    private void bindNaturalIdCache() {
        this.naturalIdCacheRegion = null;
        final NaturalIdCache naturalIdCacheAnn = this.annotatedClass.getAnnotation(NaturalIdCache.class);
        if (naturalIdCacheAnn != null) {
            if (naturalIdCacheAnn.region().isEmpty()) {
                final Cache explicitCacheAnn = this.annotatedClass.getAnnotation(Cache.class);
                this.naturalIdCacheRegion = ((explicitCacheAnn != null && StringHelper.isNotEmpty(explicitCacheAnn.region())) ? (explicitCacheAnn.region() + "##NaturalId") : (this.annotatedClass.getName() + "##NaturalId"));
            }
            else {
                this.naturalIdCacheRegion = naturalIdCacheAnn.region();
            }
        }
    }
    
    private void bindCache() {
        this.isCached = false;
        this.cacheConcurrentStrategy = null;
        this.cacheRegion = null;
        this.cacheLazyProperty = true;
        this.queryCacheLayout = null;
        final SharedCacheMode sharedCacheMode = this.context.getBuildingOptions().getSharedCacheMode();
        if (this.persistentClass instanceof RootClass) {
            this.bindRootClassCache(sharedCacheMode, this.context);
        }
        else {
            this.bindSubclassCache(sharedCacheMode);
        }
    }
    
    private void bindSubclassCache(final SharedCacheMode sharedCacheMode) {
        if (this.annotatedClass.isAnnotationPresent(Cache.class)) {
            final String className = (this.persistentClass.getClassName() == null) ? this.annotatedClass.getName() : this.persistentClass.getClassName();
            throw new AnnotationException("Entity class '" + className + "' is annotated '@Cache' but it is a subclass in an entity inheritance hierarchy (only root classes may define second-level caching semantics)");
        }
        final Cacheable cacheable = this.annotatedClass.getAnnotation(Cacheable.class);
        this.isCached = ((cacheable == null && this.persistentClass.getSuperclass() != null) ? this.persistentClass.getSuperclass().isCached() : isCacheable(sharedCacheMode, cacheable));
    }
    
    private void bindRootClassCache(final SharedCacheMode sharedCacheMode, final MetadataBuildingContext context) {
        final Cache cache = this.annotatedClass.getAnnotation(Cache.class);
        final Cacheable cacheable = this.annotatedClass.getAnnotation(Cacheable.class);
        Cache effectiveCache;
        if (cache != null) {
            this.isCached = true;
            effectiveCache = cache;
        }
        else {
            effectiveCache = buildCacheMock(this.annotatedClass.getName(), context);
            this.isCached = isCacheable(sharedCacheMode, cacheable);
        }
        this.cacheConcurrentStrategy = resolveCacheConcurrencyStrategy(effectiveCache.usage());
        this.cacheRegion = effectiveCache.region();
        this.cacheLazyProperty = isCacheLazy(effectiveCache, this.annotatedClass);
        final QueryCacheLayout queryCache = this.annotatedClass.getAnnotation(QueryCacheLayout.class);
        this.queryCacheLayout = ((queryCache == null) ? null : queryCache.layout());
    }
    
    private static boolean isCacheLazy(final Cache effectiveCache, final XClass annotatedClass) {
        if (!effectiveCache.includeLazy()) {
            return false;
        }
        final String lowerCase = effectiveCache.include().toLowerCase(Locale.ROOT);
        switch (lowerCase) {
            case "all": {
                return true;
            }
            case "non-lazy": {
                return false;
            }
            default: {
                throw new AnnotationException("Class '" + annotatedClass.getName() + "' has a '@Cache' with undefined option 'include=\"" + effectiveCache.include() + "\"'");
            }
        }
    }
    
    private static boolean isCacheable(final SharedCacheMode sharedCacheMode, final Cacheable explicitCacheableAnn) {
        switch (sharedCacheMode) {
            case ALL: {
                return true;
            }
            case ENABLE_SELECTIVE:
            case UNSPECIFIED: {
                return explicitCacheableAnn != null && explicitCacheableAnn.value();
            }
            case DISABLE_SELECTIVE: {
                return explicitCacheableAnn == null || explicitCacheableAnn.value();
            }
            default: {
                return false;
            }
        }
    }
    
    private static String resolveCacheConcurrencyStrategy(final CacheConcurrencyStrategy strategy) {
        final ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType accessType = strategy.toAccessType();
        return (accessType == null) ? null : accessType.getExternalName();
    }
    
    private static Cache buildCacheMock(final String region, final MetadataBuildingContext context) {
        return new LocalCacheAnnotationStub(region, determineCacheConcurrencyStrategy(context));
    }
    
    private static CacheConcurrencyStrategy determineCacheConcurrencyStrategy(final MetadataBuildingContext context) {
        return CacheConcurrencyStrategy.fromAccessType(context.getBuildingOptions().getImplicitCacheAccessType());
    }
    
    public void bindTableForDiscriminatedSubclass(final String entityName) {
        if (!(this.persistentClass instanceof SingleTableSubclass)) {
            throw new AssertionFailure("Was expecting a discriminated subclass [" + SingleTableSubclass.class.getName() + "] but found [" + this.persistentClass.getClass().getName() + "] for entity [" + this.persistentClass.getEntityName());
        }
        final InFlightMetadataCollector collector = this.context.getMetadataCollector();
        final InFlightMetadataCollector.EntityTableXref superTableXref = collector.getEntityTableXref(entityName);
        final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table primaryTable = superTableXref.getPrimaryTable();
        collector.addEntityTableXref(this.persistentClass.getEntityName(), collector.getDatabase().toIdentifier(collector.getLogicalTableName(primaryTable)), primaryTable, superTableXref);
    }
    
    public void bindTable(final String schema, final String catalog, final String tableName, final UniqueConstraint[] uniqueConstraints, final String rowId, final String viewQuery, final InFlightMetadataCollector.EntityTableXref denormalizedSuperTableXref) {
        final String entityName = this.persistentClass.getEntityName();
        final EntityTableNamingStrategyHelper namingStrategyHelper = new EntityTableNamingStrategyHelper(this.persistentClass.getClassName(), entityName, this.name);
        final Identifier logicalName = StringHelper.isNotEmpty(tableName) ? namingStrategyHelper.handleExplicitName(tableName, this.context) : namingStrategyHelper.determineImplicitName(this.context);
        final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table table = TableBinder.buildAndFillTable(schema, catalog, logicalName, this.persistentClass.isAbstract(), uniqueConstraints, this.context, this.subselect, denormalizedSuperTableXref);
        table.setRowId(rowId);
        table.setViewQuery(viewQuery);
        this.context.getMetadataCollector().addEntityTableXref(entityName, logicalName, table, denormalizedSuperTableXref);
        if (this.persistentClass instanceof TableOwner) {
            EntityBinder.LOG.debugf("Bind entity %s on table %s", entityName, table.getName());
            ((TableOwner)this.persistentClass).setTable(table);
            return;
        }
        throw new AssertionFailure("binding a table for a subclass");
    }
    
    public void finalSecondaryTableBinding(final PropertyHolder propertyHolder) {
        final Iterator<Object> joinColumns = this.secondaryTableJoins.values().iterator();
        for (final Map.Entry<String, Join> entrySet : this.secondaryTables.entrySet()) {
            if (!this.secondaryTablesFromAnnotation.containsKey(entrySet.getKey())) {
                this.createPrimaryColumnsToSecondaryTable(joinColumns.next(), propertyHolder, entrySet.getValue());
            }
        }
    }
    
    public void finalSecondaryTableFromAnnotationBinding(final PropertyHolder propertyHolder) {
        final Iterator<Object> joinColumns = this.secondaryTableFromAnnotationJoins.values().iterator();
        for (final Map.Entry<String, Join> entrySet : this.secondaryTables.entrySet()) {
            if (this.secondaryTablesFromAnnotation.containsKey(entrySet.getKey())) {
                this.createPrimaryColumnsToSecondaryTable(joinColumns.next(), propertyHolder, entrySet.getValue());
            }
        }
    }
    
    private void createPrimaryColumnsToSecondaryTable(final Object column, final PropertyHolder propertyHolder, final Join join) {
        final PrimaryKeyJoinColumn[] pkColumnsAnn = (column instanceof PrimaryKeyJoinColumn[]) ? ((PrimaryKeyJoinColumn[])column) : null;
        final JoinColumn[] joinColumnsAnn = (column instanceof JoinColumn[]) ? ((JoinColumn[])column) : null;
        final AnnotatedJoinColumns annotatedJoinColumns = (pkColumnsAnn == null && joinColumnsAnn == null) ? this.createDefaultJoinColumn(propertyHolder) : this.createJoinColumns(propertyHolder, pkColumnsAnn, joinColumnsAnn);
        for (final AnnotatedJoinColumn joinColumn : annotatedJoinColumns.getJoinColumns()) {
            joinColumn.forceNotNull();
        }
        this.bindJoinToPersistentClass(join, annotatedJoinColumns, this.context);
    }
    
    private AnnotatedJoinColumns createDefaultJoinColumn(final PropertyHolder propertyHolder) {
        final AnnotatedJoinColumns joinColumns = new AnnotatedJoinColumns();
        joinColumns.setBuildingContext(this.context);
        joinColumns.setJoins(this.secondaryTables);
        joinColumns.setPropertyHolder(propertyHolder);
        AnnotatedJoinColumn.buildInheritanceJoinColumn(null, null, this.persistentClass.getIdentifier(), joinColumns, this.context);
        return joinColumns;
    }
    
    private AnnotatedJoinColumns createJoinColumns(final PropertyHolder propertyHolder, final PrimaryKeyJoinColumn[] primaryKeyJoinColumns, final JoinColumn[] joinColumns) {
        final int joinColumnCount = (primaryKeyJoinColumns != null) ? primaryKeyJoinColumns.length : joinColumns.length;
        if (joinColumnCount == 0) {
            return this.createDefaultJoinColumn(propertyHolder);
        }
        final AnnotatedJoinColumns columns = new AnnotatedJoinColumns();
        columns.setBuildingContext(this.context);
        columns.setJoins(this.secondaryTables);
        columns.setPropertyHolder(propertyHolder);
        for (int colIndex = 0; colIndex < joinColumnCount; ++colIndex) {
            final PrimaryKeyJoinColumn primaryKeyJoinColumn = (primaryKeyJoinColumns != null) ? primaryKeyJoinColumns[colIndex] : null;
            final JoinColumn joinColumn = (joinColumns != null) ? joinColumns[colIndex] : null;
            AnnotatedJoinColumn.buildInheritanceJoinColumn(primaryKeyJoinColumn, joinColumn, this.persistentClass.getIdentifier(), columns, this.context);
        }
        return columns;
    }
    
    private void bindJoinToPersistentClass(final Join join, final AnnotatedJoinColumns joinColumns, final MetadataBuildingContext context) {
        final DependantValue key = new DependantValue(context, join.getTable(), this.persistentClass.getIdentifier());
        join.setKey(key);
        this.setForeignKeyNameIfDefined(join);
        key.setOnDeleteAction(null);
        TableBinder.bindForeignKey(this.persistentClass, null, joinColumns, key, false, context);
        key.sortProperties();
        join.createPrimaryKey();
        join.createForeignKey();
        this.persistentClass.addJoin(join);
    }
    
    private void setForeignKeyNameIfDefined(final Join join) {
        final String tableName = join.getTable().getQuotedName();
        final Table matchingTable = this.findMatchingComplementaryTableAnnotation(tableName);
        final SimpleValue key = (SimpleValue)join.getKey();
        if (matchingTable != null && !matchingTable.foreignKey().name().isEmpty()) {
            key.setForeignKeyName(matchingTable.foreignKey().name());
        }
        else {
            final SecondaryTable jpaSecondaryTable = this.findMatchingSecondaryTable(join);
            if (jpaSecondaryTable != null) {
                final boolean noConstraintByDefault = this.context.getBuildingOptions().isNoConstraintByDefault();
                if (jpaSecondaryTable.foreignKey().value() == ConstraintMode.NO_CONSTRAINT || (jpaSecondaryTable.foreignKey().value() == ConstraintMode.PROVIDER_DEFAULT && noConstraintByDefault)) {
                    key.disableForeignKey();
                }
                else {
                    key.setForeignKeyName(StringHelper.nullIfEmpty(jpaSecondaryTable.foreignKey().name()));
                    key.setForeignKeyDefinition(StringHelper.nullIfEmpty(jpaSecondaryTable.foreignKey().foreignKeyDefinition()));
                }
            }
        }
    }
    
    private SecondaryTable findMatchingSecondaryTable(final Join join) {
        final String nameToMatch = join.getTable().getQuotedName();
        final SecondaryTable secondaryTable = this.annotatedClass.getAnnotation(SecondaryTable.class);
        if (secondaryTable != null && nameToMatch.equals(secondaryTable.name())) {
            return secondaryTable;
        }
        final SecondaryTables secondaryTables = this.annotatedClass.getAnnotation(SecondaryTables.class);
        if (secondaryTables != null) {
            for (final SecondaryTable secondaryTablesEntry : secondaryTables.value()) {
                if (secondaryTablesEntry != null && nameToMatch.equals(secondaryTablesEntry.name())) {
                    return secondaryTablesEntry;
                }
            }
        }
        return null;
    }
    
    private Table findMatchingComplementaryTableAnnotation(final String tableName) {
        final Table table = this.annotatedClass.getAnnotation(Table.class);
        if (table != null && tableName.equals(table.appliesTo())) {
            return table;
        }
        final Tables tables = this.annotatedClass.getAnnotation(Tables.class);
        if (tables != null) {
            for (final Table current : tables.value()) {
                if (tableName.equals(current.appliesTo())) {
                    return current;
                }
            }
        }
        return null;
    }
    
    private SecondaryRow findMatchingSecondaryRowAnnotation(final String tableName) {
        final SecondaryRow row = this.annotatedClass.getAnnotation(SecondaryRow.class);
        if (row != null && (row.table().isEmpty() || tableName.equals(row.table()))) {
            return row;
        }
        final SecondaryRows tables = this.annotatedClass.getAnnotation(SecondaryRows.class);
        if (tables != null) {
            for (final SecondaryRow current : tables.value()) {
                if (tableName.equals(current.table())) {
                    return current;
                }
            }
        }
        return null;
    }
    
    private <T extends Annotation, R extends Annotation> T findMatchingSqlAnnotation(final String tableName, final Class<T> annotationType, final Class<R> repeatableType) {
        final T sqlAnnotation = BinderHelper.getOverridableAnnotation(this.annotatedClass, annotationType, this.context);
        if (sqlAnnotation != null && tableName.equals(tableMember(annotationType, sqlAnnotation))) {
            return sqlAnnotation;
        }
        final R repeatable = this.annotatedClass.getAnnotation(repeatableType);
        if (repeatable != null) {
            for (final T sqlAnn : valueMember(repeatableType, repeatable)) {
                final Annotation current = sqlAnn;
                if (tableName.equals(tableMember(annotationType, sqlAnn))) {
                    return sqlAnn;
                }
            }
        }
        return null;
    }
    
    private static <T extends Annotation> String tableMember(final Class<T> annotationType, final T sqlAnnotation) {
        if (SQLInsert.class == annotationType) {
            return ((SQLInsert)sqlAnnotation).table();
        }
        if (SQLUpdate.class == annotationType) {
            return ((SQLUpdate)sqlAnnotation).table();
        }
        if (SQLDelete.class == annotationType) {
            return ((SQLDelete)sqlAnnotation).table();
        }
        if (SQLDeleteAll.class == annotationType) {
            return ((SQLDeleteAll)sqlAnnotation).table();
        }
        throw new AssertionFailure("Unknown annotation type");
    }
    
    private static <T extends Annotation> Annotation[] valueMember(final Class<T> repeatableType, final T sqlAnnotation) {
        if (SQLInserts.class == repeatableType) {
            return ((SQLInserts)sqlAnnotation).value();
        }
        if (SQLUpdates.class == repeatableType) {
            return ((SQLUpdates)sqlAnnotation).value();
        }
        if (SQLDeletes.class == repeatableType) {
            return ((SQLDeletes)sqlAnnotation).value();
        }
        throw new AssertionFailure("Unknown annotation type");
    }
    
    public Join addJoin(final JoinTable joinTable, final PropertyHolder holder, final boolean noDelayInPkColumnCreation) {
        return this.addJoin(holder, noDelayInPkColumnCreation, false, joinTable.name(), joinTable.schema(), joinTable.catalog(), joinTable.joinColumns(), joinTable.uniqueConstraints());
    }
    
    public Join addJoin(final SecondaryTable secondaryTable, final PropertyHolder holder, final boolean noDelayInPkColumnCreation) {
        final Join join = this.addJoin(holder, noDelayInPkColumnCreation, true, secondaryTable.name(), secondaryTable.schema(), secondaryTable.catalog(), secondaryTable.pkJoinColumns(), secondaryTable.uniqueConstraints());
        final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table table = join.getTable();
        new IndexBinder(this.context).bindIndexes(table, secondaryTable.indexes());
        return join;
    }
    
    private Join addJoin(final PropertyHolder propertyHolder, final boolean noDelayInPkColumnCreation, final boolean secondaryTable, final String name, final String schema, final String catalog, final Object joinColumns, final UniqueConstraint[] uniqueConstraints) {
        final QualifiedTableName logicalName = this.logicalTableName(name, schema, catalog);
        return this.createJoin(propertyHolder, noDelayInPkColumnCreation, secondaryTable, joinColumns, logicalName, TableBinder.buildAndFillTable(schema, catalog, logicalName.getTableName(), false, uniqueConstraints, this.context));
    }
    
    private QualifiedTableName logicalTableName(final String name, final String schema, final String catalog) {
        return new QualifiedTableName(Identifier.toIdentifier(catalog), Identifier.toIdentifier(schema), this.context.getMetadataCollector().getDatabase().getJdbcEnvironment().getIdentifierHelper().toIdentifier(name));
    }
    
    Join createJoin(final PropertyHolder propertyHolder, final boolean noDelayInPkColumnCreation, final boolean secondaryTable, final Object joinColumns, final QualifiedTableName logicalName, final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table table) {
        final Join join = new Join();
        this.persistentClass.addJoin(join);
        final String entityName = this.persistentClass.getEntityName();
        final InFlightMetadataCollector.EntityTableXref tableXref = this.context.getMetadataCollector().getEntityTableXref(entityName);
        assert tableXref != null : "Could not locate EntityTableXref for entity [" + entityName;
        tableXref.addSecondaryTable(logicalName, join);
        join.setTable(table);
        EntityBinder.LOG.debugf("Adding secondary table to entity %s -> %s", entityName, join.getTable().getName());
        this.handleSecondaryRowManagement(join);
        this.processSecondaryTableCustomSql(join);
        if (noDelayInPkColumnCreation) {
            this.createPrimaryColumnsToSecondaryTable(joinColumns, propertyHolder, join);
        }
        else {
            final String quotedName = table.getQuotedName();
            if (secondaryTable) {
                this.secondaryTablesFromAnnotation.put(quotedName, join);
                this.secondaryTableFromAnnotationJoins.put(quotedName, joinColumns);
            }
            else {
                this.secondaryTableJoins.put(quotedName, joinColumns);
            }
            this.secondaryTables.put(quotedName, join);
        }
        return join;
    }
    
    private void handleSecondaryRowManagement(final Join join) {
        final String tableName = join.getTable().getQuotedName();
        final Table matchingTable = this.findMatchingComplementaryTableAnnotation(tableName);
        final SecondaryRow matchingRow = this.findMatchingSecondaryRowAnnotation(tableName);
        if (matchingRow != null) {
            join.setInverse(!matchingRow.owned());
            join.setOptional(matchingRow.optional());
        }
        else if (matchingTable != null) {
            join.setInverse(matchingTable.inverse());
            join.setOptional(matchingTable.optional());
        }
        else {
            join.setInverse(false);
            join.setOptional(true);
        }
    }
    
    private void processSecondaryTableCustomSql(final Join join) {
        final String tableName = join.getTable().getQuotedName();
        final Table matchingTable = this.findMatchingComplementaryTableAnnotation(tableName);
        final SQLInsert sqlInsert = this.findMatchingSqlAnnotation(tableName, SQLInsert.class, SQLInserts.class);
        if (sqlInsert != null) {
            join.setCustomSQLInsert(sqlInsert.sql().trim(), sqlInsert.callable(), ExecuteUpdateResultCheckStyle.fromResultCheckStyle(sqlInsert.check()));
            if (sqlInsert.verify() != Expectation.class) {
                join.setInsertExpectation(ReflectHelper.getDefaultSupplier(sqlInsert.verify()));
            }
        }
        else if (matchingTable != null) {
            final String insertSql = matchingTable.sqlInsert().sql();
            if (!insertSql.isEmpty()) {
                join.setCustomSQLInsert(insertSql.trim(), matchingTable.sqlInsert().callable(), ExecuteUpdateResultCheckStyle.fromResultCheckStyle(matchingTable.sqlInsert().check()));
            }
        }
        final SQLUpdate sqlUpdate = this.findMatchingSqlAnnotation(tableName, SQLUpdate.class, SQLUpdates.class);
        if (sqlUpdate != null) {
            join.setCustomSQLUpdate(sqlUpdate.sql().trim(), sqlUpdate.callable(), ExecuteUpdateResultCheckStyle.fromResultCheckStyle(sqlUpdate.check()));
            if (sqlUpdate.verify() != Expectation.class) {
                join.setUpdateExpectation(ReflectHelper.getDefaultSupplier(sqlUpdate.verify()));
            }
        }
        else if (matchingTable != null) {
            final String updateSql = matchingTable.sqlUpdate().sql();
            if (!updateSql.isEmpty()) {
                join.setCustomSQLUpdate(updateSql.trim(), matchingTable.sqlUpdate().callable(), ExecuteUpdateResultCheckStyle.fromResultCheckStyle(matchingTable.sqlUpdate().check()));
            }
        }
        final SQLDelete sqlDelete = this.findMatchingSqlAnnotation(tableName, SQLDelete.class, SQLDeletes.class);
        if (sqlDelete != null) {
            join.setCustomSQLDelete(sqlDelete.sql().trim(), sqlDelete.callable(), ExecuteUpdateResultCheckStyle.fromResultCheckStyle(sqlDelete.check()));
            if (sqlDelete.verify() != Expectation.class) {
                join.setDeleteExpectation(ReflectHelper.getDefaultSupplier(sqlDelete.verify()));
            }
        }
        else if (matchingTable != null) {
            final String deleteSql = matchingTable.sqlDelete().sql();
            if (!deleteSql.isEmpty()) {
                join.setCustomSQLDelete(deleteSql.trim(), matchingTable.sqlDelete().callable(), ExecuteUpdateResultCheckStyle.fromResultCheckStyle(matchingTable.sqlDelete().check()));
            }
        }
    }
    
    public Map<String, Join> getSecondaryTables() {
        return this.secondaryTables;
    }
    
    public static String getCacheConcurrencyStrategy(final CacheConcurrencyStrategy strategy) {
        final ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType accessType = strategy.toAccessType();
        return (accessType == null) ? null : accessType.getExternalName();
    }
    
    public void addFilter(final Filter filter) {
        this.filters.add(filter);
    }
    
    public boolean isIgnoreIdAnnotations() {
        return this.ignoreIdAnnotations;
    }
    
    public void setIgnoreIdAnnotations(final boolean ignoreIdAnnotations) {
        this.ignoreIdAnnotations = ignoreIdAnnotations;
    }
    
    public void processComplementaryTableDefinitions(final ru.elementcraft.commons.__libraries__.jakarta.persistence.Table table) {
        if (table != null) {
            new IndexBinder(this.context).bindIndexes(this.persistentClass.getTable(), table.indexes());
        }
    }
    
    public void processComplementaryTableDefinitions(final Table table) {
        if (table != null) {
            final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table appliedTable = this.findTable(table.appliesTo());
            if (!table.comment().isEmpty()) {
                appliedTable.setComment(table.comment());
            }
            if (!table.checkConstraint().isEmpty()) {
                appliedTable.addCheckConstraint(table.checkConstraint());
            }
            TableBinder.addIndexes(appliedTable, table.indexes(), this.context);
        }
    }
    
    private ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table findTable(final String tableName) {
        for (final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table table : this.persistentClass.getTableClosure()) {
            if (table.getQuotedName().equals(tableName)) {
                return table;
            }
        }
        for (final Join join : this.secondaryTables.values()) {
            if (join.getTable().getQuotedName().equals(tableName)) {
                return join.getTable();
            }
        }
        throw new AnnotationException("Entity '" + this.name + "' has a '@org.hibernate.annotations.Table' annotation which 'appliesTo' an unknown table named '" + tableName);
    }
    
    public void processComplementaryTableDefinitions(final Tables tables) {
        if (tables != null) {
            for (final Table table : tables.value()) {
                this.processComplementaryTableDefinitions(table);
            }
        }
    }
    
    public AccessType getPropertyAccessType() {
        return this.propertyAccessType;
    }
    
    public void setPropertyAccessType(final AccessType propertyAccessType) {
        this.propertyAccessType = this.getExplicitAccessType(this.annotatedClass);
        if (this.propertyAccessType == null) {
            this.propertyAccessType = propertyAccessType;
        }
    }
    
    public AccessType getPropertyAccessor(final XAnnotatedElement element) {
        final AccessType accessType = this.getExplicitAccessType(element);
        return (accessType == null) ? this.propertyAccessType : accessType;
    }
    
    public AccessType getExplicitAccessType(final XAnnotatedElement element) {
        AccessType accessType = null;
        if (element != null) {
            final Access access = element.getAnnotation(Access.class);
            if (access != null) {
                accessType = AccessType.getAccessStrategy(access.value());
            }
        }
        return accessType;
    }
    
    public void bindFiltersInHierarchy() {
        this.bindFilters(this.annotatedClass);
        for (XClass classToProcess = this.annotatedClass.getSuperclass(); classToProcess != null; classToProcess = classToProcess.getSuperclass()) {
            final AnnotatedClassType classType = this.context.getMetadataCollector().getClassType(classToProcess);
            if (classType != AnnotatedClassType.MAPPED_SUPERCLASS) {
                break;
            }
            this.bindFilters(classToProcess);
        }
    }
    
    private void bindFilters(final XAnnotatedElement element) {
        final Filters filters = BinderHelper.getOverridableAnnotation(element, Filters.class, this.context);
        if (filters != null) {
            for (final Filter filter : filters.value()) {
                this.addFilter(filter);
            }
        }
        final Filter filter2 = element.getAnnotation(Filter.class);
        if (filter2 != null) {
            this.addFilter(filter2);
        }
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, EntityBinder.class.getName());
    }
    
    private static class LocalCacheAnnotationStub implements Cache
    {
        private final String region;
        private final CacheConcurrencyStrategy usage;
        
        private LocalCacheAnnotationStub(final String region, final CacheConcurrencyStrategy usage) {
            this.region = region;
            this.usage = usage;
        }
        
        @Override
        public CacheConcurrencyStrategy usage() {
            return this.usage;
        }
        
        @Override
        public String region() {
            return this.region;
        }
        
        @Override
        public boolean includeLazy() {
            return true;
        }
        
        @Override
        public String include() {
            return "all";
        }
        
        @Override
        public Class<? extends Annotation> annotationType() {
            return Cache.class;
        }
    }
    
    private static class EntityTableNamingStrategyHelper implements NamingStrategyHelper
    {
        private final String className;
        private final String entityName;
        private final String jpaEntityName;
        
        private EntityTableNamingStrategyHelper(final String className, final String entityName, final String jpaEntityName) {
            this.className = className;
            this.entityName = entityName;
            this.jpaEntityName = jpaEntityName;
        }
        
        @Override
        public Identifier determineImplicitName(final MetadataBuildingContext buildingContext) {
            return buildingContext.getBuildingOptions().getImplicitNamingStrategy().determinePrimaryTableName(new ImplicitEntityNameSource() {
                private final EntityNaming entityNaming = new EntityNaming() {
                    @Override
                    public String getClassName() {
                        return EntityTableNamingStrategyHelper.this.className;
                    }
                    
                    @Override
                    public String getEntityName() {
                        return EntityTableNamingStrategyHelper.this.entityName;
                    }
                    
                    @Override
                    public String getJpaEntityName() {
                        return EntityTableNamingStrategyHelper.this.jpaEntityName;
                    }
                };
                
                @Override
                public EntityNaming getEntityNaming() {
                    return this.entityNaming;
                }
                
                @Override
                public MetadataBuildingContext getBuildingContext() {
                    return buildingContext;
                }
            });
        }
        
        @Override
        public Identifier handleExplicitName(final String explicitName, final MetadataBuildingContext buildingContext) {
            return jdbcEnvironment(buildingContext).getIdentifierHelper().toIdentifier(explicitName);
        }
        
        @Override
        public Identifier toPhysicalName(final Identifier logicalName, final MetadataBuildingContext buildingContext) {
            return buildingContext.getBuildingOptions().getPhysicalNamingStrategy().toPhysicalTableName(logicalName, jdbcEnvironment(buildingContext));
        }
        
        private static JdbcEnvironment jdbcEnvironment(final MetadataBuildingContext buildingContext) {
            return buildingContext.getMetadataCollector().getDatabase().getJdbcEnvironment();
        }
    }
}
