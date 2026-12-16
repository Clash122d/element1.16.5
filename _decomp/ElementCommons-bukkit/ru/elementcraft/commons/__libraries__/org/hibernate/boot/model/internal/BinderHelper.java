// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import java.lang.annotation.Repeatable;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XPackage;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ConstraintMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EmbeddedId;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embeddable;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Cascade;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CascadeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DatabaseVersion;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.DialectOverride;
import java.util.stream.Stream;
import java.util.Arrays;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToOne;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SqlFragmentAlias;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.AnyDiscriminatorValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.AnyDiscriminatorValue;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FractionalSeconds;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Formula;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.BuiltInPropertyAccessStrategies;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import java.util.LinkedHashSet;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SyntheticProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AttributeContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Set;

public class BinderHelper
{
    public static final Set<String> PRIMITIVE_NAMES;
    private static final ClassValue<AnnotationCacheValue> annotationMetaCacheForRepeatableDialectOverride;
    private static final AnnotationCacheValue NOT_REPEATABLE;
    
    private BinderHelper() {
    }
    
    public static boolean isPrimitive(final String elementTypeName) {
        return BinderHelper.PRIMITIVE_NAMES.contains(elementTypeName);
    }
    
    public static void createSyntheticPropertyReference(final AnnotatedJoinColumns joinColumns, final PersistentClass targetEntity, final PersistentClass associatedEntity, final Value value, final String propertyName, final boolean inverse, final MetadataBuildingContext context) {
        if (joinColumns.getReferencedColumnsType(targetEntity) == ForeignKeyType.NON_PRIMARY_KEY_REFERENCE) {
            final AttributeContainer columnOwner = findReferencedColumnOwner(targetEntity, joinColumns.getJoinColumns().get(0), context);
            checkColumnInSameTable(joinColumns, targetEntity, associatedEntity, context, columnOwner);
            final List<Property> properties = findPropertiesByColumns(columnOwner, joinColumns, associatedEntity, context);
            final Property property = referencedProperty(targetEntity, associatedEntity, propertyName, inverse, columnOwner, properties, context);
            registerSyntheticProperty(targetEntity, value, inverse, associatedEntity, propertyName, property.getName(), context);
        }
    }
    
    private static void checkColumnInSameTable(final AnnotatedJoinColumns joinColumns, final PersistentClass targetEntity, final PersistentClass associatedEntity, final MetadataBuildingContext context, final Object columnOwner) {
        if (joinColumns.hasMappedBy()) {
            throw new AssertionFailure("no need to create synthetic properties for unowned collections");
        }
        for (final AnnotatedJoinColumn column : joinColumns.getJoinColumns()) {
            final Object owner = findReferencedColumnOwner(targetEntity, column, context);
            if (owner == null) {
                throw new AnnotationException("A '@JoinColumn' for association " + associationMessage(associatedEntity, joinColumns) + " references a column named '" + column.getReferencedColumn() + "' which is not mapped by the target entity '" + targetEntity.getEntityName());
            }
            if (owner != columnOwner) {
                final AnnotatedJoinColumn firstColumn = joinColumns.getJoinColumns().get(0);
                throw new AnnotationException("The '@JoinColumn's for association " + associationMessage(associatedEntity, joinColumns) + " reference columns of different tables mapped by the target entity '" + targetEntity.getEntityName() + "' ('" + column.getReferencedColumn() + "' belongs to a different table to '" + firstColumn.getReferencedColumn());
            }
        }
    }
    
    private static Property referencedProperty(final PersistentClass ownerEntity, final PersistentClass associatedEntity, final String propertyName, final boolean inverse, final AttributeContainer columnOwner, final List<Property> properties, final MetadataBuildingContext context) {
        if (properties.size() == 1 && ownerEntity == columnOwner && !(properties.get(0).getValue() instanceof ToOne)) {
            return properties.get(0);
        }
        final String syntheticPropertyName = syntheticPropertyName(propertyName, inverse, associatedEntity);
        return makeSyntheticComponentProperty(ownerEntity, columnOwner, context, syntheticPropertyName, properties);
    }
    
