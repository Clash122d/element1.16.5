// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AggregateColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Converts;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Convert;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EmbeddedId;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;

public class ComponentPropertyHolder extends AbstractPropertyHolder
{
    private final Component component;
    private final boolean isOrWithinEmbeddedId;
    private final boolean isWithinElementCollection;
    private final Map<XClass, InheritanceState> inheritanceStatePerClass;
    private final String embeddedAttributeName;
    private final Map<String, AttributeConversionInfo> attributeConversionInfoMap;
    
    public ComponentPropertyHolder(final Component component, final String path, final PropertyData inferredData, final PropertyHolder parent, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass) {
        super(path, parent, inferredData.getPropertyClass(), context);
        final XProperty embeddedXProperty = inferredData.getProperty();
        this.setCurrentProperty(embeddedXProperty);
        this.component = component;
        this.isOrWithinEmbeddedId = (parent.isOrWithinEmbeddedId() || HCANNHelper.hasAnnotation(embeddedXProperty, Id.class, EmbeddedId.class));
        this.isWithinElementCollection = (parent.isWithinElementCollection() || parent instanceof CollectionPropertyHolder);
        this.inheritanceStatePerClass = inheritanceStatePerClass;
        if (embeddedXProperty != null) {
            this.embeddedAttributeName = embeddedXProperty.getName();
            this.attributeConversionInfoMap = this.processAttributeConversions(embeddedXProperty);
        }
        else {
            this.embeddedAttributeName = "";
            this.attributeConversionInfoMap = this.processAttributeConversions(inferredData.getClassOrPluralElement());
        }
    }
    
    private Map<String, AttributeConversionInfo> processAttributeConversions(final XProperty embeddedXProperty) {
        final Map<String, AttributeConversionInfo> infoMap = new HashMap<String, AttributeConversionInfo>();
        final XClass embeddableXClass = embeddedXProperty.getType();
        this.processAttributeConversions(embeddableXClass, infoMap);
        final Convert convertAnnotation = embeddedXProperty.getAnnotation(Convert.class);
        if (convertAnnotation != null) {
            final AttributeConversionInfo info = new AttributeConversionInfo(convertAnnotation, embeddableXClass);
            if (StringHelper.isEmpty(info.getAttributeName())) {
                throw new IllegalStateException("Convert placed on Embedded attribute must define (sub)attributeName");
            }
            infoMap.put(info.getAttributeName(), info);
        }
        final Converts convertsAnnotation = embeddedXProperty.getAnnotation(Converts.class);
        if (convertsAnnotation != null) {
            for (final Convert convertAnnotation2 : convertsAnnotation.value()) {
                final AttributeConversionInfo info2 = new AttributeConversionInfo(convertAnnotation2, embeddableXClass);
                if (StringHelper.isEmpty(info2.getAttributeName())) {
                    throw new IllegalStateException("Convert placed on Embedded attribute must define (sub)attributeName");
                }
                infoMap.put(info2.getAttributeName(), info2);
            }
        }
        return infoMap;
    }
    
    private void processAttributeConversions(final XClass embeddableXClass, final Map<String, AttributeConversionInfo> infoMap) {
        final Convert convertAnnotation = embeddableXClass.getAnnotation(Convert.class);
        if (convertAnnotation != null) {
            final AttributeConversionInfo info = new AttributeConversionInfo(convertAnnotation, embeddableXClass);
            if (StringHelper.isEmpty(info.getAttributeName())) {
                throw new IllegalStateException("@Convert placed on @Embeddable must define attributeName");
            }
            infoMap.put(info.getAttributeName(), info);
        }
        final Converts convertsAnnotation = embeddableXClass.getAnnotation(Converts.class);
        if (convertsAnnotation != null) {
            for (final Convert convertAnnotation2 : convertsAnnotation.value()) {
                final AttributeConversionInfo info2 = new AttributeConversionInfo(convertAnnotation2, embeddableXClass);
                if (StringHelper.isEmpty(info2.getAttributeName())) {
                    throw new IllegalStateException("@Converts placed on @Embeddable must define attributeName");
                }
                infoMap.put(info2.getAttributeName(), info2);
            }
        }
    }
    
    private Map<String, AttributeConversionInfo> processAttributeConversions(final XClass embeddableXClass) {
        final Map<String, AttributeConversionInfo> infoMap = new HashMap<String, AttributeConversionInfo>();
        this.processAttributeConversions(embeddableXClass, infoMap);
        return infoMap;
    }
    
    @Override
    protected String normalizeCompositePath(final String attributeName) {
        return this.embeddedAttributeName + "." + attributeName;
    }
    
    @Override
    protected String normalizeCompositePathForLogging(final String attributeName) {
        return this.normalizeCompositePath(attributeName);
    }
    
    @Override
    public void startingProperty(final XProperty property) {
        if (property == null) {
            return;
        }
        final String path = this.embeddedAttributeName + "." + property.getName();
        if (this.attributeConversionInfoMap.containsKey(path)) {
            return;
        }
        final Convert convertAnnotation = property.getAnnotation(Convert.class);
        if (convertAnnotation != null) {
            final AttributeConversionInfo info = new AttributeConversionInfo(convertAnnotation, property);
            this.attributeConversionInfoMap.put(property.getName(), info);
        }
        final Converts convertsAnnotation = property.getAnnotation(Converts.class);
        if (convertsAnnotation != null) {
            for (final Convert convertAnnotation2 : convertsAnnotation.value()) {
                final AttributeConversionInfo info2 = new AttributeConversionInfo(convertAnnotation2, property);
                this.attributeConversionInfoMap.put(property.getName(), info2);
            }
        }
    }
    
