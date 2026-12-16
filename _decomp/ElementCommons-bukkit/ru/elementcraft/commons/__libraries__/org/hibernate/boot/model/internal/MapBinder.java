// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Formula;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.DependantBasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyJoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyJoinColumns;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.MapKeyCompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ConstraintMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.InheritanceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeOverrides;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeOverride;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;

public class MapBinder extends CollectionBinder
{
    public MapBinder(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final boolean sorted, final MetadataBuildingContext buildingContext) {
        super(customTypeBeanResolver, sorted, buildingContext);
    }
    
    @Override
    public boolean isMap() {
        return true;
    }
    
    private Map getMap() {
        return (Map)this.collection;
    }
    
    @Override
    protected Collection createCollection(final PersistentClass owner) {
        return new Map(this.getCustomTypeBeanResolver(), owner, this.getBuildingContext());
    }
    
    @Override
    SecondPass getSecondPass() {
        return new CollectionSecondPass(this.collection) {
            @Override
            public void secondPass(final java.util.Map<String, PersistentClass> persistentClasses) throws MappingException {
                MapBinder.this.bindStarToManySecondPass(persistentClasses);
                MapBinder.this.bindKeyFromAssociationTable(MapBinder.this.getElementType(), persistentClasses, MapBinder.this.hasMapKeyProperty, MapBinder.this.mapKeyPropertyName, MapBinder.this.property, MapBinder.this.isEmbedded, MapBinder.this.mapKeyColumns, MapBinder.this.mapKeyManyToManyColumns);
                MapBinder.this.makeOneToManyMapKeyColumnNullableIfNotInProperty(MapBinder.this.property);
            }
        };
    }
    