    private static void registerSyntheticProperty(final PersistentClass ownerEntity, final Value value, final boolean inverse, final PersistentClass associatedClass, final String propertyName, final String syntheticPropertyName, final MetadataBuildingContext context) {
        if (value instanceof ToOne) {
            ((ToOne)value).setReferencedPropertyName(syntheticPropertyName);
            ((ToOne)value).setReferenceToPrimaryKey(false);
            context.getMetadataCollector().addUniquePropertyReference(ownerEntity.getEntityName(), syntheticPropertyName);
        }
        else {
            if (!(value instanceof Collection)) {
                throw new AssertionFailure("Do a property ref on an unexpected Value type: " + value.getClass().getName());
            }
            ((Collection)value).setReferencedPropertyName(syntheticPropertyName);
            context.getMetadataCollector().addPropertyReference(ownerEntity.getEntityName(), syntheticPropertyName);
        }
        context.getMetadataCollector().addPropertyReferencedAssociation((inverse ? "inverse__" : "") + associatedClass.getEntityName(), propertyName, syntheticPropertyName);
    }
    
    private static String syntheticPropertyName(final String propertyName, final boolean inverse, final PersistentClass associatedClass) {
        final String syntheticPropertyName = ("_" + associatedClass.getEntityName() + "_" + propertyName).replace('.', '_');
        return inverse ? (syntheticPropertyName + "_inverse") : syntheticPropertyName;
    }
    
    private static String associationMessage(final PersistentClass associatedEntity, final AnnotatedJoinColumns joinColumns) {
        if (associatedEntity != null) {
            return "'" + associatedEntity.getEntityName() + "." + joinColumns.getPropertyName();
        }
        if (joinColumns.getPropertyHolder() != null) {
            return "'" + joinColumns.getPropertyHolder().getEntityName() + "." + joinColumns.getPropertyName();
        }
        return "";
    }
    
    private static Property makeSyntheticComponentProperty(final PersistentClass ownerEntity, final AttributeContainer persistentClassOrJoin, final MetadataBuildingContext context, final String syntheticPropertyName, final List<Property> properties) {
        final Component embeddedComponent = (persistentClassOrJoin instanceof PersistentClass) ? new Component(context, (PersistentClass)persistentClassOrJoin) : new Component(context, (Join)persistentClassOrJoin);
        embeddedComponent.setComponentClassName(embeddedComponent.getOwner().getClassName());
        embeddedComponent.setEmbedded(true);
        for (final Property property : properties) {
            embeddedComponent.addProperty(cloneProperty(ownerEntity, context, property));
        }
        embeddedComponent.sortProperties();
        final Property result = new SyntheticProperty();
        result.setName(syntheticPropertyName);
        result.setPersistentClass(ownerEntity);
        result.setUpdateable(false);
        result.setInsertable(false);
        result.setValue(embeddedComponent);
        result.setPropertyAccessorName("embedded");
        if (persistentClassOrJoin instanceof Join) {
            persistentClassOrJoin.addProperty(result);
        }
        else {
            ownerEntity.addProperty(result);
        }
        embeddedComponent.createUniqueKey(context);
        return result;
    }
    
    private static Property cloneProperty(final PersistentClass ownerEntity, final MetadataBuildingContext context, final Property property) {
        if (property.isComposite()) {
            final Component component = (Component)property.getValue();
            final Component copy = new Component(context, component);
            copy.setComponentClassName(component.getComponentClassName());
            copy.setEmbedded(component.isEmbedded());
            for (final Property subproperty : component.getProperties()) {
                copy.addProperty(cloneProperty(ownerEntity, context, subproperty));
            }
            copy.sortProperties();
            final Property result = new SyntheticProperty();
            result.setName(property.getName());
            result.setPersistentClass(ownerEntity);
            result.setUpdateable(false);
            result.setInsertable(false);
            result.setValue(copy);
            result.setPropertyAccessorName(property.getPropertyAccessorName());
            return result;
        }
        final Property clone = shallowCopy(property);
        clone.setInsertable(false);
        clone.setUpdateable(false);
        clone.setNaturalIdentifier(false);
        clone.setValueGeneratorCreator(property.getValueGeneratorCreator());
        return clone;
    }
    
    public static Property shallowCopy(final Property property) {
        final Property clone = new SyntheticProperty();
        clone.setCascade(property.getCascade());
        clone.setInsertable(property.isInsertable());
        clone.setLazy(property.isLazy());
        clone.setName(property.getName());
        clone.setNaturalIdentifier(property.isNaturalIdentifier());
        clone.setOptimisticLocked(property.isOptimisticLocked());
        clone.setOptional(property.isOptional());
        clone.setPersistentClass(property.getPersistentClass());
        clone.setPropertyAccessorName(property.getPropertyAccessorName());
        clone.setSelectable(property.isSelectable());
        clone.setUpdateable(property.isUpdateable());
        clone.setValue(property.getValue());
        return clone;
    }
    
