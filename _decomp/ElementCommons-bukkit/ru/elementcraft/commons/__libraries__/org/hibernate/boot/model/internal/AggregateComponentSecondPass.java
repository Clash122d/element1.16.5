// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.EmbeddableHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AggregateColumn;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.AggregateSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Comment;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;

public class AggregateComponentSecondPass implements SecondPass
{
    private final PropertyHolder propertyHolder;
    private final Component component;
    private final XClass componentXClass;
    private final String propertyName;
    private final MetadataBuildingContext context;
    
    public AggregateComponentSecondPass(final PropertyHolder propertyHolder, final Component component, final XClass componentXClass, final String propertyName, final MetadataBuildingContext context) {
        this.propertyHolder = propertyHolder;
        this.component = component;
        this.componentXClass = componentXClass;
        this.propertyName = propertyName;
        this.context = context;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        validateComponent(this.component, StringHelper.qualify(this.propertyHolder.getPath(), this.propertyName), this.isAggregateArray());
        final InFlightMetadataCollector metadataCollector = this.context.getMetadataCollector();
        final TypeConfiguration typeConfiguration = metadataCollector.getTypeConfiguration();
        final Database database = metadataCollector.getDatabase();
        final Dialect dialect = database.getDialect();
        final AggregateSupport aggregateSupport = dialect.getAggregateSupport();
        final int[] originalOrder = this.component.sortProperties();
        final List<Column> aggregatedColumns = this.component.getAggregatedColumns();
        final AggregateColumn aggregateColumn = this.component.getAggregateColumn();
        ensureInitialized(metadataCollector, aggregateColumn);
        this.validateSupportedColumnTypes(this.propertyHolder.getPath(), this.component);
        final QualifiedName structName = this.component.getStructName();
        boolean addAuxiliaryObjects;
        if (structName != null) {
            final Namespace namespace = database.locateNamespace(structName.getCatalogName(), structName.getSchemaName());
            final UserDefinedObjectType udt = new UserDefinedObjectType("orm", namespace, structName.getObjectName());
            final Comment comment = this.componentXClass.getAnnotation(Comment.class);
            if (comment != null) {
                udt.setComment(comment.value());
            }
            for (final Column aggregatedColumn : aggregatedColumns) {
                udt.addColumn(aggregatedColumn);
            }
            final UserDefinedObjectType registeredUdt = namespace.createUserDefinedType(structName.getObjectName(), name -> udt);
            if (registeredUdt == udt) {
                addAuxiliaryObjects = true;
                this.orderColumns(registeredUdt, originalOrder);
            }
            else {
                addAuxiliaryObjects = false;
                this.validateEqual(registeredUdt, udt);
            }
        }
        else {
            addAuxiliaryObjects = true;
        }
        final String aggregateReadTemplate = aggregateColumn.getAggregateReadExpressionTemplate(dialect);
        final String aggregateReadExpression = aggregateReadTemplate.replace("$PlaceHolder$.", "");
        final String aggregateAssignmentExpression = aggregateColumn.getAggregateAssignmentExpressionTemplate(dialect).replace("$PlaceHolder$.", "");
        if (addAuxiliaryObjects) {
            final List<AuxiliaryDatabaseObject> aggregateAuxiliaryDatabaseObjects = aggregateSupport.aggregateAuxiliaryDatabaseObjects(database.getDefaultNamespace(), aggregateReadExpression, aggregateColumn, aggregatedColumns);
            final Database obj = database;
            Objects.requireNonNull(obj);
            aggregateAuxiliaryDatabaseObjects.forEach(obj::addAuxiliaryDatabaseObject);
        }
        aggregateColumn.setCustomWrite(aggregateSupport.aggregateCustomWriteExpression(aggregateColumn, aggregatedColumns));
        for (final Column subColumn : aggregatedColumns) {
            final String selectableExpression = subColumn.getText(dialect);
            final String assignmentExpression = aggregateSupport.aggregateComponentAssignmentExpression(aggregateAssignmentExpression, selectableExpression, aggregateColumn, subColumn);
            String customReadExpression;
            if (subColumn.getCustomReadExpression() == null) {
                if (subColumn.isFormula()) {
                    customReadExpression = aggregateSupport.aggregateComponentCustomReadExpression(subColumn.getTemplate(dialect, typeConfiguration, null), "$PlaceHolder$.", aggregateReadTemplate, "", aggregateColumn, subColumn);
                }
                else {
                    customReadExpression = aggregateSupport.aggregateComponentCustomReadExpression("", "", aggregateReadTemplate, selectableExpression, aggregateColumn, subColumn);
                }
            }
            else {
                customReadExpression = aggregateSupport.aggregateComponentCustomReadExpression(subColumn.getCustomReadExpression(), "$PlaceHolder$.", aggregateReadTemplate, "", aggregateColumn, subColumn);
            }
            subColumn.setAssignmentExpression(assignmentExpression);
            subColumn.setCustomRead(customReadExpression);
        }
        this.propertyHolder.getTable().getColumns().removeAll(aggregatedColumns);
    }
    
