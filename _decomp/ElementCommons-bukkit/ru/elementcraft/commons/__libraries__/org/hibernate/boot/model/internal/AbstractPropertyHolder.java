// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AssociationOverrides;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AssociationOverride;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ColumnTransformers;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitBasicColumnNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TimeZoneColumn;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeOverrides;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeOverride;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embeddable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.ClassBasedConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinTable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ColumnTransformer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public abstract class AbstractPropertyHolder implements PropertyHolder
{
    private static final Logger log;
    protected AbstractPropertyHolder parent;
    private Map<String, Column[]> holderColumnOverride;
    private Map<String, Column[]> currentPropertyColumnOverride;
    private Map<String, ColumnTransformer> holderColumnTransformerOverride;
    private Map<String, ColumnTransformer> currentPropertyColumnTransformerOverride;
    private Map<String, JoinColumn[]> holderJoinColumnOverride;
    private Map<String, JoinColumn[]> currentPropertyJoinColumnOverride;
    private Map<String, JoinTable> holderJoinTableOverride;
    private Map<String, JoinTable> currentPropertyJoinTableOverride;
    private Map<String, ForeignKey> holderForeignKeyOverride;
    private Map<String, ForeignKey> currentPropertyForeignKeyOverride;
    private final String path;
    private final MetadataBuildingContext context;
    private Boolean isInIdClass;
    
    AbstractPropertyHolder(final String path, final PropertyHolder parent, final XClass clazzToProcess, final MetadataBuildingContext context) {
        this.path = path;
        this.parent = (AbstractPropertyHolder)parent;
        this.context = context;
        this.buildHierarchyColumnOverride(clazzToProcess);
    }
    
    protected abstract String normalizeCompositePathForLogging(final String p0);
    
    protected abstract String normalizeCompositePath(final String p0);
    
    protected abstract AttributeConversionInfo locateAttributeConversionInfo(final XProperty p0);
    
    protected abstract AttributeConversionInfo locateAttributeConversionInfo(final String p0);
    
    @Override
    public ConverterDescriptor resolveAttributeConverterDescriptor(final XProperty property) {
        final AttributeConversionInfo info = this.locateAttributeConversionInfo(property);
        if (info != null) {
            if (info.isConversionDisabled()) {
                return null;
            }
            try {
                return this.makeAttributeConverterDescriptor(info);
            }
            catch (final Exception e) {
                throw this.buildExceptionFromInstantiationError(info, e);
            }
        }
        AbstractPropertyHolder.log.debugf("Attempting to locate auto-apply AttributeConverter for property [%s:%s]", this.path, property.getName());
        return this.context.getMetadataCollector().getConverterRegistry().getAttributeConverterAutoApplyHandler().findAutoApplyConverterForAttribute(property, this.context);
    }
    
    protected IllegalStateException buildExceptionFromInstantiationError(final AttributeConversionInfo info, final Exception e) {
        if (Void.TYPE.equals(info.getConverterClass())) {
            return new IllegalStateException("Unable to instantiate AttributeConverter: you left @Convert.converter to its default value void.", e);
        }
        return new IllegalStateException(String.format("Unable to instantiate AttributeConverter [%s]", info.getConverterClass().getName()), e);
    }
    
    protected ConverterDescriptor makeAttributeConverterDescriptor(final AttributeConversionInfo conversion) {
        try {
            return new ClassBasedConverterDescriptor(conversion.getConverterClass(), false, this.context.getBootstrapContext().getClassmateContext());
        }
        catch (final Exception e) {
            throw new AnnotationException("Unable to create AttributeConverter instance", e);
        }
    }
    
    @Override
    public boolean isInIdClass() {
        if (this.isInIdClass != null) {
            return this.isInIdClass;
        }
        return this.parent != null && this.parent.isInIdClass();
    }
    
    @Override
    public void setInIdClass(final Boolean isInIdClass) {
        this.isInIdClass = isInIdClass;
    }
    
    @Override
    public String getPath() {
        return this.path;
    }
    
    protected MetadataBuildingContext getContext() {
        return this.context;
    }
    
    protected void setCurrentProperty(final XProperty property) {
        if (property == null) {
            this.currentPropertyColumnOverride = null;
            this.currentPropertyColumnTransformerOverride = null;
            this.currentPropertyJoinColumnOverride = null;
            this.currentPropertyJoinTableOverride = null;
            this.currentPropertyForeignKeyOverride = null;
        }
        else {
            this.currentPropertyColumnOverride = buildColumnOverride(property, this.getPath(), this.context);
            if (this.currentPropertyColumnOverride.isEmpty()) {
                this.currentPropertyColumnOverride = null;
            }
            this.currentPropertyColumnTransformerOverride = buildColumnTransformerOverride(property);
            if (this.currentPropertyColumnTransformerOverride.isEmpty()) {
                this.currentPropertyColumnTransformerOverride = null;
            }
            this.currentPropertyJoinColumnOverride = buildJoinColumnOverride(property, this.getPath());
            if (this.currentPropertyJoinColumnOverride.isEmpty()) {
                this.currentPropertyJoinColumnOverride = null;
            }
            this.currentPropertyJoinTableOverride = buildJoinTableOverride(property, this.getPath());
            if (this.currentPropertyJoinTableOverride.isEmpty()) {
                this.currentPropertyJoinTableOverride = null;
            }
            this.currentPropertyForeignKeyOverride = buildForeignKeyOverride(property, this.getPath());
            if (this.currentPropertyForeignKeyOverride.isEmpty()) {
                this.currentPropertyForeignKeyOverride = null;
            }
        }
    }
    
    @Override
    public Column[] getOverriddenColumn(final String propertyName) {
        Column[] result = this.getExactOverriddenColumn(propertyName);
        if (result == null && propertyName.contains(".collection&&element.")) {
            result = this.getExactOverriddenColumn(propertyName.replace(".collection&&element.", "."));
        }
        return result;
    }
    
    @Override
    public ColumnTransformer getOverriddenColumnTransformer(final String logicalColumnName) {
        ColumnTransformer override = null;
        if (this.parent != null) {
            override = this.parent.getOverriddenColumnTransformer(logicalColumnName);
        }
        if (override == null && this.currentPropertyColumnTransformerOverride != null) {
            override = this.currentPropertyColumnTransformerOverride.get(logicalColumnName);
        }
        if (override == null && this.holderColumnTransformerOverride != null) {
            override = this.holderColumnTransformerOverride.get(logicalColumnName);
        }
        return override;
    }
    
    private Column[] getExactOverriddenColumn(final String propertyName) {
        Column[] override = null;
        if (this.parent != null) {
            override = this.parent.getExactOverriddenColumn(propertyName);
        }
        if (override == null && this.currentPropertyColumnOverride != null) {
            override = this.currentPropertyColumnOverride.get(propertyName);
        }
        if (override == null && this.holderColumnOverride != null) {
            override = this.holderColumnOverride.get(propertyName);
        }
        return override;
    }
    
    @Override
    public JoinColumn[] getOverriddenJoinColumn(final String propertyName) {
        JoinColumn[] result = this.getExactOverriddenJoinColumn(propertyName);
        if (result == null && propertyName.contains(".collection&&element.")) {
            result = this.getExactOverriddenJoinColumn(propertyName.replace(".collection&&element.", "."));
        }
        return result;
    }
    
    private JoinColumn[] getExactOverriddenJoinColumn(final String propertyName) {
        JoinColumn[] override = null;
        if (this.parent != null) {
            override = this.parent.getExactOverriddenJoinColumn(propertyName);
        }
        if (override == null && this.currentPropertyJoinColumnOverride != null) {
            override = this.currentPropertyJoinColumnOverride.get(propertyName);
        }
        if (override == null && this.holderJoinColumnOverride != null) {
            override = this.holderJoinColumnOverride.get(propertyName);
        }
        return override;
    }
    
    @Override
    public ForeignKey getOverriddenForeignKey(final String propertyName) {
        ForeignKey result = this.getExactOverriddenForeignKey(propertyName);
        if (result == null && propertyName.contains(".collection&&element.")) {
            result = this.getExactOverriddenForeignKey(propertyName.replace(".collection&&element.", "."));
        }
        return result;
    }
    
    private ForeignKey getExactOverriddenForeignKey(final String propertyName) {
        ForeignKey override = null;
        if (this.parent != null) {
            override = this.parent.getExactOverriddenForeignKey(propertyName);
        }
        if (override == null && this.currentPropertyForeignKeyOverride != null) {
            override = this.currentPropertyForeignKeyOverride.get(propertyName);
        }
        if (override == null && this.holderForeignKeyOverride != null) {
            override = this.holderForeignKeyOverride.get(propertyName);
        }
        return override;
    }
    
    @Override
    public JoinTable getJoinTable(final XProperty property) {
        final String propertyName = StringHelper.qualify(this.getPath(), property.getName());
        JoinTable result = this.getOverriddenJoinTable(propertyName);
        if (result == null) {
            result = property.getAnnotation(JoinTable.class);
        }
        return result;
    }
    
    public JoinTable getOverriddenJoinTable(final String propertyName) {
        JoinTable result = this.getExactOverriddenJoinTable(propertyName);
        if (result == null && propertyName.contains(".collection&&element.")) {
            result = this.getExactOverriddenJoinTable(propertyName.replace(".collection&&element.", "."));
        }
        return result;
    }
    
    private JoinTable getExactOverriddenJoinTable(final String propertyName) {
        JoinTable override = null;
        if (this.parent != null) {
            override = this.parent.getExactOverriddenJoinTable(propertyName);
        }
        if (override == null && this.currentPropertyJoinTableOverride != null) {
            override = this.currentPropertyJoinTableOverride.get(propertyName);
        }
        if (override == null && this.holderJoinTableOverride != null) {
            override = this.holderJoinTableOverride.get(propertyName);
        }
        return override;
    }
    
    private void buildHierarchyColumnOverride(final XClass element) {
        XClass current = element;
        Map<String, Column[]> columnOverride = new HashMap<String, Column[]>();
        Map<String, ColumnTransformer> columnTransformerOverride = new HashMap<String, ColumnTransformer>();
        Map<String, JoinColumn[]> joinColumnOverride = new HashMap<String, JoinColumn[]>();
        Map<String, JoinTable> joinTableOverride = new HashMap<String, JoinTable>();
        Map<String, ForeignKey> foreignKeyOverride = new HashMap<String, ForeignKey>();
        for (XClass objectClass = this.context.getBootstrapContext().getReflectionManager().toXClass(Object.class); current != null && !objectClass.equals(current); current = current.getSuperclass()) {
            if (current.isAnnotationPresent(Entity.class) || current.isAnnotationPresent(MappedSuperclass.class) || current.isAnnotationPresent(Embeddable.class)) {
                final Map<String, Column[]> currentOverride = buildColumnOverride(current, this.getPath(), this.context);
                final Map<String, ColumnTransformer> currentTransformerOverride = buildColumnTransformerOverride(current);
                final Map<String, JoinColumn[]> currentJoinOverride = buildJoinColumnOverride(current, this.getPath());
                final Map<String, JoinTable> currentJoinTableOverride = buildJoinTableOverride(current, this.getPath());
                final Map<String, ForeignKey> currentForeignKeyOverride = buildForeignKeyOverride(current, this.getPath());
                currentOverride.putAll(columnOverride);
                currentTransformerOverride.putAll(columnTransformerOverride);
                currentJoinOverride.putAll(joinColumnOverride);
                currentJoinTableOverride.putAll(joinTableOverride);
                currentForeignKeyOverride.putAll(foreignKeyOverride);
                columnOverride = currentOverride;
                columnTransformerOverride = currentTransformerOverride;
                joinColumnOverride = currentJoinOverride;
                joinTableOverride = currentJoinTableOverride;
                foreignKeyOverride = currentForeignKeyOverride;
            }
        }
        this.holderColumnOverride = (columnOverride.isEmpty() ? null : columnOverride);
        this.holderColumnTransformerOverride = (columnTransformerOverride.isEmpty() ? null : columnTransformerOverride);
        this.holderJoinColumnOverride = (joinColumnOverride.isEmpty() ? null : joinColumnOverride);
        this.holderJoinTableOverride = (joinTableOverride.isEmpty() ? null : joinTableOverride);
        this.holderForeignKeyOverride = (foreignKeyOverride.isEmpty() ? null : foreignKeyOverride);
    }
    
    private static Map<String, Column[]> buildColumnOverride(final XAnnotatedElement element, final String path, final MetadataBuildingContext context) {
        final Map<String, Column[]> columnOverride = new HashMap<String, Column[]>();
        if (element != null) {
            final AttributeOverride singleOverride = element.getAnnotation(AttributeOverride.class);
            final AttributeOverrides multipleOverrides = element.getAnnotation(AttributeOverrides.class);
            AttributeOverride[] overrides;
            if (singleOverride != null) {
                overrides = new AttributeOverride[] { singleOverride };
            }
            else if (multipleOverrides != null) {
                overrides = multipleOverrides.value();
            }
            else {
                overrides = null;
            }
            if (overrides != null) {
                final Map<String, List<Column>> columnOverrideList = new HashMap<String, List<Column>>();
                for (final AttributeOverride depAttr : overrides) {
                    final String qualifiedName = StringHelper.qualify(path, depAttr.name());
                    if (columnOverrideList.containsKey(qualifiedName)) {
                        columnOverrideList.get(qualifiedName).add(depAttr.column());
                    }
                    else {
                        final List<Column> list = new ArrayList<Column>();
                        list.add(depAttr.column());
                        columnOverrideList.put(qualifiedName, list);
                    }
                }
                for (final Map.Entry<String, List<Column>> entry : columnOverrideList.entrySet()) {
                    columnOverride.put(entry.getKey(), (Column[])entry.getValue().toArray(new Column[0]));
                }
            }
            else if (TimeZoneStorageHelper.useColumnForTimeZoneStorage(element, context)) {
                final Column column = createTemporalColumn(element, path, context);
                if (TimeZoneStorageHelper.isOffsetTimeClass(element)) {
                    columnOverride.put(path + ".utcTime", new Column[] { column });
                }
                else {
                    columnOverride.put(path + ".instant", new Column[] { column });
                }
                final Column offsetColumn = createTimeZoneColumn(element, column);
                columnOverride.put(path + ".zoneOffset", new Column[] { offsetColumn });
            }
        }
        return columnOverride;
    }
    
    private static Column createTimeZoneColumn(final XAnnotatedElement element, final Column column) {
        final TimeZoneColumn timeZoneColumn = element.getAnnotation(TimeZoneColumn.class);
        if (timeZoneColumn != null) {
            return new ColumnImpl(timeZoneColumn.name(), false, column.nullable(), timeZoneColumn.insertable(), timeZoneColumn.updatable(), timeZoneColumn.columnDefinition(), timeZoneColumn.table(), 0);
        }
        return new ColumnImpl(column.name() + "_tz", false, column.nullable(), column.insertable(), column.updatable(), "", column.table(), 0);
    }
    
    private static Column createTemporalColumn(final XAnnotatedElement element, final String path, final MetadataBuildingContext context) {
        final Column annotatedColumn = element.getAnnotation(Column.class);
        int precision;
        if (annotatedColumn != null) {
            if (!annotatedColumn.name().isEmpty()) {
                return annotatedColumn;
            }
            precision = annotatedColumn.precision();
        }
        else {
            precision = 0;
        }
        final Identifier implicitName = context.getObjectNameNormalizer().normalizeIdentifierQuoting(context.getBuildingOptions().getImplicitNamingStrategy().determineBasicColumnName(new ImplicitBasicColumnNameSource() {
            final AttributePath attributePath = AttributePath.parse(path);
            
            @Override
            public AttributePath getAttributePath() {
                return this.attributePath;
            }
            
            @Override
            public boolean isCollectionElement() {
                return false;
            }
            
            @Override
            public MetadataBuildingContext getBuildingContext() {
                return context;
            }
        }));
        return new ColumnImpl(implicitName.getText(), false, true, true, true, "", "", precision);
    }
    
    private static Map<String, ColumnTransformer> buildColumnTransformerOverride(final XAnnotatedElement element) {
        final Map<String, ColumnTransformer> columnOverride = new HashMap<String, ColumnTransformer>();
        if (element != null) {
            final ColumnTransformer singleOverride = element.getAnnotation(ColumnTransformer.class);
            final ColumnTransformers multipleOverrides = element.getAnnotation(ColumnTransformers.class);
            ColumnTransformer[] overrides;
            if (singleOverride != null) {
                overrides = new ColumnTransformer[] { singleOverride };
            }
            else if (multipleOverrides != null) {
                overrides = multipleOverrides.value();
            }
            else {
                overrides = null;
            }
            if (overrides != null) {
                for (final ColumnTransformer depAttr : overrides) {
                    columnOverride.put(depAttr.forColumn(), depAttr);
                }
            }
        }
        return columnOverride;
    }
    
    private static Map<String, JoinColumn[]> buildJoinColumnOverride(final XAnnotatedElement element, final String path) {
        final Map<String, JoinColumn[]> columnOverride = new HashMap<String, JoinColumn[]>();
        if (element != null) {
            final AssociationOverride[] overrides = buildAssociationOverrides(element, path);
            if (overrides != null) {
                for (final AssociationOverride depAttr : overrides) {
                    columnOverride.put(StringHelper.qualify(path, depAttr.name()), depAttr.joinColumns());
                }
            }
        }
        return columnOverride;
    }
    
    private static Map<String, ForeignKey> buildForeignKeyOverride(final XAnnotatedElement element, final String path) {
        final Map<String, ForeignKey> foreignKeyOverride = new HashMap<String, ForeignKey>();
        if (element != null) {
            final AssociationOverride[] overrides = buildAssociationOverrides(element, path);
            if (overrides != null) {
                for (final AssociationOverride depAttr : overrides) {
                    foreignKeyOverride.put(StringHelper.qualify(path, depAttr.name()), depAttr.foreignKey());
                }
            }
        }
        return foreignKeyOverride;
    }
    
    private static AssociationOverride[] buildAssociationOverrides(final XAnnotatedElement element, final String path) {
        final AssociationOverride singleOverride = element.getAnnotation(AssociationOverride.class);
        final AssociationOverrides pluralOverrides = element.getAnnotation(AssociationOverrides.class);
        AssociationOverride[] overrides;
        if (singleOverride != null) {
            overrides = new AssociationOverride[] { singleOverride };
        }
        else if (pluralOverrides != null) {
            overrides = pluralOverrides.value();
        }
        else {
            overrides = null;
        }
        return overrides;
    }
    
    private static Map<String, JoinTable> buildJoinTableOverride(final XAnnotatedElement element, final String path) {
        final Map<String, JoinTable> tableOverride = new HashMap<String, JoinTable>();
        if (element != null) {
            final AssociationOverride[] overrides = buildAssociationOverrides(element, path);
            if (overrides != null) {
                for (final AssociationOverride depAttr : overrides) {
                    if (depAttr.joinColumns().length == 0) {
                        tableOverride.put(StringHelper.qualify(path, depAttr.name()), depAttr.joinTable());
                    }
                }
            }
        }
        return tableOverride;
    }
    
    @Override
    public void setParentProperty(final String parentProperty) {
        throw new AssertionFailure("Setting the parent property to a non component");
    }
    
    static {
        log = CoreLogging.logger(AbstractPropertyHolder.class);
    }
    
    private static class ColumnImpl implements Column
    {
        private final String name;
        private final boolean unique;
        private final boolean nullable;
        private final boolean insertable;
        private final boolean updatable;
        private final String columnDefinition;
        private final String table;
        private final int precision;
        
        private ColumnImpl(final String name, final boolean unique, final boolean nullable, final boolean insertable, final boolean updatable, final String columnDefinition, final String table, final int precision) {
            this.name = name;
            this.unique = unique;
            this.nullable = nullable;
            this.insertable = insertable;
            this.updatable = updatable;
            this.columnDefinition = columnDefinition;
            this.table = table;
            this.precision = precision;
        }
        
        @Override
        public String name() {
            return this.name;
        }
        
        @Override
        public boolean unique() {
            return this.unique;
        }
        
        @Override
        public boolean nullable() {
            return this.nullable;
        }
        
        @Override
        public boolean insertable() {
            return this.insertable;
        }
        
        @Override
        public boolean updatable() {
            return this.updatable;
        }
        
        @Override
        public String columnDefinition() {
            return this.columnDefinition;
        }
        
        @Override
        public String table() {
            return this.table;
        }
        
        @Override
        public int length() {
            return 255;
        }
        
        @Override
        public int precision() {
            return this.precision;
        }
        
        @Override
        public int scale() {
            return 0;
        }
        
        @Override
        public Class<? extends Annotation> annotationType() {
            return Column.class;
        }
    }
}