    private static List<Property> findPropertiesByColumns(final Object columnOwner, final AnnotatedJoinColumns columns, final PersistentClass associatedEntity, final MetadataBuildingContext context) {
        Table referencedTable;
        if (columnOwner instanceof PersistentClass) {
            referencedTable = ((PersistentClass)columnOwner).getTable();
        }
        else {
            if (!(columnOwner instanceof Join)) {
                throw new AssertionFailure((columnOwner == null) ? "columnOwner is null" : ("columnOwner neither PersistentClass nor Join: " + columnOwner.getClass()));
            }
            referencedTable = ((Join)columnOwner).getTable();
        }
        final List<Column> orderedColumns = new ArrayList<Column>(columns.getJoinColumns().size());
        final Map<Column, Set<Property>> columnsToProperty = new HashMap<Column, Set<Property>>();
        final InFlightMetadataCollector collector = context.getMetadataCollector();
        for (final AnnotatedJoinColumn joinColumn : columns.getJoinColumns()) {
            if (joinColumn.isReferenceImplicit()) {
                throw new AnnotationException("Association " + associationMessage(associatedEntity, columns) + " has a '@JoinColumn' which does not specify the 'referencedColumnName' (when an association has multiple '@JoinColumn's, they must each specify their 'referencedColumnName')");
            }
            final String name = collector.getPhysicalColumnName(referencedTable, joinColumn.getReferencedColumn());
            final Column column = new Column(name);
            orderedColumns.add(column);
            columnsToProperty.put(column, new LinkedHashSet<Property>());
        }
        if (columnOwner instanceof PersistentClass) {
            final PersistentClass persistentClass = (PersistentClass)columnOwner;
            final List<Property> toOneProperties = new ArrayList<Property>();
            for (final Property property : persistentClass.getReferenceableProperties()) {
                if (property.getValue() instanceof ToOne) {
                    toOneProperties.add(property);
                }
                else {
                    matchColumnsByProperty(property, columnsToProperty);
                }
            }
            if (persistentClass.hasIdentifierProperty()) {
                matchColumnsByProperty(persistentClass.getIdentifierProperty(), columnsToProperty);
            }
            else {
                final Component key = persistentClass.getIdentifierMapper();
                for (final Property p : key.getProperties()) {
                    matchColumnsByProperty(p, columnsToProperty);
                }
            }
            for (final Property property : toOneProperties) {
                matchColumnsByProperty(property, columnsToProperty);
            }
        }
        else {
            for (final Property property2 : ((Join)columnOwner).getProperties()) {
                matchColumnsByProperty(property2, columnsToProperty);
            }
        }
        final List<Property> orderedProperties = new ArrayList<Property>();
        int lastPropertyColumnIndex = 0;
        Property currentProperty = null;
        for (final Column column2 : orderedColumns) {
            final Set<Property> properties = columnsToProperty.get(column2);
            if (properties.isEmpty()) {
                throw new AnnotationException("Referenced column '" + column2.getName() + "' in '@JoinColumn' for " + associationMessage(associatedEntity, columns) + " is not mapped by any property of the target entity");
            }
            final Iterator<Property> iterator7 = properties.iterator();
            if (!iterator7.hasNext()) {
                continue;
            }
            final Property property3 = iterator7.next();
            if (property3 == currentProperty) {
                if (!property3.getColumns().get(lastPropertyColumnIndex).equals(column2)) {
                    throw new AnnotationException("Referenced column '" + column2.getName() + "' mapped by target property '" + property3.getName() + "' occurs out of order in the list of '@JoinColumn's for association " + associationMessage(associatedEntity, columns));
                }
                if (++lastPropertyColumnIndex != currentProperty.getColumnSpan()) {
                    continue;
                }
                currentProperty = null;
                lastPropertyColumnIndex = 0;
            }
            else {
                if (currentProperty != null) {
                    throw new AnnotationException("Target property '" + property3.getName() + "' has " + property3.getColumnSpan() + " columns which must be referenced by a '@JoinColumn' for " + associationMessage(associatedEntity, columns) + " (every column mapped by '" + property3.getName() + "' must occur exactly once as a 'referencedColumnName', and in the correct order)");
                }
                if (orderedProperties.contains(property3)) {
                    throw new AnnotationException("Target property '" + property3.getName() + "' has only " + property3.getColumnSpan() + " columns which may be referenced by a '@JoinColumn' for " + associationMessage(associatedEntity, columns) + " (each column mapped by '" + property3.getName() + "' may only occur once as a 'referencedColumnName')");
                }
                if (property3.getColumnSpan() > 1) {
                    if (!property3.getColumns().get(0).equals(column2)) {
                        throw new AnnotationException("Referenced column '" + column2.getName() + "' mapped by target property '" + property3.getName() + "' occurs out of order in the list of '@JoinColumn's");
                    }
                    currentProperty = property3;
                    lastPropertyColumnIndex = 1;
                }
                orderedProperties.add(property3);
            }
        }
        return orderedProperties;
    }
    
