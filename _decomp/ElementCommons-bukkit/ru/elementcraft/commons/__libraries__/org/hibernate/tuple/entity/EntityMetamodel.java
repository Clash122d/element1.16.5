// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ManyToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.GeneratorCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.OnExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Subclass;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyles;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AssociationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.OneToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementHelper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.BytecodeEnhancementMetadataNonPojoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.BytecodeEnhancementMetadataPojoImpl;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.PropertyFactory;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeEnhancementMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import java.util.BitSet;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.NonIdentifierAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.IdentifierProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import java.io.Serializable;

@Deprecated(since = "6", forRemoval = true)
public class EntityMetamodel implements Serializable
{
    private static final CoreMessageLogger LOG;
    public static final int NO_VERSION_INDX = -66;
    private final SessionFactoryImplementor sessionFactory;
    private final String name;
    private final String rootName;
    private EntityType entityType;
    private final int subclassId;
    private final IdentifierProperty identifierAttribute;
    private final boolean versioned;
    private final int propertySpan;
    private final int versionPropertyIndex;
    private final NonIdentifierAttribute[] properties;
    private final String[] propertyNames;
    private final Type[] propertyTypes;
    private final Type[] dirtyCheckablePropertyTypes;
    private final boolean[] propertyLaziness;
    private final boolean[] propertyUpdateability;
    private final boolean[] nonlazyPropertyUpdateability;
    private final boolean[] propertyCheckability;
    private final boolean[] propertyInsertability;
    private final boolean[] propertyNullability;
    private final boolean[] propertyVersionability;
    private final CascadeStyle[] cascadeStyles;
    private final boolean hasPreInsertGeneratedValues;
    private final boolean hasPreUpdateGeneratedValues;
    private final boolean hasInsertGeneratedValues;
    private final boolean hasUpdateGeneratedValues;
    private final Generator[] generators;
    private final Map<String, Integer> propertyIndexes;
    private final boolean hasCollections;
    private final boolean hasOwnedCollections;
    private final BitSet mutablePropertiesIndexes;
    private final boolean hasLazyProperties;
    private final boolean hasNonIdentifierPropertyNamedId;
    private final int[] naturalIdPropertyNumbers;
    private final boolean hasImmutableNaturalId;
    private final boolean hasCacheableNaturalId;
    private boolean lazy;
    private final boolean hasCascades;
    private final boolean hasCascadeDelete;
    private final boolean mutable;
    private final boolean isAbstract;
    private final boolean selectBeforeUpdate;
    private final boolean dynamicUpdate;
    private final boolean dynamicInsert;
    private final OptimisticLockStyle optimisticLockStyle;
    private final boolean polymorphic;
    private final String superclass;
    private final boolean explicitPolymorphism;
    private final boolean inherited;
    private final boolean hasSubclasses;
    private final Set<String> subclassEntityNames;
    private final Map<Class<?>, String> entityNameByInheritanceClassMap;
    private final BeforeExecutionGenerator versionGenerator;
    private final BytecodeEnhancementMetadata bytecodeEnhancementMetadata;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    @Deprecated(since = "6.0")
    public EntityMetamodel(final PersistentClass persistentClass, final EntityPersister persister, final PersisterCreationContext creationContext) {
        this(persistentClass, persister, (RuntimeModelCreationContext)creationContext);
    }
    
