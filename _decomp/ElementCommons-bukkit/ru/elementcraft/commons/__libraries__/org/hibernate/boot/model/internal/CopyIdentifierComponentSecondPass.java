// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MutableInteger;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class CopyIdentifierComponentSecondPass extends FkSecondPass
{
    private static final Logger log;
    private final String referencedEntityName;
    private final String propertyName;
    private final Component component;
    private final MetadataBuildingContext buildingContext;
    private final AnnotatedJoinColumns joinColumns;
    
    public CopyIdentifierComponentSecondPass(final Component comp, final String referencedEntityName, final String propertyName, final AnnotatedJoinColumns joinColumns, final MetadataBuildingContext buildingContext) {
        super(comp, joinColumns);
        this.component = comp;
        this.referencedEntityName = referencedEntityName;
        this.propertyName = propertyName;
        this.buildingContext = buildingContext;
        this.joinColumns = joinColumns;
    }
    
    @Override
    public String getReferencedEntityName() {
        return this.referencedEntityName;
    }
    
    @Override
    public boolean isInPrimaryKey() {
        return true;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        final PersistentClass referencedPersistentClass = persistentClasses.get(this.referencedEntityName);
        final Component referencedComponent = this.getReferencedComponent(referencedPersistentClass);
        boolean isExplicitReference = true;
        final List<AnnotatedJoinColumn> columns = this.joinColumns.getJoinColumns();
        final Map<String, AnnotatedJoinColumn> columnByReferencedName = (Map<String, AnnotatedJoinColumn>)CollectionHelper.mapOfSize(columns.size());
        for (final AnnotatedJoinColumn joinColumn : columns) {
            if (!joinColumn.isReferenceImplicit()) {
                columnByReferencedName.put(joinColumn.getReferencedColumn().toLowerCase(Locale.ROOT), joinColumn);
            }
        }
        if (columnByReferencedName.isEmpty()) {
            isExplicitReference = false;
            for (int i = 0; i < columns.size(); ++i) {
                columnByReferencedName.put(String.valueOf(i), columns.get(i));
            }
        }
        final MutableInteger index = new MutableInteger();
        for (final Property referencedProperty : referencedComponent.getProperties()) {
            Property property;
            if (referencedProperty.isComposite()) {
                property = this.createComponentProperty(isExplicitReference, columnByReferencedName, index, referencedProperty);
            }
            else {
                property = this.createSimpleProperty(referencedPersistentClass, isExplicitReference, columnByReferencedName, index, referencedProperty);
            }
            this.component.addProperty(property);
        }
    }
    
    private Component getReferencedComponent(final PersistentClass referencedPersistentClass) {
        if (referencedPersistentClass == null) {
            throw new AnnotationException("Unknown entity name '" + this.referencedEntityName);
        }
        final KeyValue identifier = referencedPersistentClass.getIdentifier();
        if (!(identifier instanceof Component)) {
            throw new AnnotationException("Missing 'value' in '@MapsId' annotation of association '" + this.propertyName + "' of entity '" + this.component.getOwner().getEntityName() + "' with composite identifier type ('@MapsId' must specify a property of the '@EmbeddedId' class which has the foreign key of '" + this.referencedEntityName + "')");
        }
        return (Component)identifier;
    }
    
    private Property createComponentProperty(final boolean isExplicitReference, final Map<String, AnnotatedJoinColumn> columnByReferencedName, final MutableInteger index, final Property referencedProperty) {
        final Property property = new Property();
        property.setName(referencedProperty.getName());
        property.setPersistentClass(this.component.getOwner());
        property.setPropertyAccessorName(referencedProperty.getPropertyAccessorName());
        final Component value = new Component(this.buildingContext, this.component.getOwner());
        property.setValue(value);
        final Component referencedValue = (Component)referencedProperty.getValue();
        value.setTypeName(referencedValue.getTypeName());
        value.setTypeParameters(referencedValue.getTypeParameters());
        value.setComponentClassName(referencedValue.getComponentClassName());
        for (final Property referencedComponentProperty : referencedValue.getProperties()) {
            if (referencedComponentProperty.isComposite()) {
                value.addProperty(this.createComponentProperty(isExplicitReference, columnByReferencedName, index, referencedComponentProperty));
            }
            else {
                value.addProperty(this.createSimpleProperty(referencedValue.getOwner(), isExplicitReference, columnByReferencedName, index, referencedComponentProperty));
            }
        }
        return property;
    }
    
    private Property createSimpleProperty(final PersistentClass referencedPersistentClass, final boolean isExplicitReference, final Map<String, AnnotatedJoinColumn> columnByReferencedName, final MutableInteger index, final Property referencedProperty) {
        final Property property = new Property();
        property.setName(referencedProperty.getName());
        property.setPersistentClass(this.component.getOwner());
        property.setPropertyAccessorName(referencedProperty.getPropertyAccessorName());
        final SimpleValue value = new BasicValue(this.buildingContext, this.component.getTable());
        property.setValue(value);
        final SimpleValue referencedValue = (SimpleValue)referencedProperty.getValue();
        value.copyTypeFrom(referencedValue);
        final AnnotatedJoinColumn firstColumn = this.joinColumns.getJoinColumns().get(0);
        if (firstColumn.isNameDeferred()) {
            firstColumn.copyReferencedStructureAndCreateDefaultJoinColumns(referencedPersistentClass, referencedValue, value);
        }
        else {
            for (Selectable selectable : referencedValue.getSelectables()) {
                if (!(selectable instanceof Column)) {
                    CopyIdentifierComponentSecondPass.log.debug("Encountered formula definition; skipping");
                }
                else {
                    final Column column = (Column)selectable;
                    String logicalColumnName;
                    AnnotatedJoinColumn joinColumn;
                    if (isExplicitReference) {
                        logicalColumnName = column.getName();
                        joinColumn = columnByReferencedName.get(logicalColumnName.toLowerCase(Locale.ROOT));
                    }
                    else {
                        logicalColumnName = null;
                        joinColumn = columnByReferencedName.get(String.valueOf(index.get()));
                        index.getAndIncrement();
                    }
                    if (joinColumn == null && !firstColumn.isNameDeferred()) {
                        throw new AnnotationException("Property '" + this.propertyName + "' of entity '" + this.component.getOwner().getEntityName() + "' must have a '@JoinColumn' which references the foreign key column '" + logicalColumnName);
                    }
                    final String columnName = (joinColumn == null || joinColumn.isNameDeferred()) ? ("tata_" + column.getName()) : joinColumn.getName();
                    final Database database = this.buildingContext.getMetadataCollector().getDatabase();
                    final String physicalName = this.buildingContext.getBuildingOptions().getPhysicalNamingStrategy().toPhysicalColumnName(database.toIdentifier(columnName), database.getJdbcEnvironment()).render(database.getDialect());
                    value.addColumn(new Column(physicalName));
                    if (joinColumn != null) {
                        this.applyComponentColumnSizeValueToJoinColumn(column, joinColumn);
                        joinColumn.linkWithValue(value);
                    }
                    column.setValue(value);
                }
            }
        }
        return property;
    }
    
    private void applyComponentColumnSizeValueToJoinColumn(final Column column, final AnnotatedJoinColumn joinColumn) {
        final Column mappingColumn = joinColumn.getMappingColumn();
        mappingColumn.setLength(column.getLength());
        mappingColumn.setPrecision(column.getPrecision());
        mappingColumn.setScale(column.getScale());
        mappingColumn.setArrayLength(column.getArrayLength());
    }
    
    static {
        log = Logger.getLogger(CopyIdentifierComponentSecondPass.class);
    }
}