    private static void matchColumnsByProperty(final Property property, final Map<Column, Set<Property>> columnsToProperty) {
        if (property != null && BuiltInPropertyAccessStrategies.NOOP != BuiltInPropertyAccessStrategies.interpret(property.getPropertyAccessorName()) && BuiltInPropertyAccessStrategies.EMBEDDED != BuiltInPropertyAccessStrategies.interpret(property.getPropertyAccessorName())) {
            for (final Selectable selectable : property.getSelectables()) {
                if (columnsToProperty.containsKey(selectable)) {
                    columnsToProperty.get(selectable).add(property);
                }
            }
        }
    }
    
    public static Property findPropertyByName(final PersistentClass associatedClass, String propertyName) {
        Property property = null;
        final Property idProperty = associatedClass.getIdentifierProperty();
        final String idName = (idProperty == null) ? null : idProperty.getName();
        try {
            if (StringHelper.isEmpty(propertyName) || propertyName.equals(idName)) {
                property = idProperty;
            }
            else {
                if (propertyName.indexOf(idName) == 0) {
                    property = idProperty;
                    propertyName = propertyName.substring(idName.length() + 1);
                }
                final StringTokenizer st = new StringTokenizer(propertyName, ".", false);
                while (st.hasMoreElements()) {
                    final String element = (String)st.nextElement();
                    if (property == null) {
                        property = associatedClass.getProperty(element);
                    }
                    else {
                        if (!property.isComposite()) {
                            return null;
                        }
                        property = ((Component)property.getValue()).getProperty(element);
                    }
                }
            }
        }
        catch (final MappingException e) {
            try {
                if (associatedClass.getIdentifierMapper() == null) {
                    return null;
                }
                final StringTokenizer st2 = new StringTokenizer(propertyName, ".", false);
                while (st2.hasMoreElements()) {
                    final String element2 = (String)st2.nextElement();
                    if (property == null) {
                        property = associatedClass.getIdentifierMapper().getProperty(element2);
                    }
                    else {
                        if (!property.isComposite()) {
                            return null;
                        }
                        property = ((Component)property.getValue()).getProperty(element2);
                    }
                }
                return property;
            }
            catch (final MappingException ee) {
                return null;
            }
        }
        return property;
    }
    
    public static Property findPropertyByName(final Component component, final String propertyName) {
        Property property = null;
        try {
            if (propertyName == null || propertyName.length() == 0) {
                return null;
            }
            final StringTokenizer st = new StringTokenizer(propertyName, ".", false);
            while (st.hasMoreElements()) {
                final String element = (String)st.nextElement();
                if (property == null) {
                    property = component.getProperty(element);
                }
                else {
                    if (!property.isComposite()) {
                        return null;
                    }
                    property = ((Component)property.getValue()).getProperty(element);
                }
            }
        }
        catch (final MappingException e) {
            try {
                if (component.getOwner().getIdentifierMapper() == null) {
                    return null;
                }
                final StringTokenizer st2 = new StringTokenizer(propertyName, ".", false);
                while (st2.hasMoreElements()) {
                    final String element2 = (String)st2.nextElement();
                    if (property == null) {
                        property = component.getOwner().getIdentifierMapper().getProperty(element2);
                    }
                    else {
                        if (!property.isComposite()) {
                            return null;
                        }
                        property = ((Component)property.getValue()).getProperty(element2);
                    }
                }
                return property;
            }
            catch (final MappingException ee) {
                return null;
            }
        }
        return property;
    }
    
    public static String getRelativePath(final PropertyHolder propertyHolder, final String propertyName) {
        if (propertyHolder == null) {
            return propertyName;
        }
        final String path = propertyHolder.getPath();
        final String entityName = propertyHolder.getPersistentClass().getEntityName();
        return (path.length() == entityName.length()) ? propertyName : StringHelper.qualify(path.substring(entityName.length() + 1), propertyName);
    }
    
    public static AttributeContainer findReferencedColumnOwner(final PersistentClass persistentClass, final AnnotatedJoinColumn joinColumn, final MetadataBuildingContext context) {
        return (joinColumn.isImplicit() || joinColumn.isReferenceImplicit()) ? persistentClass : findColumnOwner(persistentClass, joinColumn.getReferencedColumn(), context);
    }
    