    public EntityMetamodel(final PersistentClass persistentClass, final EntityPersister persister, final RuntimeModelCreationContext creationContext) {
        this.propertyIndexes = new HashMap<String, Integer>();
        this.sessionFactory = creationContext.getSessionFactory();
        this.name = persistentClass.getEntityName().intern();
        this.rootName = persistentClass.getRootClass().getEntityName().intern();
        this.name.hashCode();
        this.rootName.hashCode();
        this.subclassId = persistentClass.getSubclassId();
        this.identifierAttribute = PropertyFactory.buildIdentifierAttribute(persistentClass, this.sessionFactory.getGenerator(this.rootName));
        this.versioned = persistentClass.isVersioned();
        final boolean collectionsInDefaultFetchGroupEnabled = creationContext.getSessionFactoryOptions().isCollectionsInDefaultFetchGroupEnabled();
        if (persistentClass.hasPojoRepresentation()) {
            final Component identifierMapperComponent = persistentClass.getIdentifierMapper();
            CompositeType nonAggregatedCidMapper;
            Set<String> idAttributeNames;
            if (identifierMapperComponent != null) {
                nonAggregatedCidMapper = identifierMapperComponent.getType();
                idAttributeNames = new HashSet<String>();
                for (final Property property : identifierMapperComponent.getProperties()) {
                    idAttributeNames.add(property.getName());
                }
            }
            else {
                nonAggregatedCidMapper = null;
                idAttributeNames = Collections.singleton(this.identifierAttribute.getName());
            }
            this.bytecodeEnhancementMetadata = BytecodeEnhancementMetadataPojoImpl.from(persistentClass, idAttributeNames, nonAggregatedCidMapper, collectionsInDefaultFetchGroupEnabled, creationContext.getMetadata());
        }
        else {
            this.bytecodeEnhancementMetadata = new BytecodeEnhancementMetadataNonPojoImpl(persistentClass.getEntityName());
        }
        boolean hasLazy = false;
        this.propertySpan = persistentClass.getPropertyClosureSpan();
        this.properties = new NonIdentifierAttribute[this.propertySpan];
        final List<Integer> naturalIdNumbers = new ArrayList<Integer>();
        this.propertyNames = new String[this.propertySpan];
        this.propertyTypes = new Type[this.propertySpan];
        this.dirtyCheckablePropertyTypes = new Type[this.propertySpan];
        this.propertyUpdateability = new boolean[this.propertySpan];
        this.propertyInsertability = new boolean[this.propertySpan];
        this.nonlazyPropertyUpdateability = new boolean[this.propertySpan];
        this.propertyCheckability = new boolean[this.propertySpan];
        this.propertyNullability = new boolean[this.propertySpan];
        this.propertyVersionability = new boolean[this.propertySpan];
        this.propertyLaziness = new boolean[this.propertySpan];
        this.cascadeStyles = new CascadeStyle[this.propertySpan];
        this.generators = new Generator[this.propertySpan];
        boolean foundPreInsertGeneratedValues = false;
        boolean foundPreUpdateGeneratedValues = false;
        boolean foundPostInsertGeneratedValues = false;
        boolean foundPostUpdateGeneratedValues = false;
        int tempVersionProperty = -66;
        boolean foundCascade = false;
        boolean foundCascadeDelete = false;
        boolean foundCollection = false;
        boolean foundOwnedCollection = false;
        final BitSet mutableIndexes = new BitSet();
        boolean foundNonIdentifierPropertyNamedId = false;
        boolean foundUpdateableNaturalIdProperty = false;
        BeforeExecutionGenerator tempVersionGenerator = null;
        final List<Property> props = persistentClass.getPropertyClosure();
        for (int i = 0; i < props.size(); ++i) {
            final Property property2 = props.get(i);
            NonIdentifierAttribute attribute;
            if (property2 == persistentClass.getVersion()) {
                tempVersionProperty = i;
                attribute = PropertyFactory.buildVersionProperty(persister, this.sessionFactory, i, property2, this.bytecodeEnhancementMetadata.isEnhancedForLazyLoading());
            }
            else {
                attribute = PropertyFactory.buildEntityBasedAttribute(persister, this.sessionFactory, i, property2, this.bytecodeEnhancementMetadata.isEnhancedForLazyLoading(), creationContext);
            }
            this.properties[i] = attribute;
            if (property2.isNaturalIdentifier()) {
                this.verifyNaturalIdProperty(property2);
                naturalIdNumbers.add(i);
                if (property2.isUpdateable()) {
                    foundUpdateableNaturalIdProperty = true;
                }
            }
            if ("id".equals(property2.getName())) {
                foundNonIdentifierPropertyNamedId = true;
            }
            final boolean lazy = !EnhancementHelper.includeInBaseFetchGroup(property2, this.bytecodeEnhancementMetadata.isEnhancedForLazyLoading(), entityName -> {
                final MetadataImplementor metadata = creationContext.getMetadata();
                final PersistentClass entityBinding = metadata.getEntityBinding(entityName);
                if (!EntityMetamodel.$assertionsDisabled && entityBinding == null) {
                    throw new AssertionError();
                }
                else {
                    return entityBinding.hasSubclasses();
                }
            }, collectionsInDefaultFetchGroupEnabled);
            if (lazy) {
                hasLazy = true;
            }
            this.propertyLaziness[i] = lazy;
            this.propertyNames[i] = attribute.getName();
            final Type propertyType = attribute.getType();
            this.propertyTypes[i] = propertyType;
            if (attribute.isDirtyCheckable() && !(propertyType instanceof OneToOneType)) {
                this.dirtyCheckablePropertyTypes[i] = propertyType;
            }
            this.propertyNullability[i] = attribute.isNullable();
            this.propertyUpdateability[i] = attribute.isUpdateable();
            this.propertyInsertability[i] = attribute.isInsertable();
            this.propertyVersionability[i] = attribute.isVersionable();
            this.nonlazyPropertyUpdateability[i] = (attribute.isUpdateable() && !lazy);
            this.propertyCheckability[i] = (this.propertyUpdateability[i] || (propertyType.isAssociationType() && ((AssociationType)propertyType).isAlwaysDirtyChecked()));
            this.cascadeStyles[i] = attribute.getCascadeStyle();
            final Generator generator = buildGenerator(this.name, property2, creationContext);
            if (generator != null) {
                if (i == tempVersionProperty && !generator.generatedOnExecution()) {
                    tempVersionGenerator = (BeforeExecutionGenerator)generator;
                }
                else {
                    this.generators[i] = generator;
                    if (generatedWithNoParameter(generator)) {
                        this.propertyInsertability[i] = false;
                        this.propertyUpdateability[i] = false;
                    }
                    if (generator.generatesOnInsert()) {
                        if (generator.generatedOnExecution()) {
                            foundPostInsertGeneratedValues = true;
                            if (generator instanceof BeforeExecutionGenerator) {
                                foundPreInsertGeneratedValues = true;
                            }
                        }
                        else {
                            foundPreInsertGeneratedValues = true;
                        }
                    }
                    if (generator.generatesOnUpdate()) {
                        if (generator.generatedOnExecution()) {
                            foundPostUpdateGeneratedValues = true;
                            if (generator instanceof BeforeExecutionGenerator) {
                                foundPreUpdateGeneratedValues = true;
                            }
                        }
                        else {
                            foundPreUpdateGeneratedValues = true;
                        }
                    }
                }
            }
            if (attribute.isLazy()) {
                hasLazy = true;
            }
            if (this.cascadeStyles[i] != CascadeStyles.NONE) {
                foundCascade = true;
            }
            if (this.cascadeStyles[i].doCascade(CascadingActions.REMOVE)) {
                foundCascadeDelete = true;
            }
            if (indicatesCollection(attribute.getType())) {
                foundCollection = true;
            }
            if (indicatesOwnedCollection(attribute.getType(), creationContext.getMetadata())) {
                foundOwnedCollection = true;
            }
            if (propertyType.isMutable() && this.propertyCheckability[i] && !(propertyType instanceof ComponentType)) {
                mutableIndexes.set(i);
            }
            this.mapPropertyToIndex(property2, i);
        }
        if (naturalIdNumbers.isEmpty()) {
            this.naturalIdPropertyNumbers = null;
            this.hasImmutableNaturalId = false;
            this.hasCacheableNaturalId = false;
        }
        else {
            this.naturalIdPropertyNumbers = ArrayHelper.toIntArray(naturalIdNumbers);
            this.hasImmutableNaturalId = !foundUpdateableNaturalIdProperty;
            this.hasCacheableNaturalId = (persistentClass.getNaturalIdCacheRegionName() != null);
        }
        this.hasPreInsertGeneratedValues = foundPreInsertGeneratedValues;
        this.hasPreUpdateGeneratedValues = foundPreUpdateGeneratedValues;
        this.hasInsertGeneratedValues = foundPostInsertGeneratedValues;
        this.hasUpdateGeneratedValues = foundPostUpdateGeneratedValues;
        this.versionGenerator = tempVersionGenerator;
        this.hasCascades = foundCascade;
        this.hasCascadeDelete = foundCascadeDelete;
        this.hasNonIdentifierPropertyNamedId = foundNonIdentifierPropertyNamedId;
        this.versionPropertyIndex = tempVersionProperty;
        this.hasLazyProperties = hasLazy;
        if (this.hasLazyProperties) {
            EntityMetamodel.LOG.lazyPropertyFetchingAvailable(this.name);
        }
        this.lazy = ((persistentClass.isLazy() && (!persistentClass.hasPojoRepresentation() || !ReflectHelper.isFinalClass(persistentClass.getProxyInterface()))) || this.bytecodeEnhancementMetadata.isEnhancedForLazyLoading());
        this.mutable = persistentClass.isMutable();
        if (persistentClass.isAbstract() == null) {
            this.isAbstract = (persistentClass.hasPojoRepresentation() && ReflectHelper.isAbstractClass(persistentClass.getMappedClass()));
        }
        else {
            this.isAbstract = persistentClass.isAbstract();
            if (!this.isAbstract && persistentClass.hasPojoRepresentation() && ReflectHelper.isAbstractClass(persistentClass.getMappedClass())) {
                EntityMetamodel.LOG.entityMappedAsNonAbstract(this.name);
            }
        }
        this.selectBeforeUpdate = persistentClass.hasSelectBeforeUpdate();
        this.dynamicUpdate = (persistentClass.useDynamicUpdate() || (this.getBytecodeEnhancementMetadata().isEnhancedForLazyLoading() && this.getBytecodeEnhancementMetadata().getLazyAttributesMetadata().getFetchGroupNames().size() > 1));
        this.dynamicInsert = persistentClass.useDynamicInsert();
        this.polymorphic = persistentClass.isPolymorphic();
        this.explicitPolymorphism = persistentClass.isExplicitPolymorphism();
        this.inherited = persistentClass.isInherited();
        this.superclass = (this.inherited ? persistentClass.getSuperclass().getEntityName() : null);
        this.hasSubclasses = persistentClass.hasSubclasses();
        this.optimisticLockStyle = persistentClass.getOptimisticLockStyle();
        final boolean isAllOrDirty = this.optimisticLockStyle.isAllOrDirty();
        if (isAllOrDirty && !this.dynamicUpdate) {
            throw new MappingException("optimistic-lock=all|dirty requires dynamic-update=\"true\": " + this.name);
        }
        if (this.versionPropertyIndex != -66 && isAllOrDirty) {
            throw new MappingException("version and optimistic-lock=all|dirty are not a valid combination : " + this.name);
        }
        this.hasCollections = foundCollection;
        this.hasOwnedCollections = foundOwnedCollection;
        this.mutablePropertiesIndexes = mutableIndexes;
        final Set<String> subclassEntityNamesLocal = new LinkedHashSet<String>();
        subclassEntityNamesLocal.add(this.name);
        for (final Subclass subclass : persistentClass.getSubclasses()) {
            subclassEntityNamesLocal.add(subclass.getEntityName());
        }
        this.subclassEntityNames = CollectionHelper.toSmallSet(subclassEntityNamesLocal);
        final HashMap<Class<?>, String> entityNameByInheritanceClassMapLocal = new HashMap<Class<?>, String>();
        if (persistentClass.hasPojoRepresentation()) {
            entityNameByInheritanceClassMapLocal.put(persistentClass.getMappedClass(), persistentClass.getEntityName());
            for (final Subclass subclass2 : persistentClass.getSubclasses()) {
                entityNameByInheritanceClassMapLocal.put(subclass2.getMappedClass(), subclass2.getEntityName());
            }
        }
        this.entityNameByInheritanceClassMap = CollectionHelper.toSmallMap(entityNameByInheritanceClassMapLocal);
    }
    
