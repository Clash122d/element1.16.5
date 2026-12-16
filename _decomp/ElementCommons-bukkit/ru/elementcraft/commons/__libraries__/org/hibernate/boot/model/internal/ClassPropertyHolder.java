// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IndexedCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Converts;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Convert;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embeddable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;

public class ClassPropertyHolder extends AbstractPropertyHolder
{
    private final PersistentClass persistentClass;
    private Map<String, Join> joins;
    private transient Map<String, Join> joinsPerRealTableName;
    private EntityBinder entityBinder;
    private final Map<XClass, InheritanceState> inheritanceStatePerClass;
    private final Map<String, AttributeConversionInfo> attributeConversionInfoMap;
    
    public ClassPropertyHolder(final PersistentClass persistentClass, final XClass entityXClass, final Map<String, Join> joins, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass) {
        super(persistentClass.getEntityName(), null, entityXClass, context);
        this.persistentClass = persistentClass;
        this.joins = joins;
        this.inheritanceStatePerClass = inheritanceStatePerClass;
        this.attributeConversionInfoMap = this.buildAttributeConversionInfoMap(entityXClass);
    }
    
    public ClassPropertyHolder(final PersistentClass persistentClass, final XClass entityXClass, final EntityBinder entityBinder, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass) {
        this(persistentClass, entityXClass, entityBinder.getSecondaryTables(), context, inheritanceStatePerClass);
        this.entityBinder = entityBinder;
    }
    
    @Override
    protected String normalizeCompositePath(final String attributeName) {
        return attributeName;
    }
    
    @Override
    protected String normalizeCompositePathForLogging(final String attributeName) {
        return this.getEntityName() + "." + attributeName;
    }
    
    protected Map<String, AttributeConversionInfo> buildAttributeConversionInfoMap(final XClass entityXClass) {
        final HashMap<String, AttributeConversionInfo> map = new HashMap<String, AttributeConversionInfo>();
        this.collectAttributeConversionInfo(map, entityXClass);
        return map;
    }
    
    private void collectAttributeConversionInfo(final Map<String, AttributeConversionInfo> infoMap, final XClass xClass) {
        if (xClass == null) {
            return;
        }
        this.collectAttributeConversionInfo(infoMap, xClass.getSuperclass());
        final boolean canContainConvert = xClass.isAnnotationPresent(Entity.class) || xClass.isAnnotationPresent(MappedSuperclass.class) || xClass.isAnnotationPresent(Embeddable.class);
        if (!canContainConvert) {
            return;
        }
        final Convert convertAnnotation = xClass.getAnnotation(Convert.class);
        if (convertAnnotation != null) {
            final AttributeConversionInfo info = new AttributeConversionInfo(convertAnnotation, xClass);
            if (StringHelper.isEmpty(info.getAttributeName())) {
                throw new IllegalStateException("@Convert placed on @Entity/@MappedSuperclass must define attributeName");
            }
            infoMap.put(info.getAttributeName(), info);
        }
        final Converts convertsAnnotation = xClass.getAnnotation(Converts.class);
        if (convertsAnnotation != null) {
            for (final Convert convertAnnotation2 : convertsAnnotation.value()) {
                final AttributeConversionInfo info2 = new AttributeConversionInfo(convertAnnotation2, xClass);
                if (StringHelper.isEmpty(info2.getAttributeName())) {
                    throw new IllegalStateException("@Converts placed on @Entity/@MappedSuperclass must define attributeName");
                }
                infoMap.put(info2.getAttributeName(), info2);
            }
        }
    }
    