    public static AttributeContainer findColumnOwner(final PersistentClass persistentClass, final String columnName, final MetadataBuildingContext context) {
        PersistentClass current = persistentClass;
        while (current != null) {
            try {
                context.getMetadataCollector().getPhysicalColumnName(current.getTable(), columnName);
                return current;
            }
            catch (final MappingException ex) {
                for (final Join join : current.getJoins()) {
                    try {
                        context.getMetadataCollector().getPhysicalColumnName(join.getTable(), columnName);
                        return join;
                    }
                    catch (final MappingException ex2) {
                        continue;
                    }
                    break;
                }
                current = current.getSuperclass();
                continue;
            }
            break;
        }
        return null;
    }
    
    public static Any buildAnyValue(final ru.elementcraft.commons.__libraries__.jakarta.persistence.Column discriminatorColumn, final Formula discriminatorFormula, final AnnotatedJoinColumns keyColumns, final PropertyData inferredData, final OnDeleteAction onDeleteAction, final boolean lazy, final Nullability nullability, final PropertyHolder propertyHolder, final EntityBinder entityBinder, final boolean optional, final MetadataBuildingContext context) {
        final XProperty property = inferredData.getProperty();
        final Any value = new Any(context, keyColumns.getTable(), true);
        value.setLazy(lazy);
        value.setOnDeleteAction(onDeleteAction);
        final BasicValueBinder discriminatorValueBinder = new BasicValueBinder(BasicValueBinder.Kind.ANY_DISCRIMINATOR, context);
        final AnnotatedColumns discriminatorColumns = AnnotatedColumn.buildColumnOrFormulaFromAnnotation(discriminatorColumn, discriminatorFormula, null, nullability, propertyHolder, inferredData, entityBinder.getSecondaryTables(), context);
        assert discriminatorColumns.getColumns().size() == 1;
        discriminatorColumns.setTable(value.getTable());
        discriminatorValueBinder.setColumns(discriminatorColumns);
        discriminatorValueBinder.setReturnedClassName(inferredData.getTypeName());
        discriminatorValueBinder.setType(property, property.getType(), null, null);
        final BasicValue discriminatorDescriptor = discriminatorValueBinder.make();
        value.setDiscriminator(discriminatorDescriptor);
        discriminatorValueBinder.fillSimpleValue();
        final AnnotatedColumn firstDiscriminatorColumn = discriminatorColumns.getColumns().get(0);
        firstDiscriminatorColumn.linkWithValue(discriminatorDescriptor);
        final JavaType<?> discriminatorJavaType = discriminatorDescriptor.resolve().getRelationalJavaType();
        final Map<Object, Class<?>> discriminatorValueMappings = new HashMap<Object, Class<?>>();
        processAnyDiscriminatorValues(inferredData.getProperty(), valueMapping -> discriminatorValueMappings.put(discriminatorJavaType.wrap(valueMapping.discriminator(), null), valueMapping.entity()));
        value.setDiscriminatorValueMappings(discriminatorValueMappings);
        final BasicValueBinder keyValueBinder = new BasicValueBinder(BasicValueBinder.Kind.ANY_KEY, context);
        final List<AnnotatedJoinColumn> columns = keyColumns.getJoinColumns();
        assert columns.size() == 1;
        keyColumns.setTable(value.getTable());
        keyValueBinder.setColumns(keyColumns);
        if (!optional) {
            for (final AnnotatedJoinColumn column : columns) {
                column.setNullable(false);
            }
        }
        keyValueBinder.setType(property, property.getType(), null, null);
        final BasicValue keyDescriptor = keyValueBinder.make();
        value.setKey(keyDescriptor);
        keyValueBinder.fillSimpleValue();
        keyColumns.checkPropertyConsistency();
        columns.get(0).linkWithValue(keyDescriptor);
        return value;
    }
    
    private static void processAnyDiscriminatorValues(final XProperty property, final Consumer<AnyDiscriminatorValue> consumer) {
        final AnyDiscriminatorValue valueAnn = HCANNHelper.findAnnotation(property, AnyDiscriminatorValue.class);
        if (valueAnn != null) {
            consumer.accept(valueAnn);
            return;
        }
        final AnyDiscriminatorValues valuesAnn = HCANNHelper.findAnnotation(property, AnyDiscriminatorValues.class);
        if (valuesAnn != null) {
            for (final AnyDiscriminatorValue discriminatorValue : valuesAnn.value()) {
                consumer.accept(discriminatorValue);
            }
        }
    }
    