    private void verifyNaturalIdProperty(final Property property) {
        final Value value = property.getValue();
        if (value instanceof ManyToOne) {
            final ManyToOne toOne = (ManyToOne)value;
            if (toOne.getNotFoundAction() == NotFoundAction.IGNORE) {
                throw new MappingException("Attribute marked as natural-id can not also be a not-found association - " + this.propertyName(property));
            }
        }
        else if (value instanceof Component) {
            final Component component = (Component)value;
            for (final Property componentProperty : component.getProperties()) {
                this.verifyNaturalIdProperty(componentProperty);
            }
        }
    }
    
    private String propertyName(final Property property) {
        return this.getName() + "." + property.getName();
    }
    
    private static boolean generatedWithNoParameter(final Generator generator) {
        return generator.generatedOnExecution() && !((OnExecutionGenerator)generator).writePropertyValue();
    }
    
    private static Generator buildGenerator(final String entityName, final Property mappingProperty, final RuntimeModelCreationContext context) {
        final GeneratorCreator generatorCreator = mappingProperty.getValueGeneratorCreator();
        if (generatorCreator != null) {
            final Generator generator = mappingProperty.createGenerator(context);
            if (generator.generatesSometimes()) {
                return generator;
            }
        }
        if (mappingProperty.getValue() instanceof Component) {
            final Dialect dialect = context.getDialect();
            final CompositeGeneratorBuilder builder = new CompositeGeneratorBuilder(entityName, mappingProperty, dialect);
            final Component component = (Component)mappingProperty.getValue();
            for (final Property property : component.getProperties()) {
                builder.add(property.createGenerator(context));
            }
            return builder.build();
        }
        return null;
    }
    