    @Override
    public void startingProperty(final XProperty property) {
        if (property == null) {
            return;
        }
        final String propertyName = property.getName();
        if (this.attributeConversionInfoMap.containsKey(propertyName)) {
            return;
        }
        final Convert convertAnnotation = property.getAnnotation(Convert.class);
        if (convertAnnotation != null) {
            final AttributeConversionInfo info = new AttributeConversionInfo(convertAnnotation, property);
            if (StringHelper.isEmpty(info.getAttributeName())) {
                this.attributeConversionInfoMap.put(propertyName, info);
            }
            else {
                this.attributeConversionInfoMap.put(propertyName + "." + info.getAttributeName(), info);
            }
        }
        final Converts convertsAnnotation = property.getAnnotation(Converts.class);
        if (convertsAnnotation != null) {
            final Convert[] value = convertsAnnotation.value();
            for (int length = value.length, i = 0; i < length; ++i) {
                final Convert convertAnnotation2 = value[i];
                final AttributeConversionInfo info2 = new AttributeConversionInfo(convertAnnotation2, property);
                if (StringHelper.isEmpty(info2.getAttributeName())) {
                    this.attributeConversionInfoMap.put(propertyName, info2);
                }
                else {
                    this.attributeConversionInfoMap.put(propertyName + "." + info2.getAttributeName(), info2);
                }
            }
        }
    }
    
    @Override
    protected AttributeConversionInfo locateAttributeConversionInfo(final XProperty property) {
        return this.locateAttributeConversionInfo(property.getName());
    }
    
    @Override
    protected AttributeConversionInfo locateAttributeConversionInfo(final String path) {
        return this.attributeConversionInfoMap.get(path);
    }
    
    @Override
    public String getEntityName() {
        return this.persistentClass.getEntityName();
    }
    
    @Override
    public void addProperty(final Property prop, final AnnotatedColumns columns, final XClass declaringClass) {
        if (columns != null) {
            if (columns.isSecondary()) {
                this.addPropertyToJoin(prop, declaringClass, columns.getJoin());
            }
            else {
                this.addProperty(prop, declaringClass);
            }
        }
        else {
            this.addProperty(prop, declaringClass);
        }
    }
    
    @Override
    public void addProperty(final Property prop, final XClass declaringClass) {
        if (prop.getValue() instanceof Component) {
            final String tableName = prop.getValue().getTable().getName();
            if (this.getJoinsPerRealTableName().containsKey(tableName)) {
                final Join join = this.getJoinsPerRealTableName().get(tableName);
                this.addPropertyToJoin(prop, declaringClass, join);
            }
            else {
                this.addPropertyToPersistentClass(prop, declaringClass);
            }
        }
        else {
            this.addPropertyToPersistentClass(prop, declaringClass);
        }
    }
    
    @Override
    public Join addJoin(final JoinTable joinTableAnn, final boolean noDelayInPkColumnCreation) {
        final Join join = this.entityBinder.addJoin(joinTableAnn, this, noDelayInPkColumnCreation);
        this.joins = this.entityBinder.getSecondaryTables();
        return join;
    }
    
    @Override
    public Join addJoin(final JoinTable joinTable, final Table table, final boolean noDelayInPkColumnCreation) {
        final Join join = this.entityBinder.createJoin(this, noDelayInPkColumnCreation, false, joinTable.joinColumns(), table.getQualifiedTableName(), table);
        this.joins = this.entityBinder.getSecondaryTables();
        return join;
    }
    
    public static void handleGenericComponentProperty(final Property property, final MetadataBuildingContext context) {
        final Value value = property.getValue();
        if (value instanceof Component) {
            final Component component = (Component)value;
            if (component.isGeneric() && context.getMetadataCollector().getGenericComponent(component.getComponentClass()) == null) {
                final Component copy = component.copy();
                copy.setGeneric(false);
                copy.getProperties().clear();
                for (final Property prop2 : component.getProperties()) {
                    final Property prop = prop2;
                    final Class<?> componentClass = component.getComponentClass();
                    final boolean allowCollections = true;
                    final Component obj = copy;
                    Objects.requireNonNull(obj);
                    prepareActualProperty(prop2, componentClass, allowCollections, context, obj::addProperty);
                }
                context.getMetadataCollector().registerGenericComponent(copy);
            }
        }
    }
    