    public static MappedSuperclass getMappedSuperclassOrNull(final XClass declaringClass, final Map<XClass, InheritanceState> inheritanceStatePerClass, final MetadataBuildingContext context) {
        boolean retrieve = false;
        if (declaringClass != null) {
            final InheritanceState inheritanceState = inheritanceStatePerClass.get(declaringClass);
            if (inheritanceState == null) {
                throw new AssertionFailure("Declaring class is not found in the inheritance state hierarchy: " + declaringClass);
            }
            if (inheritanceState.isEmbeddableSuperclass()) {
                retrieve = true;
            }
        }
        if (retrieve) {
            return context.getMetadataCollector().getMappedSuperclass(context.getBootstrapContext().getReflectionManager().toClass(declaringClass));
        }
        return null;
    }
    
    public static String getPath(final PropertyHolder holder, final PropertyData property) {
        return StringHelper.qualify(holder.getPath(), property.getPropertyName());
    }
    
    static PropertyData getPropertyOverriddenByMapperOrMapsId(final boolean isId, final PropertyHolder propertyHolder, final String propertyName, final MetadataBuildingContext buildingContext) {
        final XClass mappedClass = buildingContext.getBootstrapContext().getReflectionManager().toXClass(propertyHolder.getPersistentClass().getMappedClass());
        final InFlightMetadataCollector metadataCollector = buildingContext.getMetadataCollector();
        if (propertyHolder.isInIdClass()) {
            final PropertyData data = metadataCollector.getPropertyAnnotatedWithIdAndToOne(mappedClass, propertyName);
            if (data != null) {
                return data;
            }
            if (buildingContext.getBuildingOptions().isSpecjProprietarySyntaxEnabled()) {
                return metadataCollector.getPropertyAnnotatedWithMapsId(mappedClass, propertyName);
            }
        }
        return metadataCollector.getPropertyAnnotatedWithMapsId(mappedClass, isId ? "" : propertyName);
    }
    
    public static Map<String, String> toAliasTableMap(final SqlFragmentAlias[] aliases) {
        final Map<String, String> ret = new HashMap<String, String>();
        for (final SqlFragmentAlias alias : aliases) {
            if (StringHelper.isNotEmpty(alias.table())) {
                ret.put(alias.alias(), alias.table());
            }
        }
        return ret;
    }
    
    public static Map<String, String> toAliasEntityMap(final SqlFragmentAlias[] aliases) {
        final Map<String, String> result = new HashMap<String, String>();
        for (final SqlFragmentAlias alias : aliases) {
            if (alias.entity() != Void.TYPE) {
                result.put(alias.alias(), alias.entity().getName());
            }
        }
        return result;
    }
    
    public static boolean hasToOneAnnotation(final XAnnotatedElement property) {
        return property.isAnnotationPresent(ManyToOne.class) || property.isAnnotationPresent(OneToOne.class);
    }
    
    public static <T extends Annotation> T getOverridableAnnotation(final XAnnotatedElement element, final Class<T> annotationType, final MetadataBuildingContext context) {
        final Dialect dialect = context.getMetadataCollector().getDatabase().getDialect();
        Annotation annotation = null;
        final Iterator<Annotation> annotations = Arrays.stream(element.getAnnotations()).flatMap(annotation -> {
            final Method valueExtractor = isRepeableAndDialectOverride(annotation);
            if (valueExtractor != null) {
                try {
                    return Stream.of((Annotation[])valueExtractor.invoke(annotation, new Object[0]));
                }
                catch (final Exception e2) {
                    throw new AssertionFailure("could not read @DialectOverride annotation", e2);
                }
            }
            return Stream.of(annotation);
        }).iterator();
        while (annotations.hasNext()) {
            annotation = annotations.next();
            final Class<? extends Annotation> type = annotation.annotationType();
            final DialectOverride.OverridesAnnotation overridesAnnotation = type.getAnnotation(DialectOverride.OverridesAnnotation.class);
            if (overridesAnnotation != null && overridesAnnotation.value().equals(annotationType)) {
                try {
                    final Class<? extends Dialect> overrideDialect = (Class<? extends Dialect>)type.getDeclaredMethod("dialect", (Class<?>[])new Class[0]).invoke(annotation, new Object[0]);
                    if (!overrideDialect.isAssignableFrom(dialect.getClass())) {
                        continue;
                    }
                    final DialectOverride.Version before = (DialectOverride.Version)type.getDeclaredMethod("before", (Class<?>[])new Class[0]).invoke(annotation, new Object[0]);
                    final DialectOverride.Version sameOrAfter = (DialectOverride.Version)type.getDeclaredMethod("sameOrAfter", (Class<?>[])new Class[0]).invoke(annotation, new Object[0]);
                    final DatabaseVersion version = dialect.getVersion();
                    if (version.isBefore(before.major(), before.minor()) && version.isSameOrAfter(sameOrAfter.major(), sameOrAfter.minor())) {
                        return (T)type.getDeclaredMethod("override", (Class<?>[])new Class[0]).invoke(annotation, new Object[0]);
                    }
                    continue;
                }
                catch (final Exception e) {
                    throw new AssertionFailure("could not read @DialectOverride annotation", e);
                }
            }
        }
        return element.getAnnotation(annotationType);
    }
    
