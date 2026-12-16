// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Instantiator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToMany;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToOne;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToOne;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XMethod;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyMixedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyCompositeUserTypeImpl;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.DiscriminatorValue;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.DiscriminatorFormula;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.DiscriminatorColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.FallbackBeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SingleTableSubclass;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.TypeBinder;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TypeBinderType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Convert;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embeddable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EmbeddedId;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embedded;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class EmbeddableBinder
{
    private static final CoreMessageLogger LOG;
    
    static PropertyBinder createCompositeBinder(final PropertyHolder propertyHolder, final PropertyData inferredData, final EntityBinder entityBinder, final boolean isIdentifierMapper, final boolean isComponentEmbedded, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass, final XProperty property, final AnnotatedColumns columns, final XClass returnedClass, final PropertyBinder propertyBinder, final boolean isOverridden, final Class<? extends CompositeUserType<?>> compositeUserType) {
        String referencedEntityName;
        String propertyName;
        AnnotatedJoinColumns actualColumns;
        if (isOverridden) {
            final PropertyData mapsIdProperty = BinderHelper.getPropertyOverriddenByMapperOrMapsId(propertyBinder.isId(), propertyHolder, property.getName(), context);
            referencedEntityName = mapsIdProperty.getClassOrElementName();
            propertyName = mapsIdProperty.getPropertyName();
            final AnnotatedJoinColumns parent = new AnnotatedJoinColumns();
            parent.setBuildingContext(context);
            parent.setPropertyHolder(propertyHolder);
            parent.setPropertyName(BinderHelper.getRelativePath(propertyHolder, propertyName));
            for (final AnnotatedColumn column : columns.getColumns()) {
                column.setParent(parent);
            }
            actualColumns = parent;
        }
        else {
            referencedEntityName = null;
            propertyName = null;
            actualColumns = null;
        }
        return createEmbeddedProperty(inferredData, propertyHolder, entityBinder, context, isComponentEmbedded, propertyBinder.isId(), inheritanceStatePerClass, bindEmbeddable(inferredData, propertyHolder, entityBinder.getPropertyAccessor(property), entityBinder, isIdentifierMapper, context, isComponentEmbedded, propertyBinder.isId(), inheritanceStatePerClass, referencedEntityName, propertyName, determineCustomInstantiator(property, returnedClass, context), compositeUserType, actualColumns, columns));
    }
    
    static boolean isEmbedded(final XProperty property, final XClass returnedClass) {
        return property.isAnnotationPresent(Embedded.class) || property.isAnnotationPresent(EmbeddedId.class) || (returnedClass.isAnnotationPresent(Embeddable.class) && !property.isAnnotationPresent(Convert.class));
    }
    
    public static Component bindEmbeddable(final PropertyData inferredData, final PropertyHolder propertyHolder, final AccessType propertyAccessor, final EntityBinder entityBinder, final boolean isIdentifierMapper, final MetadataBuildingContext context, final boolean isComponentEmbedded, final boolean isId, final Map<XClass, InheritanceState> inheritanceStatePerClass, final String referencedEntityName, final String propertyName, final Class<? extends EmbeddableInstantiator> customInstantiatorImpl, final Class<? extends CompositeUserType<?>> compositeUserTypeClass, final AnnotatedJoinColumns columns, final AnnotatedColumns annotatedColumns) {
        Component component;
        if (referencedEntityName != null) {
            component = createEmbeddable(propertyHolder, inferredData, isComponentEmbedded, isIdentifierMapper, customInstantiatorImpl, context);
            context.getMetadataCollector().addSecondPass(new CopyIdentifierComponentSecondPass(component, referencedEntityName, propertyName, columns, context));
        }
        else {
            component = fillEmbeddable(propertyHolder, inferredData, propertyAccessor, !isId, entityBinder, isComponentEmbedded, isIdentifierMapper, context.getMetadataCollector().isInSecondPass(), customInstantiatorImpl, compositeUserTypeClass, annotatedColumns, context, inheritanceStatePerClass);
        }
        if (isId) {
            component.setKey(true);
            checkEmbeddedId(inferredData, propertyHolder, referencedEntityName, component);
        }
        callTypeBinders(component, context, inferredData.getPropertyClass());
        return component;
    }
    
    private static void callTypeBinders(final Component component, final MetadataBuildingContext context, final XClass annotatedClass) {
        for (final Annotation containingAnnotation : HCANNHelper.findContainingAnnotations(annotatedClass, TypeBinderType.class)) {
            final TypeBinderType binderType = containingAnnotation.annotationType().getAnnotation(TypeBinderType.class);
            try {
                final TypeBinder binder = (TypeBinder)binderType.binder().newInstance();
                binder.bind(containingAnnotation, context, component);
            }
            catch (final Exception e) {
                throw new AnnotationException("error processing @TypeBinderType annotation '" + containingAnnotation, (Throwable)e);
            }
        }
    }
    
    private static PropertyBinder createEmbeddedProperty(final PropertyData inferredData, final PropertyHolder propertyHolder, final EntityBinder entityBinder, final MetadataBuildingContext context, final boolean isComponentEmbedded, final boolean isId, final Map<XClass, InheritanceState> inheritanceStatePerClass, final Component component) {
        final PropertyBinder binder = new PropertyBinder();
        binder.setDeclaringClass(inferredData.getDeclaringClass());
        binder.setName(inferredData.getPropertyName());
        binder.setValue(component);
        binder.setProperty(inferredData.getProperty());
        binder.setAccessType(inferredData.getDefaultAccess());
        binder.setEmbedded(isComponentEmbedded);
        binder.setHolder(propertyHolder);
        binder.setId(isId);
        binder.setEntityBinder(entityBinder);
        binder.setInheritanceStatePerClass(inheritanceStatePerClass);
        binder.setBuildingContext(context);
        binder.makePropertyAndBind();
        return binder;
    }
    
    private static void checkEmbeddedId(final PropertyData inferredData, final PropertyHolder propertyHolder, final String referencedEntityName, final Component component) {
        if (propertyHolder.getPersistentClass().getIdentifier() != null) {
            throw new AnnotationException("Embeddable class '" + component.getComponentClassName() + "' may not have a property annotated '@Id' since it is used by '" + BinderHelper.getPath(propertyHolder, inferredData) + "' as an '@EmbeddedId'");
        }
        if (referencedEntityName == null && component.getPropertySpan() == 0) {
            throw new AnnotationException("Embeddable class '" + component.getComponentClassName() + "' may not be used as an '@EmbeddedId' by '" + BinderHelper.getPath(propertyHolder, inferredData) + "' because it has no properties");
        }
    }
    
    static Component fillEmbeddable(final PropertyHolder propertyHolder, final PropertyData inferredData, final AccessType propertyAccessor, final boolean isNullable, final EntityBinder entityBinder, final boolean isComponentEmbedded, final boolean isIdentifierMapper, final boolean inSecondPass, final Class<? extends EmbeddableInstantiator> customInstantiatorImpl, final Class<? extends CompositeUserType<?>> compositeUserTypeClass, final AnnotatedColumns columns, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass) {
        return fillEmbeddable(propertyHolder, inferredData, null, propertyAccessor, isNullable, entityBinder, isComponentEmbedded, isIdentifierMapper, inSecondPass, customInstantiatorImpl, compositeUserTypeClass, columns, context, inheritanceStatePerClass, false);
    }
    
    static Component fillEmbeddable(final PropertyHolder propertyHolder, final PropertyData inferredData, final PropertyData baseInferredData, final AccessType propertyAccessor, final boolean isNullable, final EntityBinder entityBinder, final boolean isComponentEmbedded, final boolean isIdentifierMapper, final boolean inSecondPass, final Class<? extends EmbeddableInstantiator> customInstantiatorImpl, final Class<? extends CompositeUserType<?>> compositeUserTypeClass, final AnnotatedColumns columns, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass, final boolean isIdClass) {
        final Component component = createEmbeddable(propertyHolder, inferredData, isComponentEmbedded, isIdentifierMapper, customInstantiatorImpl, context);
        final String subpath = BinderHelper.getPath(propertyHolder, inferredData);
        EmbeddableBinder.LOG.tracev("Binding component with path: {0}", subpath);
        final PropertyHolder subholder = PropertyHolderBuilder.buildPropertyHolder(component, subpath, inferredData, propertyHolder, context, inheritanceStatePerClass);
        propertyHolder.startingProperty(inferredData.getProperty());
        CompositeUserType<?> compositeUserType;
        XClass returnedClassOrElement;
        if (compositeUserTypeClass == null) {
            compositeUserType = null;
            returnedClassOrElement = inferredData.getClassOrPluralElement();
        }
        else {
            compositeUserType = compositeUserType(compositeUserTypeClass, context);
            component.setTypeName(compositeUserTypeClass.getName());
            returnedClassOrElement = context.getBootstrapContext().getReflectionManager().toXClass(compositeUserType.embeddable());
        }
        AggregateComponentBinder.processAggregate(component, propertyHolder, inferredData, returnedClassOrElement, columns, context);
        final InheritanceState inheritanceState = inheritanceStatePerClass.get(returnedClassOrElement);
        if (inheritanceState != null) {
            inheritanceState.postProcess(component);
            bindDiscriminator(component, returnedClassOrElement, propertyHolder, subholder, inferredData, inheritanceState, context);
        }
        final XClass annotatedClass = inferredData.getPropertyClass();
        final Map<String, String> subclassToSuperclass = component.isPolymorphic() ? new HashMap<String, String>() : null;
        final List<PropertyData> classElements = collectClassElements(propertyAccessor, context, returnedClassOrElement, annotatedClass, isIdClass, subclassToSuperclass);
        if (component.isPolymorphic()) {
            validateInheritanceIsSupported(subholder, compositeUserType);
            final BasicType<?> discriminatorType = (BasicType<?>)component.getDiscriminator().getType();
            final Map<Object, String> discriminatorValues = new LinkedHashMap<Object, String>();
            collectDiscriminatorValue(returnedClassOrElement, discriminatorType, discriminatorValues);
            collectSubclassElements(propertyAccessor, context, returnedClassOrElement, classElements, discriminatorType, discriminatorValues, subclassToSuperclass);
            component.setDiscriminatorValues(discriminatorValues);
            component.setSubclassToSuperclass(subclassToSuperclass);
        }
        final List<PropertyData> baseClassElements = collectBaseClassElements(baseInferredData, propertyAccessor, context, annotatedClass);
        if (baseClassElements != null && !hasAnnotationsOnIdClass(annotatedClass)) {
            processIdClassElements(propertyHolder, baseInferredData, classElements, baseClassElements);
        }
        for (final PropertyData propertyAnnotatedElement : classElements) {
            PropertyBinder.processElementAnnotations(subholder, (entityBinder.getPersistentClass() instanceof SingleTableSubclass) ? Nullability.FORCED_NULL : (isNullable ? Nullability.NO_CONSTRAINT : Nullability.FORCED_NOT_NULL), propertyAnnotatedElement, new HashMap<String, IdentifierGeneratorDefinition>(), entityBinder, isIdentifierMapper, isComponentEmbedded, inSecondPass, context, inheritanceStatePerClass);
            final XProperty member = propertyAnnotatedElement.getProperty();
            if (isIdClass || subholder.isOrWithinEmbeddedId()) {
                final Property property = findProperty(component, member.getName());
                if (property == null) {
                    continue;
                }
                final SimpleValue value = (SimpleValue)property.getValue();
                PropertyBinder.processId(subholder, propertyAnnotatedElement, value, Map.of(), context);
            }
            else {
                if (member.isAnnotationPresent(GeneratedValue.class)) {
                    throw new AnnotationException("Property '" + member.getName() + "' of '" + BinderHelper.getPath(propertyHolder, inferredData) + "' is annotated '@GeneratedValue' but is not part of an identifier");
                }
                continue;
            }
        }
        if (compositeUserType != null) {
            processCompositeUserType(component, compositeUserType);
        }
        return component;
    }
    
    private static Property findProperty(final Component component, final String name) {
        for (final Property property : component.getProperties()) {
            if (property.getName().equals(name)) {
                return property;
            }
        }
        return null;
    }
    
    private static CompositeUserType<?> compositeUserType(final Class<? extends CompositeUserType<?>> compositeUserTypeClass, final MetadataBuildingContext context) {
        if (!context.getBuildingOptions().isAllowExtensionsInCdi()) {
            FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(compositeUserTypeClass);
        }
        return (CompositeUserType)context.getBootstrapContext().getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean(compositeUserTypeClass).getBeanInstance();
    }
    
    private static void bindDiscriminator(final Component component, final XClass componentClass, final PropertyHolder parentHolder, final PropertyHolder holder, final PropertyData propertyData, final InheritanceState inheritanceState, final MetadataBuildingContext context) {
        if (inheritanceState == null) {
            return;
        }
        final AnnotatedDiscriminatorColumn discriminatorColumn = processEmbeddableDiscriminatorProperties(componentClass, propertyData, parentHolder, holder, inheritanceState, context);
        if (discriminatorColumn != null) {
            bindDiscriminatorColumnToComponent(component, discriminatorColumn, holder, context);
        }
    }
    
    private static AnnotatedDiscriminatorColumn processEmbeddableDiscriminatorProperties(final XClass annotatedClass, final PropertyData propertyData, final PropertyHolder parentHolder, final PropertyHolder holder, final InheritanceState inheritanceState, final MetadataBuildingContext context) {
        final DiscriminatorColumn discriminatorColumn = annotatedClass.getAnnotation(DiscriminatorColumn.class);
        final DiscriminatorFormula discriminatorFormula = BinderHelper.getOverridableAnnotation(annotatedClass, DiscriminatorFormula.class, context);
        if (!inheritanceState.hasParents()) {
            if (inheritanceState.hasSiblings()) {
                final String path = StringHelper.qualify(holder.getPath(), "{discriminator}");
                String columnPrefix;
                Column[] overrides;
                if (holder.isWithinElementCollection()) {
                    columnPrefix = StringHelper.unqualify(parentHolder.getPath());
                    overrides = parentHolder.getOverriddenColumn(path);
                }
                else {
                    columnPrefix = propertyData.getPropertyName();
                    overrides = holder.getOverriddenColumn(path);
                }
                return AnnotatedDiscriminatorColumn.buildDiscriminatorColumn(discriminatorColumn, discriminatorFormula, (overrides == null) ? null : overrides[0], columnPrefix + "_DTYPE", context);
            }
        }
        else {
            if (discriminatorColumn != null) {
                throw new AnnotationException(String.format("Embeddable class '%s' is annotated '@DiscriminatorColumn' but it is not the root of the inheritance hierarchy", annotatedClass.getName()));
            }
            if (discriminatorFormula != null) {
                throw new AnnotationException(String.format("Embeddable class '%s' is annotated '@DiscriminatorFormula' but it is not the root of the inheritance hierarchy", annotatedClass.getName()));
            }
        }
        return null;
    }
    
    private static void bindDiscriminatorColumnToComponent(final Component component, final AnnotatedDiscriminatorColumn discriminatorColumn, final PropertyHolder holder, final MetadataBuildingContext context) {
        assert component.getDiscriminator() == null;
        EmbeddableBinder.LOG.tracev("Setting discriminator for embeddable {0}", component.getComponentClassName());
        final AnnotatedColumns columns = new AnnotatedColumns();
        columns.setPropertyHolder(holder);
        columns.setBuildingContext(context);
        discriminatorColumn.setParent(columns);
        final BasicValue discriminatorColumnBinding = new BasicValue(context, component.getTable());
        discriminatorColumnBinding.setAggregateColumn(component.getAggregateColumn());
        component.setDiscriminator(discriminatorColumnBinding);
        discriminatorColumn.linkWithValue(discriminatorColumnBinding);
        discriminatorColumnBinding.setTypeName(discriminatorColumn.getDiscriminatorTypeName());
    }
    
    private static void validateInheritanceIsSupported(final PropertyHolder holder, final CompositeUserType<?> compositeUserType) {
        if (holder.isOrWithinEmbeddedId()) {
            throw new AnnotationException(String.format("Embeddable class '%s' defines an inheritance hierarchy and cannot be used in an '@EmbeddedId'", holder.getClassName()));
        }
        if (holder.isInIdClass()) {
            throw new AnnotationException(String.format("Embeddable class '%s' defines an inheritance hierarchy and cannot be used in an '@IdClass'", holder.getClassName()));
        }
        if (compositeUserType != null) {
            throw new AnnotationException(String.format("Embeddable class '%s' defines an inheritance hierarchy and cannot be used with a custom '@CompositeType'", holder.getClassName()));
        }
    }
    
    private static List<PropertyData> collectClassElements(final AccessType propertyAccessor, final MetadataBuildingContext context, final XClass returnedClassOrElement, final XClass annotatedClass, final boolean isIdClass, final Map<String, String> subclassToSuperclass) {
        final List<PropertyData> classElements = new ArrayList<PropertyData>();
        final PropertyContainer container = new PropertyContainer(returnedClassOrElement, annotatedClass, propertyAccessor);
        PropertyBinder.addElementsOfClass(classElements, container, context, 0);
        XClass superClass;
        for (XClass subclass = returnedClassOrElement; isValidSuperclass(superClass = subclass.getSuperclass(), isIdClass); subclass = superClass) {
            final PropertyContainer superContainer = new PropertyContainer(superClass, annotatedClass, propertyAccessor);
            PropertyBinder.addElementsOfClass(classElements, superContainer, context, 0);
            if (subclassToSuperclass != null) {
                subclassToSuperclass.put(subclass.getName(), superClass.getName());
            }
        }
        return classElements;
    }
    
    private static void collectSubclassElements(final AccessType propertyAccessor, final MetadataBuildingContext context, final XClass superclass, final List<PropertyData> classElements, final BasicType<?> discriminatorType, final Map<Object, String> discriminatorValues, final Map<String, String> subclassToSuperclass) {
        for (final XClass subclass : context.getMetadataCollector().getEmbeddableSubclasses(superclass)) {
            final String old = collectDiscriminatorValue(subclass, discriminatorType, discriminatorValues);
            if (old != null) {
                throw new AnnotationException(String.format("Embeddable subclass '%s' defines the same discriminator value as '%s", subclass.getName(), old));
            }
            final String put = subclassToSuperclass.put(subclass.getName().intern(), superclass.getName().intern());
            assert put == null;
            final PropertyContainer superContainer = new PropertyContainer(subclass, superclass, propertyAccessor);
            PropertyBinder.addElementsOfClass(classElements, superContainer, context, 0);
            collectSubclassElements(propertyAccessor, context, subclass, classElements, discriminatorType, discriminatorValues, subclassToSuperclass);
        }
    }
    
    private static String collectDiscriminatorValue(final XClass annotatedClass, final BasicType<?> discriminatorType, final Map<Object, String> discriminatorValues) {
        final String explicitValue = annotatedClass.isAnnotationPresent(DiscriminatorValue.class) ? annotatedClass.getAnnotation(DiscriminatorValue.class).value() : null;
        String discriminatorValue;
        if (StringHelper.isEmpty(explicitValue)) {
            final String name = StringHelper.unqualify(annotatedClass.getName());
            if ("character".equals(discriminatorType.getName())) {
                throw new AnnotationException(String.format("Embeddable '%s' has a discriminator of character type and must specify its '@DiscriminatorValue'", name));
            }
            if ("integer".equals(discriminatorType.getName())) {
                discriminatorValue = String.valueOf(name.hashCode());
            }
            else {
                discriminatorValue = name;
            }
        }
        else {
            discriminatorValue = explicitValue;
        }
        return discriminatorValues.put(discriminatorType.getJavaTypeDescriptor().fromString(discriminatorValue), annotatedClass.getName().intern());
    }
    
    private static boolean isValidSuperclass(final XClass superClass, final boolean isIdClass) {
        return superClass != null && (superClass.isAnnotationPresent(MappedSuperclass.class) || (isIdClass && !superClass.getName().equals(Object.class.getName()) && !superClass.getName().equals("java.lang.Record")));
    }
    
    private static List<PropertyData> collectBaseClassElements(final PropertyData baseInferredData, final AccessType propertyAccessor, final MetadataBuildingContext context, final XClass annotatedClass) {
        if (baseInferredData != null) {
            final List<PropertyData> baseClassElements = new ArrayList<PropertyData>();
            for (XClass baseReturnedClassOrElement = baseInferredData.getClassOrElement(); !Object.class.getName().equals(baseReturnedClassOrElement.getName()); baseReturnedClassOrElement = baseReturnedClassOrElement.getSuperclass()) {
                final PropertyContainer container = new PropertyContainer(baseReturnedClassOrElement, annotatedClass, propertyAccessor);
                PropertyBinder.addElementsOfClass(baseClassElements, container, context, 0);
            }
            return baseClassElements;
        }
        return null;
    }
    
    private static void processCompositeUserType(final Component component, final CompositeUserType<?> compositeUserType) {
        component.sortProperties();
        final List<String> sortedPropertyNames = new ArrayList<String>(component.getPropertySpan());
        final List<Type> sortedPropertyTypes = new ArrayList<Type>(component.getPropertySpan());
        final PropertyAccessStrategy strategy = new PropertyAccessStrategyCompositeUserTypeImpl(compositeUserType, sortedPropertyNames, sortedPropertyTypes);
        for (final Property property : component.getProperties()) {
            sortedPropertyNames.add(property.getName());
            sortedPropertyTypes.add(PropertyAccessStrategyMixedImpl.INSTANCE.buildPropertyAccess(compositeUserType.embeddable(), property.getName(), false).getGetter().getReturnType());
            property.setPropertyAccessStrategy(strategy);
        }
    }
    
    private static boolean hasAnnotationsOnIdClass(final XClass idClass) {
        for (final XProperty property : idClass.getDeclaredProperties("field")) {
            if (hasTriggeringAnnotation(property)) {
                return true;
            }
        }
        for (final XMethod method : idClass.getDeclaredMethods()) {
            if (hasTriggeringAnnotation(method)) {
                return true;
            }
        }
        return false;
    }
    
    private static boolean hasTriggeringAnnotation(final XAnnotatedElement property) {
        return property.isAnnotationPresent(Column.class) || property.isAnnotationPresent(OneToMany.class) || property.isAnnotationPresent(ManyToOne.class) || property.isAnnotationPresent(Id.class) || property.isAnnotationPresent(GeneratedValue.class) || property.isAnnotationPresent(OneToOne.class) || property.isAnnotationPresent(ManyToMany.class);
    }
    
    private static void processIdClassElements(final PropertyHolder propertyHolder, final PropertyData baseInferredData, final List<PropertyData> classElements, final List<PropertyData> baseClassElements) {
        final Map<String, PropertyData> baseClassElementsByName = new HashMap<String, PropertyData>();
        for (final PropertyData element : baseClassElements) {
            baseClassElementsByName.put(element.getPropertyName(), element);
        }
        for (int i = 0; i < classElements.size(); ++i) {
            final PropertyData idClassPropertyData = classElements.get(i);
            final PropertyData entityPropertyData = baseClassElementsByName.get(idClassPropertyData.getPropertyName());
            if (propertyHolder.isInIdClass()) {
                if (entityPropertyData == null) {
                    throw new AnnotationException("Property '" + BinderHelper.getPath(propertyHolder, idClassPropertyData) + "' belongs to an '@IdClass' but has no matching property in entity class '" + baseInferredData.getPropertyClass().getName() + "' (every property of the '@IdClass' must have a corresponding persistent property in the '@Entity' class)");
                }
                if (BinderHelper.hasToOneAnnotation(entityPropertyData.getProperty()) && !entityPropertyData.getClassOrElement().equals(idClassPropertyData.getClassOrElement())) {
                    continue;
                }
            }
            classElements.set(i, entityPropertyData);
        }
    }
    
    static Component createEmbeddable(final PropertyHolder propertyHolder, final PropertyData inferredData, final boolean isComponentEmbedded, final boolean isIdentifierMapper, final Class<? extends EmbeddableInstantiator> customInstantiatorImpl, final MetadataBuildingContext context) {
        final Component component = new Component(context, propertyHolder.getPersistentClass());
        component.setEmbedded(isComponentEmbedded);
        component.setTable(propertyHolder.getTable());
        XClass embeddableClass;
        if (isIdentifierMapper || (isComponentEmbedded && inferredData.getPropertyName() == null)) {
            component.setComponentClassName(component.getOwner().getClassName());
            embeddableClass = inferredData.getClassOrElement();
        }
        else {
            embeddableClass = inferredData.getClassOrPluralElement();
            component.setComponentClassName(embeddableClass.getName());
        }
        component.setCustomInstantiator(customInstantiatorImpl);
        final Constructor<?> constructor = resolveInstantiator(embeddableClass, context);
        if (constructor != null) {
            component.setInstantiator(constructor, constructor.getAnnotation(Instantiator.class).value());
        }
        if (propertyHolder.isComponent()) {
            final ComponentPropertyHolder componentPropertyHolder = (ComponentPropertyHolder)propertyHolder;
            component.setParentAggregateColumn(componentPropertyHolder.getAggregateColumn());
        }
        return component;
    }
    
    private static Constructor<?> resolveInstantiator(final XClass embeddableClass, final MetadataBuildingContext buildingContext) {
        if (embeddableClass != null) {
            final Constructor<?>[] declaredConstructors = buildingContext.getBootstrapContext().getReflectionManager().toClass(embeddableClass).getDeclaredConstructors();
            Constructor<?> constructor = null;
            for (final Constructor<?> declaredConstructor : declaredConstructors) {
                if (declaredConstructor.isAnnotationPresent(Instantiator.class)) {
                    if (constructor != null) {
                        throw new AnnotationException("Multiple constructors of '" + embeddableClass.getName() + "' are annotated '@Instantiator' but only one constructor can be the canonical constructor");
                    }
                    constructor = declaredConstructor;
                }
            }
            return constructor;
        }
        return null;
    }
    
    public static Class<? extends EmbeddableInstantiator> determineCustomInstantiator(final XProperty property, final XClass returnedClass, final MetadataBuildingContext context) {
        if (property.isAnnotationPresent(EmbeddedId.class)) {
            return null;
        }
        final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiator propertyAnnotation = property.getAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiator.class);
        if (propertyAnnotation != null) {
            return propertyAnnotation.value();
        }
        final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiator classAnnotation = returnedClass.getAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.EmbeddableInstantiator.class);
        if (classAnnotation != null) {
            return classAnnotation.value();
        }
        final Class<?> embeddableClass = context.getBootstrapContext().getReflectionManager().toClass(returnedClass);
        if (embeddableClass != null) {
            return context.getMetadataCollector().findRegisteredEmbeddableInstantiator(embeddableClass);
        }
        return null;
    }
    
    static {
        LOG = CoreLogging.messageLogger(EmbeddableBinder.class);
    }
}