    private static void validateComponent(final Component component, final String basePath, final boolean inArray) {
        for (final Property property : component.getProperties()) {
            final Value value = property.getValue();
            if (value instanceof Component) {
                final Component c = (Component)value;
                validateComponent(c, StringHelper.qualify(basePath, property.getName()), inArray);
            }
            else if (value instanceof ToOne) {
                final ToOne toOne = (ToOne)value;
                if (inArray && toOne.getReferencedPropertyName() != null) {
                    throw new AnnotationException("Property '" + StringHelper.qualify(basePath, property.getName()) + "' uses one-to-one mapping with mappedBy '" + toOne.getReferencedPropertyName() + "' in the aggregate component class '" + component.getComponentClassName() + "' within an array property, which is not allowed.");
                }
                continue;
            }
            else {
                if (!(value instanceof ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection)) {
                    continue;
                }
                final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection collection = (ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection)value;
                if (inArray && collection.getMappedByProperty() != null) {
                    throw new AnnotationException("Property '" + StringHelper.qualify(basePath, property.getName()) + "' uses *-to-many mapping with mappedBy '" + collection.getMappedByProperty() + "' in the aggregate component class '" + component.getComponentClassName() + "' within an array property, which is not allowed.");
                }
                if (inArray && collection.getCollectionTable() != null) {
                    throw new AnnotationException("Property '" + StringHelper.qualify(basePath, property.getName()) + "' defines a collection table '" + collection.getCollectionTable() + "' in the aggregate component class '" + component.getComponentClassName() + "' within an array property, which is not allowed.");
                }
                continue;
            }
        }
    }
    