    private static Method isRepeableAndDialectOverride(final Annotation annotation) {
        return BinderHelper.annotationMetaCacheForRepeatableDialectOverride.get(annotation.annotationType()).valueMethod;
    }
    
    public static FetchMode getFetchMode(final FetchType fetch) {
        switch (fetch) {
            case EAGER: {
                return FetchMode.JOIN;
            }
            case LAZY: {
                return FetchMode.SELECT;
            }
            default: {
                throw new AssertionFailure("unknown fetch type: " + fetch);
            }
        }
    }
    
    private static ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType convertCascadeType(final CascadeType cascade) {
        switch (cascade) {
            case ALL: {
                return ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType.ALL;
            }
            case PERSIST: {
                return ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType.PERSIST;
            }
            case MERGE: {
                return ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType.MERGE;
            }
            case REMOVE: {
                return ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType.REMOVE;
            }
            case REFRESH: {
                return ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType.REFRESH;
            }
            case DETACH: {
                return ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType.DETACH;
            }
            default: {
                throw new AssertionFailure("unknown cascade type: " + cascade);
            }
        }
    }
    
    private static EnumSet<ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType> convertToHibernateCascadeType(final CascadeType[] ejbCascades) {
        final EnumSet<ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType> cascadeTypes = EnumSet.noneOf(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType.class);
        if (ejbCascades != null) {
            for (final CascadeType cascade : ejbCascades) {
                cascadeTypes.add(convertCascadeType(cascade));
            }
        }
        return cascadeTypes;
    }
    
    public static String getCascadeStrategy(final CascadeType[] ejbCascades, final Cascade hibernateCascadeAnnotation, final boolean orphanRemoval, final boolean forcePersist) {
        final EnumSet<ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType> cascadeTypes = convertToHibernateCascadeType(ejbCascades);
        final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType[] hibernateCascades = (ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType[])((hibernateCascadeAnnotation == null) ? null : hibernateCascadeAnnotation.value());
        if (hibernateCascades != null && hibernateCascades.length > 0) {
            cascadeTypes.addAll((java.util.Collection<?>)Arrays.asList(hibernateCascades));
        }
        if (orphanRemoval) {
            cascadeTypes.add(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType.DELETE_ORPHAN);
            cascadeTypes.add(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType.REMOVE);
        }
        if (forcePersist) {
            cascadeTypes.add(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType.PERSIST);
        }
        return renderCascadeTypeList(cascadeTypes);
    }
    
    private static String renderCascadeTypeList(final EnumSet<ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType> cascadeTypes) {
        final StringBuilder cascade = new StringBuilder();
        for (final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType cascadeType : cascadeTypes) {
            switch (cascadeType) {
                case ALL: {
                    cascade.append(",").append("all");
                    continue;
                }
                case SAVE_UPDATE: {
                    cascade.append(",").append("save-update");
                    continue;
                }
                case PERSIST: {
                    cascade.append(",").append("persist");
                    continue;
                }
                case MERGE: {
                    cascade.append(",").append("merge");
                    continue;
                }
                case LOCK: {
                    cascade.append(",").append("lock");
                    continue;
                }
                case REFRESH: {
                    cascade.append(",").append("refresh");
                    continue;
                }
                case REPLICATE: {
                    cascade.append(",").append("replicate");
                    continue;
                }
                case DETACH: {
                    cascade.append(",").append("evict");
                    continue;
                }
                case DELETE:
                case REMOVE: {
                    cascade.append(",").append("delete");
                    continue;
                }
                case DELETE_ORPHAN: {
                    cascade.append(",").append("delete-orphan");
                    continue;
                }
            }
        }
        return (cascade.length() > 0) ? cascade.substring() : "none";
    }
    