    @Override
    protected boolean mappingDefinedAttributeOverrideOnElement(final XProperty property) {
        if (property.isAnnotationPresent(AttributeOverride.class)) {
            return this.namedMapValue(property.getAnnotation(AttributeOverride.class));
        }
        if (property.isAnnotationPresent(AttributeOverrides.class)) {
            final AttributeOverrides annotations = property.getAnnotation(AttributeOverrides.class);
            for (final AttributeOverride attributeOverride : annotations.value()) {
                if (this.namedMapValue(attributeOverride)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean namedMapValue(final AttributeOverride annotation) {
        return annotation.name().startsWith("value.");
    }
    
    private void makeOneToManyMapKeyColumnNullableIfNotInProperty(final XProperty property) {
        final Map map = (Map)this.collection;
        if (map.isOneToMany() && property.isAnnotationPresent(MapKeyColumn.class)) {
            final Value indexValue = map.getIndex();
            if (indexValue.getColumnSpan() != 1) {
                throw new AssertionFailure("Map key mapped by @MapKeyColumn does not have 1 column");
            }
            final Selectable selectable = indexValue.getSelectables().get(0);
            if (selectable.isFormula()) {
                throw new AssertionFailure("Map key mapped by @MapKeyColumn is a Formula");
            }
            final Column column = (Column)selectable;
            if (!column.isNullable()) {
                final PersistentClass persistentClass = ((OneToMany)map.getElement()).getAssociatedClass();
                if (!this.propertiesContainColumn(persistentClass.getUnjoinedProperties(), column)) {
                    column.setNullable(true);
                }
            }
        }
    }
    
    private boolean propertiesContainColumn(final List<Property> properties, final Column column) {
        for (final Property property : properties) {
            for (final Selectable selectable : property.getSelectables()) {
                if (column.equals(selectable)) {
                    final Column iteratedColumn = (Column)selectable;
                    if (column.getValue().getTable().equals(iteratedColumn.getValue().getTable())) {
                        return true;
                    }
                    continue;
                }
            }
        }
        return false;
    }
    
    private void bindKeyFromAssociationTable(final XClass elementType, final java.util.Map<String, PersistentClass> persistentClasses, final boolean hasMapKeyProperty, final String mapKeyPropertyName, final XProperty property, final boolean isEmbedded, final AnnotatedColumns mapKeyColumns, final AnnotatedJoinColumns mapKeyManyToManyColumns) {
        if (hasMapKeyProperty) {
            this.handleMapKeyProperty(elementType, persistentClasses, mapKeyPropertyName);
        }
        else {
            this.handleMapKey(persistentClasses, property, isEmbedded, mapKeyColumns, mapKeyManyToManyColumns);
        }
    }
    
    private void handleMapKey(final java.util.Map<String, PersistentClass> persistentClasses, final XProperty property, final boolean isEmbedded, final AnnotatedColumns mapKeyColumns, final AnnotatedJoinColumns mapKeyManyToManyColumns) {
        final String mapKeyType = getKeyType(property);
        final PersistentClass collectionEntity = persistentClasses.get(mapKeyType);
        final boolean isKeyedByEntities = collectionEntity != null;
        if (isKeyedByEntities) {
            final ManyToOne element = this.handleCollectionKeyedByEntities(mapKeyType);
            this.handleForeignKey(property, element);
            this.bindManyToManyInverseForeignKey(collectionEntity, mapKeyManyToManyColumns, element, false);
        }
        else {
            final XClass keyClass = this.mapKeyClass(mapKeyType);
            this.handleMapKey(property, mapKeyColumns, mapKeyType, keyClass, this.annotatedMapKeyType(property, isEmbedded, mapKeyType, keyClass), this.buildCollectionPropertyHolder(property, keyClass), CollectionBinder.accessType(property, this.collection.getOwner()));
        }
        if (!this.collection.isOneToMany()) {
            for (final AnnotatedJoinColumn column : mapKeyManyToManyColumns.getJoinColumns()) {
                column.forceNotNull();
            }
        }
    }
    
    private AnnotatedClassType annotatedMapKeyType(final XProperty property, final boolean isEmbedded, final String mapKeyType, final XClass keyClass) {
        if (BinderHelper.isPrimitive(mapKeyType)) {
            return AnnotatedClassType.NONE;
        }
        return (isEmbedded || this.mappingDefinedAttributeOverrideOnMapKey(property)) ? AnnotatedClassType.EMBEDDABLE : this.buildingContext.getMetadataCollector().getClassType(keyClass);
    }
    
    private XClass mapKeyClass(final String mapKeyType) {
        if (BinderHelper.isPrimitive(mapKeyType)) {
            return null;
        }
        final BootstrapContext bootstrapContext = this.buildingContext.getBootstrapContext();
        final Class<Object> mapKeyClass = bootstrapContext.getClassLoaderAccess().classForName(mapKeyType);
        return bootstrapContext.getReflectionManager().toXClass(mapKeyClass);
    }
    
    private static String getKeyType(final XProperty property) {
        final Class<?> target = property.isAnnotationPresent(MapKeyClass.class) ? property.getAnnotation(MapKeyClass.class).value() : Void.TYPE;
        return Void.TYPE.equals(target) ? property.getMapKey().getName() : target.getName();
    }
    
    private void handleMapKeyProperty(final XClass elementType, final java.util.Map<String, PersistentClass> persistentClasses, final String mapKeyPropertyName) {
        final PersistentClass associatedClass = persistentClasses.get(elementType.getName());
        if (associatedClass == null) {
            throw new AnnotationException("Association '" + this.safeCollectionRole() + "'" + CollectionBinder.targetEntityMessage(elementType));
        }
        final Property mapProperty = BinderHelper.findPropertyByName(associatedClass, mapKeyPropertyName);
        if (mapProperty == null) {
            throw new AnnotationException("Map key property '" + mapKeyPropertyName + "' not found in target entity '" + associatedClass.getEntityName());
        }
        final InheritanceState inheritanceState = this.inheritanceStatePerClass.get(elementType);
        final PersistentClass targetEntity = (InheritanceType.JOINED == inheritanceState.getType()) ? mapProperty.getPersistentClass() : associatedClass;
        final Value indexValue = this.createFormulatedValue(mapProperty.getValue(), this.collection, associatedClass, targetEntity);
        this.getMap().setIndex(indexValue);
        this.getMap().setMapKeyPropertyName(mapKeyPropertyName);
    }
    
    private CollectionPropertyHolder buildCollectionPropertyHolder(final XProperty property, final XClass keyClass) {
        final CollectionPropertyHolder holder = PropertyHolderBuilder.buildPropertyHolder(this.collection, StringHelper.qualify(this.collection.getRole(), "mapkey"), keyClass, property, this.propertyHolder, this.buildingContext);
        this.propertyHolder.startingProperty(property);
        holder.prepare(property, !(this.collection.getKey().getType() instanceof BasicType));
        return holder;
    }
    
    private void handleForeignKey(final XProperty property, final ManyToOne element) {
        final ForeignKey foreignKey = this.getMapKeyForeignKey(property);
        if (foreignKey != null) {
            final ConstraintMode constraintMode = foreignKey.value();
            if (constraintMode == ConstraintMode.NO_CONSTRAINT || (constraintMode == ConstraintMode.PROVIDER_DEFAULT && this.getBuildingContext().getBuildingOptions().isNoConstraintByDefault())) {
                element.disableForeignKey();
            }
            else {
                element.setForeignKeyName(StringHelper.nullIfEmpty(foreignKey.name()));
                element.setForeignKeyDefinition(StringHelper.nullIfEmpty(foreignKey.foreignKeyDefinition()));
            }
        }
    }
    
    private ManyToOne handleCollectionKeyedByEntities(final String mapKeyType) {
        final ManyToOne element = new ManyToOne(this.buildingContext, this.collection.getCollectionTable());
        this.getMap().setIndex(element);
        element.setReferencedEntityName(mapKeyType);
        element.setFetchMode(FetchMode.JOIN);
        element.setLazy(false);
        return element;
    }
    
    private void handleMapKey(final XProperty property, final AnnotatedColumns mapKeyColumns, final String mapKeyType, final XClass keyClass, final AnnotatedClassType classType, final CollectionPropertyHolder holder, final AccessType accessType) {
        final Class<? extends CompositeUserType<?>> compositeUserType = resolveCompositeUserType(property, keyClass, this.buildingContext);
        if (classType == AnnotatedClassType.EMBEDDABLE || compositeUserType != null) {
            this.handleCompositeMapKey(keyClass, holder, accessType, compositeUserType);
        }
        else {
            this.handleMapKey(property, mapKeyColumns, mapKeyType, keyClass, holder, accessType);
        }
    }
    
    private void handleMapKey(final XProperty property, final AnnotatedColumns mapKeyColumns, final String mapKeyType, final XClass keyClass, final CollectionPropertyHolder holder, final AccessType accessType) {
        final BasicValueBinder elementBinder = new BasicValueBinder(BasicValueBinder.Kind.MAP_KEY, this.buildingContext);
        elementBinder.setReturnedClassName(mapKeyType);
        final AnnotatedColumns keyColumns = CollectionBinder.createElementColumnsIfNecessary(this.collection, mapKeyColumns, "id", 255L, this.buildingContext);
        elementBinder.setColumns(keyColumns);
        elementBinder.setType(property, keyClass, this.collection.getOwnerEntityName(), holder.mapKeyAttributeConverterDescriptor(property, keyClass));
        elementBinder.setPersistentClassName(this.propertyHolder.getEntityName());
        elementBinder.setAccessType(accessType);
        this.getMap().setIndex(elementBinder.make());
    }
    
    private void handleCompositeMapKey(final XClass keyClass, final CollectionPropertyHolder holder, final AccessType accessType, final Class<? extends CompositeUserType<?>> compositeUserType) {
        this.getMap().setIndex(EmbeddableBinder.fillEmbeddable(holder, this.propertyPreloadedData(keyClass), accessType, true, new EntityBinder(), false, false, true, null, compositeUserType, null, this.buildingContext, this.inheritanceStatePerClass));
    }
    
    private PropertyPreloadedData propertyPreloadedData(final XClass keyClass) {
        return this.isHibernateExtensionMapping() ? new PropertyPreloadedData(AccessType.PROPERTY, "index", keyClass) : new PropertyPreloadedData(AccessType.PROPERTY, "key", keyClass);
    }
    
    private static Class<? extends CompositeUserType<?>> resolveCompositeUserType(final XProperty property, final XClass returnedClass, final MetadataBuildingContext context) {
        final MapKeyCompositeType compositeType = property.getAnnotation(MapKeyCompositeType.class);
        if (compositeType != null) {
            return compositeType.value();
        }
        if (returnedClass != null) {
            final Class<?> embeddableClass = context.getBootstrapContext().getReflectionManager().toClass(returnedClass);
            if (embeddableClass != null) {
                return context.getMetadataCollector().findRegisteredCompositeUserType(embeddableClass);
            }
        }
        return null;
    }
    
    private ForeignKey getMapKeyForeignKey(final XProperty property) {
        final MapKeyJoinColumns mapKeyJoinColumns = property.getAnnotation(MapKeyJoinColumns.class);
        final MapKeyJoinColumn mapKeyJoinColumn = property.getAnnotation(MapKeyJoinColumn.class);
        if (mapKeyJoinColumns != null) {
            return mapKeyJoinColumns.foreignKey();
        }
        if (mapKeyJoinColumn != null) {
            return mapKeyJoinColumn.foreignKey();
        }
        return null;
    }
    
    private boolean mappingDefinedAttributeOverrideOnMapKey(final XProperty property) {
        if (property.isAnnotationPresent(AttributeOverride.class)) {
            return this.namedMapKey(property.getAnnotation(AttributeOverride.class));
        }
        if (property.isAnnotationPresent(AttributeOverrides.class)) {
            final AttributeOverrides annotations = property.getAnnotation(AttributeOverrides.class);
            for (final AttributeOverride attributeOverride : annotations.value()) {
                if (this.namedMapKey(attributeOverride)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean namedMapKey(final AttributeOverride annotation) {
        return annotation.name().startsWith("key.");
    }
    
    private Value createFormulatedValue(final Value value, final Collection collection, final PersistentClass associatedClass, final PersistentClass targetPropertyPersistentClass) {
        if (value instanceof Component) {
            return this.createIndexComponent(collection, associatedClass, (Component)value);
        }
        final Table mapKeyTable = associatedClass.equals(targetPropertyPersistentClass) ? associatedClass.getTable() : targetPropertyPersistentClass.getTable();
        if (value instanceof BasicValue) {
            return this.createDependantBasicValue(mapKeyTable, (BasicValue)value);
        }
        if (value instanceof SimpleValue) {
            return this.createTargetValue(mapKeyTable, (SimpleValue)value);
        }
        throw new AssertionFailure("Unknown type encountered for map key: " + value.getClass());
    }
    
    private SimpleValue createTargetValue(final Table mapKeyTable, final SimpleValue sourceValue) {
        SimpleValue targetValue;
        if (sourceValue instanceof ManyToOne) {
            final ManyToOne sourceManyToOne = (ManyToOne)sourceValue;
            final ManyToOne targetManyToOne = new ManyToOne(this.getBuildingContext(), mapKeyTable);
            targetManyToOne.setFetchMode(FetchMode.DEFAULT);
            targetManyToOne.setLazy(true);
            targetManyToOne.setReferencedEntityName(sourceManyToOne.getReferencedEntityName());
            targetValue = targetManyToOne;
        }
        else {
            targetValue = new BasicValue(this.getBuildingContext(), mapKeyTable);
            targetValue.copyTypeFrom(sourceValue);
        }
        for (final Selectable selectable : sourceValue.getSelectables()) {
            addSelectable(targetValue, selectable);
        }
        return targetValue;
    }
    
    private DependantBasicValue createDependantBasicValue(final Table mapKeyTable, final BasicValue sourceValue) {
        final DependantBasicValue dependantBasicValue = new DependantBasicValue(this.getBuildingContext(), mapKeyTable, sourceValue, false, false);
        addSelectable(dependantBasicValue, sourceValue.getColumn());
        return dependantBasicValue;
    }
    
    private static void addSelectable(final SimpleValue targetValue, final Selectable selectable) {
        if (selectable instanceof Column) {
            targetValue.addColumn(((Column)selectable).clone(), false, false);
        }
        else {
            if (!(selectable instanceof Formula)) {
                throw new AssertionFailure("Unknown element in column iterator: " + selectable.getClass());
            }
            targetValue.addFormula(new Formula(((Formula)selectable).getFormula()));
        }
    }
    
    private Component createIndexComponent(final Collection collection, final PersistentClass associatedClass, final Component component) {
        final Component indexComponent = new Component(this.getBuildingContext(), collection);
        indexComponent.setComponentClassName(component.getComponentClassName());
        for (final Property property : component.getProperties()) {
            final Property newProperty = new Property();
            newProperty.setCascade(property.getCascade());
            newProperty.setValueGeneratorCreator(property.getValueGeneratorCreator());
            newProperty.setInsertable(false);
            newProperty.setUpdateable(false);
            newProperty.setMetaAttributes(property.getMetaAttributes());
            newProperty.setName(property.getName());
            newProperty.setNaturalIdentifier(false);
            newProperty.setOptional(false);
            newProperty.setPersistentClass(property.getPersistentClass());
            newProperty.setPropertyAccessorName(property.getPropertyAccessorName());
            newProperty.setSelectable(property.isSelectable());
            newProperty.setValue(this.createFormulatedValue(property.getValue(), collection, associatedClass, associatedClass));
            indexComponent.addProperty(newProperty);
        }
        return indexComponent;
    }
}