    private void addPropertyToPersistentClass(final Property property, final XClass declaringClass) {
        handleGenericComponentProperty(property, this.getContext());
        if (declaringClass != null) {
            final InheritanceState inheritanceState = this.inheritanceStatePerClass.get(declaringClass);
            if (inheritanceState == null) {
                throw new AssertionFailure("Declaring class is not found in the inheritance state hierarchy: " + declaringClass);
            }
            if (inheritanceState.isEmbeddableSuperclass()) {
                this.persistentClass.addMappedSuperclassProperty(property);
                addPropertyToMappedSuperclass(property, declaringClass, this.getContext());
            }
            else {
                this.persistentClass.addProperty(property);
            }
        }
        else {
            this.persistentClass.addProperty(property);
        }
    }
    
    static void addPropertyToMappedSuperclass(final Property prop, final XClass declaringClass, final MetadataBuildingContext context) {
        final Class<?> type = context.getBootstrapContext().getReflectionManager().toClass(declaringClass);
        final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass superclass = context.getMetadataCollector().getMappedSuperclass(type);
        final Class<?> type2 = type;
        final boolean allowCollections = true;
        final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass obj = superclass;
        Objects.requireNonNull(obj);
        prepareActualProperty(prop, type2, allowCollections, context, obj::addDeclaredProperty);
    }
    
    static void prepareActualProperty(final Property prop, final Class<?> type, final boolean allowCollections, final MetadataBuildingContext context, final Consumer<Property> propertyConsumer) {
        if (type.getTypeParameters().length == 0) {
            propertyConsumer.accept(prop);
        }
        else {
            final XClass actualDeclaringClass = context.getBootstrapContext().getReflectionManager().toXClass(type);
            for (XProperty declaredProperty : getDeclaredProperties(actualDeclaringClass, prop.getPropertyAccessorName())) {
                if (prop.getName().equals(declaredProperty.getName())) {
                    final PropertyData inferredData = new PropertyInferredData(actualDeclaringClass, declaredProperty, null, context.getBootstrapContext().getReflectionManager());
                    if (declaredProperty.isTypeResolved()) {
                        propertyConsumer.accept(prop);
                        return;
                    }
                    final Property actualProperty = prop.copy();
                    actualProperty.setGeneric(true);
                    actualProperty.setReturnedClassName(inferredData.getTypeName());
                    final Value value = actualProperty.getValue().copy();
                    if (value instanceof Collection) {
                        if (!allowCollections) {
                            throw new AssertionFailure("Collections are not allowed as identifier properties");
                        }
                        final Collection collection = (Collection)value;
                        collection.setRole(type.getName() + "." + prop.getName());
                        final Value originalValue = prop.getValue();
                        context.getMetadataCollector().addSecondPass(new SecondPass() {
                            @Override
                            public void doSecondPass(final Map persistentClasses) throws MappingException {
                                final Collection initializedCollection = (Collection)originalValue;
                                final Value element = initializedCollection.getElement().copy();
                                ClassPropertyHolder.setTypeName(element, inferredData.getProperty().getElementClass().getName());
                                if (initializedCollection instanceof IndexedCollection) {
                                    final Value index = ((IndexedCollection)initializedCollection).getIndex().copy();
                                    if (inferredData.getProperty().getMapKey() != null) {
                                        ClassPropertyHolder.setTypeName(index, inferredData.getProperty().getMapKey().getName());
                                    }
                                    ((IndexedCollection)collection).setIndex(index);
                                }
                                collection.setElement(element);
                            }
                        });
                    }
                    else {
                        setTypeName(value, inferredData.getTypeName());
                    }
                    if (value instanceof Component) {
                        final Component component = (Component)value;
                        final Class<?> componentClass = component.getComponentClass();
                        if (component.isGeneric()) {
                            actualProperty.setValue(context.getMetadataCollector().getGenericComponent(componentClass));
                        }
                        else if (componentClass == Object.class) {
                            component.clearProperties();
                        }
                        else {
                            final Iterator<Property> propertyIterator = component.getPropertyIterator();
                            while (propertyIterator.hasNext()) {
                                try {
                                    propertyIterator.next().getGetter(componentClass);
                                }
                                catch (final PropertyNotFoundException e) {
                                    propertyIterator.remove();
                                }
                            }
                        }
                    }
                    actualProperty.setValue(value);
                    propertyConsumer.accept(actualProperty);
                    break;
                }
            }
        }
    }
    