    public Generator[] getGenerators() {
        return this.generators;
    }
    
    public BeforeExecutionGenerator getVersionGenerator() {
        return this.versionGenerator;
    }
    
    private void mapPropertyToIndex(final Property property, final int i) {
        this.propertyIndexes.put(property.getName(), i);
        if (property.getValue() instanceof Component) {
            final Component composite = (Component)property.getValue();
            for (Property subproperty : composite.getProperties()) {
                this.propertyIndexes.put(property.getName() + "." + subproperty.getName(), Integer.valueOf(i));
            }
        }
    }
    
    public boolean isNaturalIdentifierInsertGenerated() {
        if (this.naturalIdPropertyNumbers.length == 0) {
            throw new IllegalStateException("entity does not have a natural id: " + this.name);
        }
        for (int i = 0; i < this.naturalIdPropertyNumbers.length; ++i) {
            final Generator strategy = this.generators[this.naturalIdPropertyNumbers[i]];
            if (strategy != null && strategy.generatesOnInsert() && strategy.generatedOnExecution()) {
                return true;
            }
        }
        return false;
    }
    
    public int[] getNaturalIdentifierProperties() {
        return this.naturalIdPropertyNumbers;
    }
    
    public boolean hasNaturalIdentifier() {
        return this.naturalIdPropertyNumbers != null;
    }
    