    @Override
    protected AttributeConversionInfo locateAttributeConversionInfo(final XProperty property) {
        return this.locateAttributeConversionInfo(property.getName());
    }
    
    @Override
    protected AttributeConversionInfo locateAttributeConversionInfo(final String path) {
        final String embeddedPath = StringHelper.qualifyConditionally(this.embeddedAttributeName, path);
        final AttributeConversionInfo fromParent = this.parent.locateAttributeConversionInfo(embeddedPath);
        if (fromParent != null) {
            return fromParent;
        }
        final AttributeConversionInfo fromEmbedded = this.attributeConversionInfoMap.get(embeddedPath);
        if (fromEmbedded != null) {
            return fromEmbedded;
        }
        return this.attributeConversionInfoMap.get(path);
    }
    
    @Override
    public String getEntityName() {
        return this.component.getComponentClassName();
    }
    
    @Override
    public void addProperty(final Property property, final AnnotatedColumns columns, final XClass declaringClass) {
        if (columns != null) {
            final Table table = columns.getTable();
            if (!table.equals(this.getTable())) {
                if (this.component.getPropertySpan() != 0) {
                    throw new AnnotationException("Embeddable class '" + this.component.getComponentClassName() + "' has properties mapped to two different tables (all properties of the embeddable class must map to the same table)");
                }
                this.component.setTable(table);
            }
        }
        this.addProperty(property, declaringClass);
    }
    
    @Override
    public Join addJoin(final JoinTable joinTable, final boolean noDelayInPkColumnCreation) {
        return this.parent.addJoin(joinTable, noDelayInPkColumnCreation);
    }
    
    @Override
    public Join addJoin(final JoinTable joinTable, final Table table, final boolean noDelayInPkColumnCreation) {
        return this.parent.addJoin(joinTable, table, noDelayInPkColumnCreation);
    }
    
    @Override
    public String getClassName() {
        return this.component.getComponentClassName();
    }
    
    @Override
    public String getEntityOwnerClassName() {
        return this.component.getOwner().getClassName();
    }
    
    public AggregateColumn getAggregateColumn() {
        final AggregateColumn aggregateColumn = this.component.getAggregateColumn();
        return (aggregateColumn != null) ? aggregateColumn : this.component.getParentAggregateColumn();
    }
    
    @Override
    public Table getTable() {
        return this.component.getTable();
    }
    
    @Override
    public void addProperty(final Property prop, final XClass declaringClass) {
        ClassPropertyHolder.handleGenericComponentProperty(prop, this.getContext());
        if (declaringClass != null) {
            final InheritanceState inheritanceState = this.inheritanceStatePerClass.get(declaringClass);
            if (inheritanceState != null && inheritanceState.isEmbeddableSuperclass()) {
                ClassPropertyHolder.addPropertyToMappedSuperclass(prop, declaringClass, this.getContext());
            }
        }
        this.component.addProperty(prop, declaringClass);
    }
    
    @Override
    public KeyValue getIdentifier() {
        return this.component.getOwner().getIdentifier();
    }
    
    @Override
    public boolean isOrWithinEmbeddedId() {
        return this.isOrWithinEmbeddedId;
    }
    
    @Override
    public boolean isWithinElementCollection() {
        return this.isWithinElementCollection;
    }
    
    @Override
    public PersistentClass getPersistentClass() {
        return this.component.getOwner();
    }
    
    @Override
    public boolean isComponent() {
        return true;
    }
    
    @Override
    public boolean isEntity() {
        return false;
    }
    
    @Override
    public void setParentProperty(final String parentProperty) {
        this.component.setParentProperty(parentProperty);
    }
    
    @Override
    public Column[] getOverriddenColumn(final String propertyName) {
        Column[] result = super.getOverriddenColumn(propertyName);
        if (result == null) {
            final String userPropertyName = this.extractUserPropertyName("id", propertyName);
            if (userPropertyName != null) {
                result = super.getOverriddenColumn(userPropertyName);
            }
        }
        if (result == null) {
            final String userPropertyName = this.extractUserPropertyName("_identifierMapper", propertyName);
            if (userPropertyName != null) {
                result = super.getOverriddenColumn(userPropertyName);
            }
        }
        return result;
    }
    
    private String extractUserPropertyName(final String redundantString, final String propertyName) {
        final String className = this.component.getOwner().getClassName();
        final boolean specialCase = propertyName.startsWith(className) && propertyName.length() > className.length() + 2 + redundantString.length() && propertyName.substring(className.length() + 1, className.length() + 1 + redundantString.length()).equals(redundantString);
        if (specialCase) {
            return className + propertyName.substring(className.length() + 1 + redundantString.length());
        }
        return null;
    }
    
    @Override
    public JoinColumn[] getOverriddenJoinColumn(final String propertyName) {
        return super.getOverriddenJoinColumn(propertyName);
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.parent.normalizeCompositePathForLogging(this.embeddedAttributeName);
    }
}