    private static List<XProperty> getDeclaredProperties(final XClass declaringClass, final String accessType) {
        final List<XProperty> properties = new ArrayList<XProperty>();
        for (XClass superclass = declaringClass; superclass != null; superclass = superclass.getSuperclass()) {
            properties.addAll(superclass.getDeclaredProperties(accessType));
        }
        return properties;
    }
    
    private static String getTypeName(final Property property) {
        final String typeName = getTypeName(property.getValue());
        return (typeName != null) ? typeName : property.getReturnedClassName();
    }
    
    private static String getTypeName(final Value value) {
        if (!(value instanceof Component)) {
            return ((SimpleValue)value).getTypeName();
        }
        final Component component = (Component)value;
        final String typeName = component.getTypeName();
        if (typeName != null) {
            return typeName;
        }
        return component.getComponentClassName();
    }
    
    private static void setTypeName(final Value value, final String typeName) {
        if (value instanceof ToOne) {
            final ToOne toOne = (ToOne)value;
            toOne.setReferencedEntityName(typeName);
            toOne.setTypeName(typeName);
        }
        else if (value instanceof Component) {
            final Component component = (Component)value;
            if (!component.isGeneric()) {
                component.setComponentClassName(typeName);
            }
            if (component.getTypeName() != null) {
                component.setTypeName(typeName);
            }
        }
        else if (value instanceof SimpleValue) {
            ((SimpleValue)value).setTypeName(typeName);
        }
    }
    
    private void addPropertyToJoin(final Property property, final XClass declaringClass, final Join join) {
        if (declaringClass != null) {
            final InheritanceState inheritanceState = this.inheritanceStatePerClass.get(declaringClass);
            if (inheritanceState == null) {
                throw new AssertionFailure("Declaring class is not found in the inheritance state hierarchy: " + declaringClass);
            }
            if (inheritanceState.isEmbeddableSuperclass()) {
                join.addMappedSuperclassProperty(property);
                addPropertyToMappedSuperclass(property, declaringClass, this.getContext());
            }
            else {
                join.addProperty(property);
            }
        }
        else {
            join.addProperty(property);
        }
    }
    
    private Map<String, Join> getJoinsPerRealTableName() {
        if (this.joinsPerRealTableName == null) {
            this.joinsPerRealTableName = (Map<String, Join>)CollectionHelper.mapOfSize(this.joins.size());
            for (final Join join : this.joins.values()) {
                this.joinsPerRealTableName.put(join.getTable().getName(), join);
            }
        }
        return this.joinsPerRealTableName;
    }
    
    @Override
    public String getClassName() {
        return this.persistentClass.getClassName();
    }
    
    @Override
    public String getEntityOwnerClassName() {
        return this.getClassName();
    }
    
    @Override
    public Table getTable() {
        return this.persistentClass.getTable();
    }
    
    @Override
    public boolean isComponent() {
        return false;
    }
    
    @Override
    public boolean isEntity() {
        return true;
    }
    
    @Override
    public PersistentClass getPersistentClass() {
        return this.persistentClass;
    }
    
    @Override
    public KeyValue getIdentifier() {
        return this.persistentClass.getIdentifier();
    }
    
    @Override
    public boolean isOrWithinEmbeddedId() {
        return false;
    }
    
    @Override
    public boolean isWithinElementCollection() {
        return false;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.getEntityName();
    }
}
