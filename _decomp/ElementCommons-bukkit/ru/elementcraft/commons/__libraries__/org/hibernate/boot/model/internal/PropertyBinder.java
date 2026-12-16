// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.lang.invoke.SerializedLambda;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.Helper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ValueGenerationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.IdGeneratorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitUniqueKeyNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Basic;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ManyToAny;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ElementCollection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToMany;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Any;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToOne;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.LazyGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Parent;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumns;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapsId;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EmbeddedId;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Version;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OptimisticLock;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NaturalId;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Immutable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Lob;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.GeneratorCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.AttributeBinder;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.AttributeBinderType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class PropertyBinder
{
    private static final CoreMessageLogger LOG;
    private MetadataBuildingContext buildingContext;
    private String name;
    private String returnedClassName;
    private boolean lazy;
    private String lazyGroup;
    private AccessType accessType;
    private AnnotatedColumns columns;
    private PropertyHolder holder;
    private Value value;
    private Component componentElement;
    private boolean insertable;
    private boolean updatable;
    private String cascade;
    private BasicValueBinder basicValueBinder;
    private XClass declaringClass;
    private boolean declaringClassSet;
    private boolean embedded;
    private EntityBinder entityBinder;
    private boolean toMany;
    private String referencedEntityName;
    private XProperty property;
    private XClass returnedClass;
    private boolean isId;
    private Map<XClass, InheritanceState> inheritanceStatePerClass;
    
    public PropertyBinder() {
        this.insertable = true;
        this.updatable = true;
    }
    
    public void setReferencedEntityName(final String referencedEntityName) {
        this.referencedEntityName = referencedEntityName;
    }
    
    public void setEmbedded(final boolean embedded) {
        this.embedded = embedded;
    }
    
    public void setEntityBinder(final EntityBinder entityBinder) {
        this.entityBinder = entityBinder;
    }
    
    public void setInsertable(final boolean insertable) {
        this.insertable = insertable;
    }
    
    public void setUpdatable(final boolean updatable) {
        this.updatable = updatable;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public void setReturnedClassName(final String returnedClassName) {
        this.returnedClassName = returnedClassName;
    }
    
    public void setLazy(final boolean lazy) {
        this.lazy = lazy;
    }
    
    public void setLazyGroup(final String lazyGroup) {
        this.lazyGroup = lazyGroup;
    }
    
    public void setAccessType(final AccessType accessType) {
        this.accessType = accessType;
    }
    
    public void setColumns(final AnnotatedColumns columns) {
        this.columns = columns;
    }
    
    public void setHolder(final PropertyHolder holder) {
        this.holder = holder;
    }
    
    public void setValue(final Value value) {
        this.value = value;
    }
    
    public void setComponentElement(final Component componentElement) {
        this.componentElement = componentElement;
    }
    
    public void setCascade(final String cascadeStrategy) {
        this.cascade = cascadeStrategy;
    }
    
    public void setBuildingContext(final MetadataBuildingContext buildingContext) {
        this.buildingContext = buildingContext;
    }
    
    public void setDeclaringClass(final XClass declaringClass) {
        this.declaringClass = declaringClass;
        this.declaringClassSet = true;
    }
    
    private boolean isToOneValue(final Value value) {
        return value instanceof ToOne;
    }
    
    public void setProperty(final XProperty property) {
        this.property = property;
    }
    
    public void setReturnedClass(final XClass returnedClass) {
        this.returnedClass = returnedClass;
    }
    
    public BasicValueBinder getBasicValueBinder() {
        return this.basicValueBinder;
    }
    
    public Value getValue() {
        return this.value;
    }
    
    public void setId(final boolean id) {
        this.isId = id;
    }
    
    public boolean isId() {
        return this.isId;
    }
    
    public void setInheritanceStatePerClass(final Map<XClass, InheritanceState> inheritanceStatePerClass) {
        this.inheritanceStatePerClass = inheritanceStatePerClass;
    }
    
    private void validateBind() {
        if (!this.declaringClassSet) {
            throw new AssertionFailure("declaringClass has not been set before a bind");
        }
    }
    
    private void validateMake() {
    }
    
    private Property makePropertyAndValue() {
        this.validateBind();
        PropertyBinder.LOG.debugf("MetadataSourceProcessor property %s with lazy=%s", this.name, this.lazy);
        final String containerClassName = this.holder.getClassName();
        this.holder.startingProperty(this.property);
        (this.basicValueBinder = new BasicValueBinder(BasicValueBinder.Kind.ATTRIBUTE, this.buildingContext)).setPropertyName(this.name);
        this.basicValueBinder.setReturnedClassName(this.returnedClassName);
        this.basicValueBinder.setColumns(this.columns);
        this.basicValueBinder.setPersistentClassName(containerClassName);
        this.basicValueBinder.setType(this.property, this.returnedClass, containerClassName, this.holder.resolveAttributeConverterDescriptor(this.property));
        this.basicValueBinder.setReferencedEntityName(this.referencedEntityName);
        this.basicValueBinder.setAccessType(this.accessType);
        this.value = this.basicValueBinder.make();
        return this.makeProperty();
    }
    
    private void callAttributeBinders(final Property property, final Map<String, PersistentClass> persistentClasses) {
        for (final Annotation containingAnnotation : HCANNHelper.findContainingAnnotations(this.property, AttributeBinderType.class)) {
            final AttributeBinderType binderType = containingAnnotation.annotationType().getAnnotation(AttributeBinderType.class);
            try {
                final AttributeBinder binder = (AttributeBinder)binderType.binder().newInstance();
                final PersistentClass persistentClass = (this.entityBinder != null) ? this.entityBinder.getPersistentClass() : persistentClasses.get(this.holder.getEntityName());
                binder.bind(containingAnnotation, this.buildingContext, persistentClass, property);
            }
            catch (final Exception e) {
                throw new AnnotationException("error processing @AttributeBinderType annotation '" + containingAnnotation, (Throwable)e);
            }
        }
    }
    
    public Property makePropertyAndBind() {
        return this.bind(this.makeProperty());
    }
    
    public Property makePropertyValueAndBind() {
        return this.bind(this.makePropertyAndValue());
    }
    
    public void setToMany(final boolean toMany) {
        this.toMany = toMany;
    }
    
    private Property bind(final Property property) {
        if (this.isId) {
            this.bindId(property);
        }
        else {
            this.holder.addProperty(property, this.columns, this.declaringClass);
        }
        this.callAttributeBindersInSecondPass(property);
        return property;
    }
    
    void callAttributeBindersInSecondPass(final Property property) {
        final InFlightMetadataCollector metadataCollector = this.buildingContext.getMetadataCollector();
        if (metadataCollector.isInSecondPass()) {
            this.callAttributeBinders(property, metadataCollector.getEntityBindingMap());
        }
        else {
            metadataCollector.addSecondPass(persistentClasses -> this.callAttributeBinders(property, persistentClasses));
        }
    }
    
    private void bindId(final Property property) {
        final RootClass rootClass = (RootClass)this.holder.getPersistentClass();
        if (this.toMany || this.entityBinder.wrapIdsInEmbeddedComponents()) {
            this.getOrCreateCompositeId(rootClass).addProperty(property);
        }
        else {
            rootClass.setIdentifier((KeyValue)this.getValue());
            if (this.embedded) {
                rootClass.setEmbeddedIdentifier(true);
            }
            else {
                rootClass.setIdentifierProperty(property);
                final MappedSuperclass superclass = BinderHelper.getMappedSuperclassOrNull(this.declaringClass, this.inheritanceStatePerClass, this.buildingContext);
                this.setDeclaredIdentifier(rootClass, superclass, property);
            }
        }
    }
    
    private void setDeclaredIdentifier(final RootClass rootClass, final MappedSuperclass superclass, final Property prop) {
        ClassPropertyHolder.handleGenericComponentProperty(prop, this.buildingContext);
        if (superclass == null) {
            rootClass.setDeclaredIdentifierProperty(prop);
        }
        else {
            final Class class1;
            final Class<?> type = class1 = this.buildingContext.getBootstrapContext().getReflectionManager().toClass(this.declaringClass);
            final boolean allowCollections = false;
            final MetadataBuildingContext buildingContext = this.buildingContext;
            Objects.requireNonNull(superclass);
            ClassPropertyHolder.prepareActualProperty(prop, class1, allowCollections, buildingContext, superclass::setDeclaredIdentifierProperty);
        }
    }
    
    private Component getOrCreateCompositeId(final RootClass rootClass) {
        final Component id = (Component)rootClass.getIdentifier();
        if (id == null) {
            final Component identifier = EmbeddableBinder.createEmbeddable(this.holder, new PropertyPreloadedData(), true, false, this.resolveCustomInstantiator(this.property, this.returnedClass), this.buildingContext);
            rootClass.setIdentifier(identifier);
            identifier.setNullValue("undefined");
            rootClass.setEmbeddedIdentifier(true);
            rootClass.setIdentifierMapper(identifier);
            return identifier;
        }
        return id;
    }
    
    private Class<? extends EmbeddableInstantiator> resolveCustomInstantiator(final XProperty property, final XClass embeddableClass) {
        if (property.isAnnotationPresent(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiator.class)) {
            return property.getAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiator.class).value();
        }
        if (embeddableClass.isAnnotationPresent(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiator.class)) {
            return embeddableClass.getAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiator.class).value();
        }
        return null;
    }
    
    public Property makeProperty() {
        this.validateMake();
        PropertyBinder.LOG.debugf("Building property %s", this.name);
        final Property property = new Property();
        property.setName(this.name);
        property.setValue(this.value);
        property.setLazy(this.lazy);
        property.setLazyGroup(this.lazyGroup);
        property.setCascade(this.cascade);
        property.setPropertyAccessorName(this.accessType.getType());
        property.setReturnedClassName(this.returnedClassName);
        this.handleValueGeneration(property);
        this.handleNaturalId(property);
        this.handleLob(property);
        this.handleMutability(property);
        this.handleOptional(property);
        this.inferOptimisticLocking(property);
        PropertyBinder.LOG.tracev("Cascading {0} with {1}", this.name, this.cascade);
        return property;
    }
    
    private void handleValueGeneration(final Property property) {
        if (this.property != null) {
            property.setValueGeneratorCreator(this.getValueGenerationFromAnnotations(this.property));
        }
    }
    
    private GeneratorCreator getValueGenerationFromAnnotations(final XProperty property) {
        GeneratorCreator creator = null;
        for (final Annotation annotation : property.getAnnotations()) {
            final GeneratorCreator candidate = GeneratorBinder.generatorCreator(property, annotation);
            if (candidate != null) {
                if (creator != null) {
                    throw new AnnotationException("Property '" + StringHelper.qualify(this.holder.getPath(), this.name) + "' has multiple '@ValueGenerationType' annotations");
                }
                creator = candidate;
            }
        }
        return creator;
    }
    
    private void handleLob(final Property property) {
        if (this.property != null) {
            property.setLob(this.property.isAnnotationPresent(Lob.class));
        }
    }
    
    private void handleMutability(final Property property) {
        if (this.property != null && this.property.isAnnotationPresent(Immutable.class)) {
            this.updatable = false;
        }
        property.setInsertable(this.insertable);
        property.setUpdateable(this.updatable);
    }
    
    private void handleOptional(final Property property) {
        if (this.property != null) {
            property.setOptional(!this.isId && isOptional(this.property, this.holder));
            if (property.isOptional()) {
                final OptionalDeterminationSecondPass secondPass = persistentClasses -> {
                    if (property.getPersistentClass() != null) {
                        property.getPersistentClass().getJoins().iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final Join join = iterator.next();
                            if (join.getProperties().contains(property)) {
                                return;
                            }
                        }
                    }
                    if (!property.getValue().isNullable()) {
                        property.setOptional(false);
                    }
                    return;
                };
                this.buildingContext.getMetadataCollector().addSecondPass(secondPass);
            }
        }
    }
    
    private void handleNaturalId(final Property property) {
        if (this.property != null && this.entityBinder != null) {
            final NaturalId naturalId = this.property.getAnnotation(NaturalId.class);
            if (naturalId != null) {
                if (!this.entityBinder.isRootEntity()) {
                    throw new AnnotationException("Property '" + StringHelper.qualify(this.holder.getPath(), this.name) + "' belongs to an entity subclass and may not be annotated '@NaturalId' (only a property of a root '@Entity' or a '@MappedSuperclass' may be a '@NaturalId')");
                }
                if (!naturalId.mutable()) {
                    this.updatable = false;
                }
                property.setNaturalIdentifier(true);
            }
        }
    }
    
    private void inferOptimisticLocking(final Property property) {
        if (this.value instanceof Collection) {
            property.setOptimisticLocked(((Collection)this.value).isOptimisticLocked());
        }
        else if (this.property != null && this.property.isAnnotationPresent(OptimisticLock.class)) {
            final OptimisticLock optimisticLock = this.property.getAnnotation(OptimisticLock.class);
            this.validateOptimisticLock(optimisticLock);
            property.setOptimisticLocked(!optimisticLock.excluded());
        }
        else {
            property.setOptimisticLocked(!this.isToOneValue(this.value) || this.insertable);
        }
    }
    
    private void validateOptimisticLock(final OptimisticLock optimisticLock) {
        if (optimisticLock.excluded()) {
            if (this.property.isAnnotationPresent(Version.class)) {
                throw new AnnotationException("Property '" + StringHelper.qualify(this.holder.getPath(), this.name) + "' is annotated '@OptimisticLock(excluded=true)' and '@Version'");
            }
            if (this.property.isAnnotationPresent(Id.class)) {
                throw new AnnotationException("Property '" + StringHelper.qualify(this.holder.getPath(), this.name) + "' is annotated '@OptimisticLock(excluded=true)' and '@Id'");
            }
            if (this.property.isAnnotationPresent(EmbeddedId.class)) {
                throw new AnnotationException("Property '" + StringHelper.qualify(this.holder.getPath(), this.name) + "' is annotated '@OptimisticLock(excluded=true)' and '@EmbeddedId'");
            }
        }
    }
    
    static int addElementsOfClass(final List<PropertyData> elements, final PropertyContainer propertyContainer, final MetadataBuildingContext context, int idPropertyCounter) {
        for (final XProperty property : propertyContainer.propertyIterator()) {
            idPropertyCounter = addProperty(propertyContainer, property, elements, context, idPropertyCounter);
        }
        return idPropertyCounter;
    }
    
    private static int addProperty(final PropertyContainer propertyContainer, final XProperty property, final List<PropertyData> inFlightPropertyDataList, final MetadataBuildingContext context, int idPropertyCounter) {
        for (final PropertyData propertyData : inFlightPropertyDataList) {
            if (propertyData.getPropertyName().equals(property.getName())) {
                checkIdProperty(property, propertyData);
                return idPropertyCounter;
            }
        }
        final XClass declaringClass = propertyContainer.getDeclaringClass();
        final XClass entity = propertyContainer.getEntityAtStake();
        final PropertyData propertyAnnotatedElement = new PropertyInferredData(declaringClass, property, propertyContainer.getClassLevelAccessType().getType(), context.getBootstrapContext().getReflectionManager());
        final XAnnotatedElement element = propertyAnnotatedElement.getProperty();
        if (hasIdAnnotation(element)) {
            inFlightPropertyDataList.add(0, propertyAnnotatedElement);
            handleIdProperty(propertyContainer, context, declaringClass, entity, element);
            if (BinderHelper.hasToOneAnnotation(element)) {
                context.getMetadataCollector().addToOneAndIdProperty(entity, propertyAnnotatedElement);
            }
            ++idPropertyCounter;
        }
        else {
            inFlightPropertyDataList.add(propertyAnnotatedElement);
        }
        if (element.isAnnotationPresent(MapsId.class)) {
            context.getMetadataCollector().addPropertyAnnotatedWithMapsId(entity, propertyAnnotatedElement);
        }
        return idPropertyCounter;
    }
    
    private static void checkIdProperty(final XProperty property, final PropertyData propertyData) {
        final Id incomingIdProperty = property.getAnnotation(Id.class);
        final Id existingIdProperty = propertyData.getProperty().getAnnotation(Id.class);
        if (incomingIdProperty != null && existingIdProperty == null) {
            throw new MappingException(String.format("You cannot override the [%s] non-identifier property from the [%s] base class or @MappedSuperclass and make it an identifier in the [%s] subclass", propertyData.getProperty().getName(), propertyData.getProperty().getDeclaringClass().getName(), property.getDeclaringClass().getName()));
        }
    }
    
    private static void handleIdProperty(final PropertyContainer propertyContainer, final MetadataBuildingContext context, final XClass declaringClass, final XClass entity, final XAnnotatedElement element) {
        if (context.getBuildingOptions().isSpecjProprietarySyntaxEnabled() && element.isAnnotationPresent(Id.class) && element.isAnnotationPresent(Column.class)) {
            final String columnName = element.getAnnotation(Column.class).name();
            for (final XProperty property : declaringClass.getDeclaredProperties(AccessType.FIELD.getType())) {
                if (!property.isAnnotationPresent(MapsId.class) && isJoinColumnPresent(columnName, property)) {
                    context.getMetadataCollector().addPropertyAnnotatedWithMapsIdSpecj(entity, new PropertyInferredData(declaringClass, property, propertyContainer.getClassLevelAccessType().getType(), context.getBootstrapContext().getReflectionManager()), element.toString());
                }
            }
        }
    }
    
    private static boolean isJoinColumnPresent(final String columnName, final XProperty property) {
        if (property.isAnnotationPresent(JoinColumn.class) && property.getAnnotation(JoinColumn.class).name().equals(columnName)) {
            return true;
        }
        if (property.isAnnotationPresent(JoinColumns.class)) {
            for (final JoinColumn columnAnnotation : property.getAnnotation(JoinColumns.class).value()) {
                if (columnName.equals(columnAnnotation.name())) {
                    return true;
                }
            }
        }
        return false;
    }
    
    static boolean hasIdAnnotation(final XAnnotatedElement element) {
        return element.isAnnotationPresent(Id.class) || element.isAnnotationPresent(EmbeddedId.class);
    }
    
    public static void processElementAnnotations(final PropertyHolder propertyHolder, final Nullability nullability, final PropertyData inferredData, final Map<String, IdentifierGeneratorDefinition> classGenerators, final EntityBinder entityBinder, final boolean isIdentifierMapper, final boolean isComponentEmbedded, final boolean inSecondPass, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass) throws MappingException {
        if (alreadyProcessedBySuper(propertyHolder, inferredData, entityBinder)) {
            PropertyBinder.LOG.debugf("Skipping attribute [%s : %s] as it was already processed as part of super hierarchy", inferredData.getClassOrElementName(), inferredData.getPropertyName());
        }
        else {
            if (PropertyBinder.LOG.isTraceEnabled()) {
                PropertyBinder.LOG.tracev("Processing annotations of {0}.{1}", propertyHolder.getEntityName(), inferredData.getPropertyName());
            }
            final XProperty property = inferredData.getProperty();
            if (property.isAnnotationPresent(Parent.class)) {
                handleParentProperty(propertyHolder, inferredData, property);
            }
            else {
                buildProperty(propertyHolder, nullability, inferredData, classGenerators, entityBinder, isIdentifierMapper, isComponentEmbedded, inSecondPass, context, inheritanceStatePerClass, property, inferredData.getClassOrElement());
            }
        }
    }
    
    private static boolean alreadyProcessedBySuper(final PropertyHolder holder, final PropertyData data, final EntityBinder binder) {
        return !holder.isComponent() && binder.isPropertyDefinedInSuperHierarchy(data.getPropertyName());
    }
    
    private static void handleParentProperty(final PropertyHolder holder, final PropertyData data, final XProperty property) {
        if (holder.isComponent()) {
            holder.setParentProperty(property.getName());
            return;
        }
        throw new AnnotationException("Property '" + BinderHelper.getPath(holder, data) + "' is annotated '@Parent' but is not a member of an embeddable class");
    }
    
    private static void buildProperty(final PropertyHolder propertyHolder, final Nullability nullability, final PropertyData inferredData, final Map<String, IdentifierGeneratorDefinition> classGenerators, final EntityBinder entityBinder, final boolean isIdentifierMapper, final boolean isComponentEmbedded, final boolean inSecondPass, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass, final XProperty property, final XClass returnedClass) {
        final ColumnsBuilder columnsBuilder = new ColumnsBuilder(propertyHolder, nullability, property, inferredData, entityBinder, context).extractMetadata();
        final PropertyBinder propertyBinder = new PropertyBinder();
        propertyBinder.setName(inferredData.getPropertyName());
        propertyBinder.setReturnedClassName(inferredData.getTypeName());
        propertyBinder.setAccessType(inferredData.getDefaultAccess());
        propertyBinder.setHolder(propertyHolder);
        propertyBinder.setProperty(property);
        propertyBinder.setReturnedClass(inferredData.getPropertyClass());
        propertyBinder.setBuildingContext(context);
        if (isIdentifierMapper) {
            propertyBinder.setInsertable(false);
            propertyBinder.setUpdatable(false);
        }
        propertyBinder.setDeclaringClass(inferredData.getDeclaringClass());
        propertyBinder.setEntityBinder(entityBinder);
        propertyBinder.setInheritanceStatePerClass(inheritanceStatePerClass);
        propertyBinder.setId(!entityBinder.isIgnoreIdAnnotations() && hasIdAnnotation(property));
        final LazyGroup lazyGroupAnnotation = property.getAnnotation(LazyGroup.class);
        if (lazyGroupAnnotation != null) {
            propertyBinder.setLazyGroup(lazyGroupAnnotation.value());
        }
        final AnnotatedJoinColumns joinColumns = columnsBuilder.getJoinColumns();
        final AnnotatedColumns columns = bindProperty(propertyHolder, nullability, inferredData, classGenerators, entityBinder, isIdentifierMapper, isComponentEmbedded, inSecondPass, context, inheritanceStatePerClass, property, returnedClass, columnsBuilder, propertyBinder);
        addIndexes(inSecondPass, property, columns, joinColumns);
        addNaturalIds(inSecondPass, property, columns, joinColumns, context);
    }
    
    private static AnnotatedColumns bindProperty(final PropertyHolder propertyHolder, final Nullability nullability, final PropertyData inferredData, final Map<String, IdentifierGeneratorDefinition> classGenerators, final EntityBinder entityBinder, final boolean isIdentifierMapper, final boolean isComponentEmbedded, final boolean inSecondPass, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass, final XProperty property, final XClass returnedClass, final ColumnsBuilder columnsBuilder, final PropertyBinder propertyBinder) {
        if (isVersion(property)) {
            bindVersionProperty(propertyHolder, inferredData, isIdentifierMapper, context, inheritanceStatePerClass, columnsBuilder.getColumns(), propertyBinder);
        }
        else if (isManyToOne(property)) {
            ToOneBinder.bindManyToOne(propertyHolder, inferredData, isIdentifierMapper, inSecondPass, context, property, columnsBuilder.getJoinColumns(), propertyBinder, isForcePersist(property));
        }
        else if (isOneToOne(property)) {
            ToOneBinder.bindOneToOne(propertyHolder, inferredData, isIdentifierMapper, inSecondPass, context, property, columnsBuilder.getJoinColumns(), propertyBinder, isForcePersist(property));
        }
        else if (isAny(property)) {
            AnyBinder.bindAny(propertyHolder, nullability, inferredData, entityBinder, isIdentifierMapper, context, property, columnsBuilder.getJoinColumns(), isForcePersist(property));
        }
        else if (isCollection(property)) {
            CollectionBinder.bindCollection(propertyHolder, nullability, inferredData, classGenerators, entityBinder, isIdentifierMapper, context, inheritanceStatePerClass, property, columnsBuilder.getJoinColumns());
        }
        else if (!propertyBinder.isId() || !entityBinder.isIgnoreIdAnnotations()) {
            return bindBasic(propertyHolder, nullability, inferredData, classGenerators, entityBinder, isIdentifierMapper, isComponentEmbedded, context, inheritanceStatePerClass, property, columnsBuilder, columnsBuilder.getColumns(), returnedClass, propertyBinder);
        }
        return columnsBuilder.getColumns();
    }
    
    private static boolean isVersion(final XProperty property) {
        return property.isAnnotationPresent(Version.class);
    }
    
    private static boolean isOneToOne(final XProperty property) {
        return property.isAnnotationPresent(OneToOne.class);
    }
    
    private static boolean isManyToOne(final XProperty property) {
        return property.isAnnotationPresent(ManyToOne.class);
    }
    
    private static boolean isAny(final XProperty property) {
        return property.isAnnotationPresent(Any.class);
    }
    
    private static boolean isCollection(final XProperty property) {
        return property.isAnnotationPresent(OneToMany.class) || property.isAnnotationPresent(ManyToMany.class) || property.isAnnotationPresent(ElementCollection.class) || property.isAnnotationPresent(ManyToAny.class);
    }
    
    private static boolean isForcePersist(final XProperty property) {
        return property.isAnnotationPresent(MapsId.class) || property.isAnnotationPresent(Id.class);
    }
    
    private static void bindVersionProperty(final PropertyHolder propertyHolder, final PropertyData inferredData, final boolean isIdentifierMapper, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass, final AnnotatedColumns columns, final PropertyBinder propertyBinder) {
        checkVersionProperty(propertyHolder, isIdentifierMapper);
        if (PropertyBinder.LOG.isTraceEnabled()) {
            PropertyBinder.LOG.tracev("{0} is a version property", inferredData.getPropertyName());
        }
        final RootClass rootClass = (RootClass)propertyHolder.getPersistentClass();
        propertyBinder.setColumns(columns);
        final Property property = propertyBinder.makePropertyValueAndBind();
        propertyBinder.getBasicValueBinder().setVersion(true);
        rootClass.setVersion(property);
        final XClass declaringClass = inferredData.getDeclaringClass();
        final MappedSuperclass superclass = BinderHelper.getMappedSuperclassOrNull(declaringClass, inheritanceStatePerClass, context);
        if (superclass != null) {
            if (superclass.getDeclaredVersion() == null) {
                superclass.setDeclaredVersion(property);
            }
        }
        else {
            rootClass.setDeclaredVersion(property);
        }
        rootClass.setOptimisticLockStyle(OptimisticLockStyle.VERSION);
        if (PropertyBinder.LOG.isTraceEnabled()) {
            final SimpleValue versionValue = (SimpleValue)rootClass.getVersion().getValue();
            PropertyBinder.LOG.tracev("Version name: {0}, unsavedValue: {1}", rootClass.getVersion().getName(), versionValue.getNullValue());
        }
    }
    
    private static void checkVersionProperty(final PropertyHolder propertyHolder, final boolean isIdentifierMapper) {
        if (isIdentifierMapper) {
            throw new AnnotationException("Class '" + propertyHolder.getEntityName() + "' is annotated '@IdClass' and may not have a property annotated '@Version'");
        }
        if (!(propertyHolder.getPersistentClass() instanceof RootClass)) {
            throw new AnnotationException("Entity '" + propertyHolder.getEntityName() + "' is a subclass in an entity class hierarchy and may not have a property annotated '@Version'");
        }
        if (!propertyHolder.isEntity()) {
            throw new AnnotationException("Embedded class '" + propertyHolder.getEntityName() + "' may not have a property annotated '@Version'");
        }
    }
    
    private static AnnotatedColumns bindBasic(final PropertyHolder propertyHolder, final Nullability nullability, final PropertyData inferredData, final Map<String, IdentifierGeneratorDefinition> classGenerators, final EntityBinder entityBinder, final boolean isIdentifierMapper, final boolean isComponentEmbedded, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass, final XProperty property, final ColumnsBuilder columnsBuilder, final AnnotatedColumns columns, final XClass returnedClass, PropertyBinder propertyBinder) {
        boolean isOverridden;
        boolean isComposite;
        AnnotatedColumns actualColumns;
        if (isIdentifierMapper || propertyBinder.isId() || propertyHolder.isOrWithinEmbeddedId() || propertyHolder.isInIdClass()) {
            final PropertyData overridingProperty = BinderHelper.getPropertyOverriddenByMapperOrMapsId(propertyBinder.isId(), propertyHolder, property.getName(), context);
            if (overridingProperty != null) {
                isOverridden = true;
                isComposite = isComposite(inheritanceStatePerClass, property, returnedClass, overridingProperty);
                actualColumns = columnsBuilder.overrideColumnFromMapperOrMapsIdProperty(propertyBinder.isId());
            }
            else {
                isOverridden = false;
                isComposite = EmbeddableBinder.isEmbedded(property, returnedClass);
                actualColumns = columns;
            }
        }
        else {
            isOverridden = false;
            isComposite = EmbeddableBinder.isEmbedded(property, returnedClass);
            actualColumns = columns;
        }
        final Class<? extends CompositeUserType<?>> compositeUserType = resolveCompositeUserType(inferredData, context);
        if (isComposite || compositeUserType != null) {
            if (property.isArray() && property.getElementClass() != null && EmbeddableBinder.isEmbedded(property, property.getElementClass())) {
                propertyBinder.setComponentElement(EmbeddableBinder.bindEmbeddable(inferredData, propertyHolder, entityBinder.getPropertyAccessor(property), entityBinder, isIdentifierMapper, context, isComponentEmbedded, propertyBinder.isId(), inheritanceStatePerClass, null, null, EmbeddableBinder.determineCustomInstantiator(property, returnedClass, context), compositeUserType, null, columns));
                propertyBinder.setColumns(actualColumns);
                propertyBinder.makePropertyValueAndBind();
            }
            else {
                propertyBinder = EmbeddableBinder.createCompositeBinder(propertyHolder, inferredData, entityBinder, isIdentifierMapper, isComponentEmbedded, context, inheritanceStatePerClass, property, actualColumns, returnedClass, propertyBinder, isOverridden, compositeUserType);
            }
        }
        else if (property.isCollection() && property.getElementClass() != null && EmbeddableBinder.isEmbedded(property, property.getElementClass())) {
            propertyBinder.setComponentElement(EmbeddableBinder.bindEmbeddable(inferredData, propertyHolder, entityBinder.getPropertyAccessor(property), entityBinder, isIdentifierMapper, context, isComponentEmbedded, propertyBinder.isId(), inheritanceStatePerClass, null, null, EmbeddableBinder.determineCustomInstantiator(property, property.getElementClass(), context), compositeUserType, null, columns));
            propertyBinder.setColumns(actualColumns);
            propertyBinder.makePropertyValueAndBind();
        }
        else {
            createBasicBinder(propertyHolder, inferredData, nullability, context, property, actualColumns, propertyBinder, isOverridden);
        }
        if (isOverridden) {
            handleGeneratorsForOverriddenId(propertyHolder, classGenerators, context, property, propertyBinder);
        }
        else if (propertyBinder.isId()) {
            if (isIdentifierMapper) {
                throw new AnnotationException("Property '" + BinderHelper.getPath(propertyHolder, inferredData) + "' belongs to an '@IdClass' and may not be annotated '@Id' or '@EmbeddedId'");
            }
            processId(propertyHolder, inferredData, (SimpleValue)propertyBinder.getValue(), classGenerators, context);
        }
        return actualColumns;
    }
    
    private static boolean isComposite(final Map<XClass, InheritanceState> inheritanceStatePerClass, final XProperty property, final XClass returnedClass, final PropertyData overridingProperty) {
        final InheritanceState state = inheritanceStatePerClass.get(overridingProperty.getClassOrElement());
        return (state != null) ? state.hasIdClassOrEmbeddedId() : EmbeddableBinder.isEmbedded(property, returnedClass);
    }
    
    private static void handleGeneratorsForOverriddenId(final PropertyHolder propertyHolder, final Map<String, IdentifierGeneratorDefinition> classGenerators, final MetadataBuildingContext context, final XProperty property, final PropertyBinder propertyBinder) {
        final PropertyData mapsIdProperty = BinderHelper.getPropertyOverriddenByMapperOrMapsId(propertyBinder.isId(), propertyHolder, property.getName(), context);
        final IdentifierGeneratorDefinition foreignGenerator = GeneratorBinder.createForeignGenerator(mapsIdProperty);
        if (BinderHelper.isGlobalGeneratorNameGlobal(context)) {
            context.getMetadataCollector().addSecondPass(new IdGeneratorResolverSecondPass((SimpleValue)propertyBinder.getValue(), property, foreignGenerator.getStrategy(), foreignGenerator.getName(), context, foreignGenerator));
        }
        else {
            final Map<String, IdentifierGeneratorDefinition> generators = new HashMap<String, IdentifierGeneratorDefinition>(classGenerators);
            generators.put(foreignGenerator.getName(), foreignGenerator);
            GeneratorBinder.makeIdGenerator((SimpleValue)propertyBinder.getValue(), property, foreignGenerator.getStrategy(), foreignGenerator.getName(), context, generators);
        }
    }
    
    private static void createBasicBinder(final PropertyHolder propertyHolder, final PropertyData inferredData, final Nullability nullability, final MetadataBuildingContext context, final XProperty property, final AnnotatedColumns columns, final PropertyBinder propertyBinder, final boolean isOverridden) {
        if (shouldForceNotNull(nullability, propertyBinder, isExplicitlyOptional(property))) {
            forceColumnsNotNull(propertyHolder, inferredData, columns, propertyBinder);
        }
        propertyBinder.setLazy(isLazy(property));
        propertyBinder.setColumns(columns);
        if (isOverridden) {
            final PropertyData mapsIdProperty = BinderHelper.getPropertyOverriddenByMapperOrMapsId(propertyBinder.isId(), propertyHolder, property.getName(), context);
            propertyBinder.setReferencedEntityName(mapsIdProperty.getClassOrElementName());
        }
        propertyBinder.makePropertyValueAndBind();
    }
    
    private static void forceColumnsNotNull(final PropertyHolder holder, final PropertyData data, final AnnotatedColumns columns, final PropertyBinder binder) {
        for (final AnnotatedColumn column : columns.getColumns()) {
            if (binder.isId() && column.isFormula()) {
                throw new CannotForceNonNullableException("Identifier property '" + BinderHelper.getPath(holder, data) + "' cannot map to a '@Formula'");
            }
            column.forceNotNull();
        }
    }
    
    private static boolean shouldForceNotNull(final Nullability nullability, final PropertyBinder binder, final boolean optional) {
        return binder.isId() || (!optional && nullability != Nullability.FORCED_NULL);
    }
    
    private static boolean isExplicitlyOptional(final XProperty property) {
        return !property.isAnnotationPresent(Basic.class) || property.getAnnotation(Basic.class).optional();
    }
    
    public static boolean isOptional(final XProperty property, final PropertyHolder propertyHolder) {
        return property.isAnnotationPresent(Basic.class) ? property.getAnnotation(Basic.class).optional() : (property.isArray() || (propertyHolder != null && propertyHolder.isComponent()) || !property.getClassOrElementClass().isPrimitive());
    }
    
    private static boolean isLazy(final XProperty property) {
        return property.isAnnotationPresent(Basic.class) && property.getAnnotation(Basic.class).fetch() == FetchType.LAZY;
    }
    
    private static void addIndexes(final boolean inSecondPass, final XProperty property, final AnnotatedColumns columns, final AnnotatedJoinColumns joinColumns) {
        final Index index = property.getAnnotation(Index.class);
        if (index != null) {
            if (joinColumns != null) {
                for (final AnnotatedColumn column : joinColumns.getColumns()) {
                    column.addIndex(index, inSecondPass);
                }
            }
            else if (columns != null) {
                for (final AnnotatedColumn column : columns.getColumns()) {
                    column.addIndex(index, inSecondPass);
                }
            }
        }
    }
    
    private static void addNaturalIds(final boolean inSecondPass, final XProperty property, final AnnotatedColumns columns, final AnnotatedJoinColumns joinColumns, final MetadataBuildingContext context) {
        final NaturalId naturalId = property.getAnnotation(NaturalId.class);
        if (naturalId != null) {
            final Database database = context.getMetadataCollector().getDatabase();
            if (joinColumns != null) {
                final Identifier name = context.getBuildingOptions().getImplicitNamingStrategy().determineUniqueKeyName(new ImplicitUniqueKeyNameSource() {
                    @Override
                    public Identifier getTableName() {
                        return joinColumns.getTable().getNameIdentifier();
                    }
                    
                    @Override
                    public List<Identifier> getColumnNames() {
                        return Collections.singletonList(Identifier.toIdentifier("_NaturalID"));
                    }
                    
                    @Override
                    public Identifier getUserProvidedIdentifier() {
                        return null;
                    }
                    
                    @Override
                    public MetadataBuildingContext getBuildingContext() {
                        return context;
                    }
                });
                final String keyName = name.render(database.getDialect());
                for (final AnnotatedColumn column : joinColumns.getColumns()) {
                    column.addUniqueKey(keyName, inSecondPass);
                }
            }
            else {
                final Identifier name = context.getBuildingOptions().getImplicitNamingStrategy().determineUniqueKeyName(new ImplicitUniqueKeyNameSource() {
                    @Override
                    public Identifier getTableName() {
                        return columns.getTable().getNameIdentifier();
                    }
                    
                    @Override
                    public List<Identifier> getColumnNames() {
                        return Collections.singletonList(Identifier.toIdentifier("_NaturalID"));
                    }
                    
                    @Override
                    public Identifier getUserProvidedIdentifier() {
                        return null;
                    }
                    
                    @Override
                    public MetadataBuildingContext getBuildingContext() {
                        return context;
                    }
                });
                final String keyName = name.render(database.getDialect());
                for (final AnnotatedColumn column : columns.getColumns()) {
                    column.addUniqueKey(keyName, inSecondPass);
                }
            }
        }
    }
    
    private static Class<? extends CompositeUserType<?>> resolveCompositeUserType(final PropertyData inferredData, final MetadataBuildingContext context) {
        final XProperty property = inferredData.getProperty();
        final XClass returnedClass = inferredData.getClassOrElement();
        if (property != null) {
            final CompositeType compositeType = HCANNHelper.findAnnotation(property, CompositeType.class);
            if (compositeType != null) {
                return compositeType.value();
            }
            final Class<? extends CompositeUserType<?>> compositeUserType = TimeZoneStorageHelper.resolveTimeZoneStorageCompositeUserType(property, returnedClass, context);
            if (compositeUserType != null) {
                return compositeUserType;
            }
        }
        if (returnedClass != null) {
            final Class<?> embeddableClass = context.getBootstrapContext().getReflectionManager().toClass(returnedClass);
            if (embeddableClass != null) {
                return context.getMetadataCollector().findRegisteredCompositeUserType(embeddableClass);
            }
        }
        return null;
    }
    
    static void processId(final PropertyHolder propertyHolder, final PropertyData inferredData, final SimpleValue idValue, final Map<String, IdentifierGeneratorDefinition> classGenerators, final MetadataBuildingContext context) {
        final XProperty idProperty = inferredData.getProperty();
        final List<Annotation> idGeneratorAnnotations = HCANNHelper.findContainingAnnotations(idProperty, IdGeneratorType.class);
        final List<Annotation> generatorAnnotations = HCANNHelper.findContainingAnnotations(idProperty, ValueGenerationType.class);
        removeIdGenerators(generatorAnnotations, idGeneratorAnnotations);
        if (idGeneratorAnnotations.size() + generatorAnnotations.size() > 1) {
            throw new AnnotationException("Property '" + BinderHelper.getPath(propertyHolder, inferredData) + "' has too many generator annotations " + CollectionHelper.combine(idGeneratorAnnotations, generatorAnnotations));
        }
        if (!idGeneratorAnnotations.isEmpty()) {
            final Annotation annotation = idGeneratorAnnotations.get(0);
            final ServiceRegistry serviceRegistry = context.getBootstrapContext().getServiceRegistry();
            final BeanContainer beanContainer = Helper.allowExtensionsInCdi(serviceRegistry) ? serviceRegistry.requireService(ManagedBeanRegistry.class).getBeanContainer() : null;
            idValue.setCustomIdGeneratorCreator(GeneratorBinder.identifierGeneratorCreator(idProperty, annotation, beanContainer));
        }
        else {
            if (!generatorAnnotations.isEmpty()) {
                throw new AnnotationException("Property '" + BinderHelper.getPath(propertyHolder, inferredData) + "' is annotated '" + generatorAnnotations.get(0).annotationType() + "' which is not an '@IdGeneratorType'");
            }
            if (idProperty.isAnnotationPresent(GeneratedValue.class)) {
                final XClass entityClass = inferredData.getClassOrElement();
                GeneratorBinder.createIdGenerator(idValue, classGenerators, context, entityClass, idProperty);
                if (PropertyBinder.LOG.isTraceEnabled()) {
                    PropertyBinder.LOG.tracev("Bind {0} on {1}", BinderHelper.isCompositeId(entityClass, idProperty) ? "@EmbeddedId" : "@Id", inferredData.getPropertyName());
                }
            }
        }
    }
    
    private static void removeIdGenerators(final List<Annotation> generatorAnnotations, final List<Annotation> idGeneratorAnnotations) {
        for (final Annotation id : idGeneratorAnnotations) {
            generatorAnnotations.removeIf(gen -> gen.annotationType().equals(id.annotationType()));
        }
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, PropertyBinder.class.getName());
    }
}