    static boolean isGlobalGeneratorNameGlobal(final MetadataBuildingContext context) {
        return context.getBootstrapContext().getJpaCompliance().isGlobalGeneratorScopeEnabled();
    }
    
    static boolean isCompositeId(final XClass entityClass, final XProperty idProperty) {
        return entityClass.isAnnotationPresent(Embeddable.class) || idProperty.isAnnotationPresent(EmbeddedId.class);
    }
    
    public static boolean isDefault(final XClass clazz, final MetadataBuildingContext context) {
        return context.getBootstrapContext().getReflectionManager().equals(clazz, Void.TYPE);
    }
    
    public static void checkMappedByType(final String mappedBy, final Value targetValue, final String propertyName, final PropertyHolder propertyHolder, final Map<String, PersistentClass> persistentClasses) {
        ToOne toOne;
        if (targetValue instanceof Collection) {
            toOne = (ToOne)((Collection)targetValue).getElement();
        }
        else {
            if (!(targetValue instanceof ToOne)) {
                return;
            }
            toOne = (ToOne)targetValue;
        }
        final String referencedEntityName = toOne.getReferencedEntityName();
        final PersistentClass referencedClass = persistentClasses.get(referencedEntityName);
        for (PersistentClass ownerClass = propertyHolder.getPersistentClass(); ownerClass != null; ownerClass = ownerClass.getSuperPersistentClass()) {
            if (checkReferencedClass(ownerClass, referencedClass)) {
                return;
            }
        }
        throw new AnnotationException("Association '" + StringHelper.qualify(propertyHolder.getPath(), propertyName) + "' is 'mappedBy' a property named '" + mappedBy + "' which references the wrong entity type '" + referencedEntityName + "', expected '" + propertyHolder.getEntityName());
    }
    
    private static boolean checkReferencedClass(final PersistentClass ownerClass, PersistentClass referencedClass) {
        while (referencedClass != null) {
            if (ownerClass.getTable() == referencedClass.getTable()) {
                return true;
            }
            referencedClass = referencedClass.getSuperPersistentClass();
        }
        return false;
    }
    
    public static boolean noConstraint(final ForeignKey foreignKey, final boolean noConstraintByDefault) {
        if (foreignKey == null) {
            return false;
        }
        final ConstraintMode mode = foreignKey.value();
        return mode == ConstraintMode.NO_CONSTRAINT || (mode == ConstraintMode.PROVIDER_DEFAULT && noConstraintByDefault);
    }
    
    public static <A extends Annotation> A extractFromPackage(final Class<A> annotationType, final XClass xClass, final MetadataBuildingContext context) {
        final String declaringClassName = xClass.getName();
        final String packageName = StringHelper.qualifier(declaringClassName);
        if (StringHelper.isNotEmpty(packageName)) {
            final ClassLoaderService classLoaderService = context.getBootstrapContext().getServiceRegistry().requireService(ClassLoaderService.class);
            final Package declaringClassPackage = classLoaderService.packageForNameOrNull(packageName);
            if (declaringClassPackage != null) {
                final XPackage xPackage = context.getBootstrapContext().getReflectionManager().toXPackage(declaringClassPackage);
                return xPackage.getAnnotation(annotationType);
            }
        }
        return null;
    }
    
    static {
        PRIMITIVE_NAMES = Set.of(Byte.TYPE.getName(), Short.TYPE.getName(), Integer.TYPE.getName(), Long.TYPE.getName(), Float.TYPE.getName(), Double.TYPE.getName(), Character.TYPE.getName(), Boolean.TYPE.getName());
        annotationMetaCacheForRepeatableDialectOverride = new ClassValue() {
            @Override
            protected Object computeValue(final Class type) {
                Method valueMethod;
                try {
                    valueMethod = type.getDeclaredMethod("value", (Class[])new Class[0]);
                }
                catch (final NoSuchMethodException e) {
                    return BinderHelper.NOT_REPEATABLE;
                }
                final Class<?> returnType = valueMethod.getReturnType();
                if (returnType.isArray() && returnType.getComponentType().isAnnotationPresent(Repeatable.class) && returnType.getComponentType().isAnnotationPresent(DialectOverride.OverridesAnnotation.class)) {
                    return new AnnotationCacheValue(valueMethod);
                }
                return BinderHelper.NOT_REPEATABLE;
            }
        };
        NOT_REPEATABLE = new AnnotationCacheValue(null);
    }
    
    private static class AnnotationCacheValue
    {
        final Method valueMethod;
        
        private AnnotationCacheValue(final Method valueMethod) {
            this.valueMethod = valueMethod;
        }
    }
}