    private boolean isAggregateArray() {
        switch (this.component.getAggregateColumn().getSqlTypeCode(this.context.getMetadataCollector())) {
            case 2003:
            case 3016:
            case 3017:
            case 3018:
            case 3019:
            case 4000: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private void orderColumns(final UserDefinedObjectType userDefinedType, final int[] originalOrder) {
        final Class<?> componentClass = this.component.getComponentClass();
        final String[] structColumnNames = this.component.getStructColumnNames();
        if (structColumnNames == null || structColumnNames.length == 0) {
            int[] propertyMappingIndex;
            if (ReflectHelper.isRecord(componentClass)) {
                if (originalOrder == null) {
                    propertyMappingIndex = null;
                }
                else {
                    final String[] componentNames = ReflectHelper.getRecordComponentNames(componentClass);
                    propertyMappingIndex = EmbeddableHelper.determineMappingIndex(this.component.getPropertyNames(), componentNames);
                }
            }
            else if (this.component.getInstantiatorPropertyNames() != null) {
                propertyMappingIndex = EmbeddableHelper.determineMappingIndex(this.component.getPropertyNames(), this.component.getInstantiatorPropertyNames());
            }
            else {
                propertyMappingIndex = null;
            }
            final ArrayList<Column> orderedColumns = new ArrayList<Column>(userDefinedType.getColumnSpan());
            if (propertyMappingIndex == null) {
                final List<Property> properties = this.component.getProperties();
                for (final Property property : properties) {
                    addColumns(orderedColumns, property.getValue());
                }
                if (this.component.isPolymorphic()) {
                    addColumns(orderedColumns, this.component.getDiscriminator());
                }
            }
            else {
                final List<Property> properties = this.component.getProperties();
                for (final int propertyIndex : propertyMappingIndex) {
                    addColumns(orderedColumns, properties.get(propertyIndex).getValue());
                }
            }
            final List<Column> reorderedColumn = this.context.getBuildingOptions().getColumnOrderingStrategy().orderUserDefinedTypeColumns(userDefinedType, this.context.getMetadataCollector());
            userDefinedType.reorderColumns((reorderedColumn != null) ? reorderedColumn : orderedColumns);
        }
        else {
            final ArrayList<Column> orderedColumns2 = new ArrayList<Column>(userDefinedType.getColumnSpan());
            for (final String structColumnName : structColumnNames) {
                if (!addColumns(orderedColumns2, this.component, structColumnName)) {
                    throw new MappingException("Couldn't find column [" + structColumnName + "] that was defined in @Struct(attributes) in the component [" + this.component.getComponentClassName());
                }
            }
            userDefinedType.reorderColumns(orderedColumns2);
        }
    }
    
    private static void addColumns(final ArrayList<Column> orderedColumns, final Value value) {
        if (value instanceof Component) {
            final Component subComponent = (Component)value;
            if (subComponent.getAggregateColumn() == null) {
                for (final Property property : subComponent.getProperties()) {
                    addColumns(orderedColumns, property.getValue());
                }
            }
            else {
                orderedColumns.add(subComponent.getAggregateColumn());
            }
        }
        else {
            orderedColumns.addAll(value.getColumns());
        }
    }
    
    private static boolean addColumns(final ArrayList<Column> orderedColumns, final Component component, final String structColumnName) {
        for (final Property property : component.getProperties()) {
            final Value value = property.getValue();
            if (value instanceof Component) {
                final Component subComponent = (Component)value;
                if (subComponent.getAggregateColumn() == null) {
                    if (addColumns(orderedColumns, subComponent, structColumnName)) {
                        return true;
                    }
                    continue;
                }
                else {
                    if (structColumnName.equals(subComponent.getAggregateColumn().getName())) {
                        orderedColumns.add(subComponent.getAggregateColumn());
                        return true;
                    }
                    continue;
                }
            }
            else {
                for (final Selectable selectable : value.getSelectables()) {
                    if (selectable instanceof Column && structColumnName.equals(((Column)selectable).getName())) {
                        orderedColumns.add((Column)selectable);
                        return true;
                    }
                }
            }
        }
        if (component.isPolymorphic()) {
            final Column column = component.getDiscriminator().getColumns().get(0);
            if (structColumnName.equals(column.getName())) {
                orderedColumns.add(column);
                return true;
            }
        }
        return false;
    }
    
    private void validateSupportedColumnTypes(final String basePath, final Component component) {
        for (final Property property : component.getProperties()) {
            final Value value = property.getValue();
            if (value instanceof Component) {
                final Component subComponent = (Component)value;
                if (subComponent.getAggregateColumn() != null) {
                    continue;
                }
                this.validateSupportedColumnTypes(StringHelper.qualify(basePath, property.getName()), subComponent);
            }
        }
    }
    
    private static void ensureInitialized(final InFlightMetadataCollector metadataCollector, final AggregateColumn aggregateColumn) {
        ensureParentInitialized(metadataCollector, aggregateColumn);
        ensureChildrenInitialized(metadataCollector, aggregateColumn);
    }
    
    private static void ensureChildrenInitialized(final InFlightMetadataCollector metadataCollector, final AggregateColumn aggregateColumn) {
        for (final Column aggregatedColumn : aggregateColumn.getComponent().getAggregatedColumns()) {
            aggregatedColumn.getSqlTypeCode(metadataCollector);
            aggregatedColumn.getSqlType(metadataCollector);
            if (aggregatedColumn instanceof AggregateColumn) {
                ensureChildrenInitialized(metadataCollector, (AggregateColumn)aggregatedColumn);
            }
        }
    }
    
    private static void ensureParentInitialized(final InFlightMetadataCollector metadataCollector, AggregateColumn aggregateColumn) {
        do {
            aggregateColumn.getValue().getType();
            aggregateColumn.getSqlTypeCode(metadataCollector);
            aggregateColumn.getSqlType(metadataCollector);
            aggregateColumn = aggregateColumn.getComponent().getParentAggregateColumn();
        } while (aggregateColumn != null);
    }
    
    private void validateEqual(final UserDefinedObjectType udt1, final UserDefinedObjectType udt2) {
        if (udt1.getColumnSpan() != udt2.getColumnSpan()) {
            throw new MappingException(String.format("Struct [%s] is defined by multiple components %s with different number of mappings %d and %d", udt1.getName(), this.findComponentClasses(), udt1.getColumnSpan(), udt2.getColumnSpan()));
        }
        final List<Column> missingColumns = new ArrayList<Column>();
        for (final Column column1 : udt1.getColumns()) {
            final Column column2 = udt2.getColumn(column1);
            if (column2 == null) {
                missingColumns.add(column1);
            }
            else {
                if (!column1.getSqlType().equals(column2.getSqlType())) {
                    throw new MappingException(String.format("Struct [%s] of class [%s] is defined by multiple components with different mappings [%s] and [%s] for column [%s]", udt1.getName(), this.componentXClass.getName(), column1.getSqlType(), column2.getSqlType(), column1.getCanonicalName()));
                }
                continue;
            }
        }
        if (!missingColumns.isEmpty()) {
            throw new MappingException(String.format("Struct [%s] is defined by multiple components %s but some columns are missing in [%s]: %s", udt1.getName(), this.findComponentClasses(), this.componentXClass.getName(), missingColumns));
        }
    }
    
    private TreeSet<String> findComponentClasses() {
        final TreeSet<String> componentClasses = new TreeSet<String>();
        this.context.getMetadataCollector().visitRegisteredComponents(c -> {
            if (this.component.getStructName().equals(c.getStructName())) {
                componentClasses.add(c.getComponentClassName());
            }
            return;
        });
        return componentClasses;
    }
}