    public boolean isNaturalIdentifierCached() {
        return this.hasNaturalIdentifier() && this.hasCacheableNaturalId;
    }
    
    public boolean hasImmutableNaturalId() {
        return this.hasImmutableNaturalId;
    }
    
    public Set<String> getSubclassEntityNames() {
        return this.subclassEntityNames;
    }
    
    private static boolean indicatesCollection(final Type type) {
        if (type instanceof CollectionType) {
            return true;
        }
        if (type.isComponentType()) {
            final Type[] subtypes2;
            final Type[] subtypes = subtypes2 = ((CompositeType)type).getSubtypes();
            for (final Type subtype : subtypes2) {
                if (indicatesCollection(subtype)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private static boolean indicatesOwnedCollection(final Type type, final MetadataImplementor metadata) {
        if (type instanceof CollectionType) {
            final CollectionType collectionType = (CollectionType)type;
            return !metadata.getCollectionBinding(collectionType.getRole()).isInverse();
        }
        if (type.isComponentType()) {
            final CompositeType compositeType = (CompositeType)type;
            for (final Type subtype : compositeType.getSubtypes()) {
                if (indicatesOwnedCollection(subtype, metadata)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
    
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getRootName() {
        return this.rootName;
    }
    
    public int getSubclassId() {
        return this.subclassId;
    }
    
    public EntityType getEntityType() {
        if (this.entityType == null) {
            this.entityType = new ManyToOneType(this.name, this.getSessionFactory().getTypeConfiguration());
        }
        return this.entityType;
    }
    
    public IdentifierProperty getIdentifierProperty() {
        return this.identifierAttribute;
    }
    
    public int getPropertySpan() {
        return this.propertySpan;
    }
    
    public int getVersionPropertyIndex() {
        return this.versionPropertyIndex;
    }
    
    public VersionProperty getVersionProperty() {
        if (-66 == this.versionPropertyIndex) {
            return null;
        }
        return (VersionProperty)this.properties[this.versionPropertyIndex];
    }
    
    public NonIdentifierAttribute[] getProperties() {
        return this.properties;
    }
    
    public int getPropertyIndex(final String propertyName) {
        final Integer index = this.getPropertyIndexOrNull(propertyName);
        if (index == null) {
            throw new HibernateException("Unable to resolve property: " + propertyName);
        }
        return index;
    }
    
    public Integer getPropertyIndexOrNull(final String propertyName) {
        return this.propertyIndexes.get(propertyName);
    }
    
    public boolean hasCollections() {
        return this.hasCollections;
    }
    
    public boolean hasOwnedCollections() {
        return this.hasOwnedCollections;
    }
    
    public boolean hasMutableProperties() {
        return !this.mutablePropertiesIndexes.isEmpty();
    }
    
    public BitSet getMutablePropertiesIndexes() {
        return this.mutablePropertiesIndexes;
    }
    
    public boolean hasNonIdentifierPropertyNamedId() {
        return this.hasNonIdentifierPropertyNamedId;
    }
    
    public boolean hasLazyProperties() {
        return this.hasLazyProperties;
    }
    
    public boolean hasCascades() {
        return this.hasCascades;
    }
    
    public boolean hasCascadeDelete() {
        return this.hasCascadeDelete;
    }
    
    public boolean isMutable() {
        return this.mutable;
    }
    
    public boolean isSelectBeforeUpdate() {
        return this.selectBeforeUpdate;
    }
    
    public boolean isDynamicUpdate() {
        return this.dynamicUpdate;
    }
    
    public boolean isDynamicInsert() {
        return this.dynamicInsert;
    }
    
    public OptimisticLockStyle getOptimisticLockStyle() {
        return this.optimisticLockStyle;
    }
    
    public boolean isPolymorphic() {
        return this.polymorphic;
    }
    
    public String getSuperclass() {
        return this.superclass;
    }
    
    public boolean isExplicitPolymorphism() {
        return this.explicitPolymorphism;
    }
    
    public boolean isInherited() {
        return this.inherited;
    }
    
    public boolean hasSubclasses() {
        return this.hasSubclasses;
    }
    
    public boolean isLazy() {
        return this.lazy;
    }
    
    public void setLazy(final boolean lazy) {
        this.lazy = lazy;
    }
    
    public boolean isVersioned() {
        return this.versioned;
    }
    
    public boolean isAbstract() {
        return this.isAbstract;
    }
    
    public String findEntityNameByEntityClass(final Class<?> inheritanceClass) {
        return this.entityNameByInheritanceClassMap.get(inheritanceClass);
    }
    
    @Override
    public String toString() {
        return "EntityMetamodel(" + this.name + ":" + ArrayHelper.toString(this.properties);
    }
    
    public String[] getPropertyNames() {
        return this.propertyNames;
    }
    
    public Type[] getPropertyTypes() {
        return this.propertyTypes;
    }
    
    public Type[] getDirtyCheckablePropertyTypes() {
        return this.dirtyCheckablePropertyTypes;
    }
    
    public boolean[] getPropertyLaziness() {
        return this.propertyLaziness;
    }
    
    public boolean[] getPropertyUpdateability() {
        return this.propertyUpdateability;
    }
    
    public boolean[] getPropertyCheckability() {
        return this.propertyCheckability;
    }
    
    public boolean[] getNonlazyPropertyUpdateability() {
        return this.nonlazyPropertyUpdateability;
    }
    
    public boolean[] getPropertyInsertability() {
        return this.propertyInsertability;
    }
    
    public boolean[] getPropertyNullability() {
        return this.propertyNullability;
    }
    
    public boolean[] getPropertyVersionability() {
        return this.propertyVersionability;
    }
    
    public CascadeStyle[] getCascadeStyles() {
        return this.cascadeStyles;
    }
    
    public boolean hasPreInsertGeneratedValues() {
        return this.hasPreInsertGeneratedValues;
    }
    
    public boolean hasPreUpdateGeneratedValues() {
        return this.hasPreUpdateGeneratedValues;
    }
    
    public boolean hasInsertGeneratedValues() {
        return this.hasInsertGeneratedValues;
    }
    
    public boolean hasUpdateGeneratedValues() {
        return this.hasUpdateGeneratedValues;
    }
    
    public boolean isInstrumented() {
        return this.bytecodeEnhancementMetadata.isEnhancedForLazyLoading();
    }
    
    public BytecodeEnhancementMetadata getBytecodeEnhancementMetadata() {
        return this.bytecodeEnhancementMetadata;
    }
    
    static {
        LOG = CoreLogging.messageLogger(EntityMetamodel.class);
    }
}
