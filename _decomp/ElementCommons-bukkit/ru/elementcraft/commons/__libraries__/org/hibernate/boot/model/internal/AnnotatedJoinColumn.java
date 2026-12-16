// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ObjectNameNormalizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PrimaryKeyJoinColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JoinFormula;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;

public class AnnotatedJoinColumn extends AnnotatedColumn
{
    private String referencedColumn;
    
    private AnnotatedJoinColumn() {
    }
    
    public void setReferencedColumn(final String referencedColumn) {
        this.referencedColumn = StringHelper.nullIfEmpty(referencedColumn);
    }
    
    public String getReferencedColumn() {
        return this.referencedColumn;
    }
    
    public boolean isReferenceImplicit() {
        return StringHelper.isEmpty(this.referencedColumn);
    }
    
    static AnnotatedJoinColumn buildJoinColumn(final JoinColumn joinColumn, final String mappedBy, final AnnotatedJoinColumns parent, final PropertyHolder propertyHolder, final PropertyData inferredData) {
        final String path = StringHelper.qualify(propertyHolder.getPath(), inferredData.getPropertyName());
        final JoinColumn[] overrides = propertyHolder.getOverriddenJoinColumn(path);
        if (overrides != null) {
            throw new AnnotationException("Property '" + path + "' overrides mapping specified using '@JoinColumnOrFormula'");
        }
        return buildJoinColumn(joinColumn, mappedBy, parent, propertyHolder, inferredData, "");
    }
    
    public static AnnotatedJoinColumn buildJoinFormula(final JoinFormula joinFormula, final AnnotatedJoinColumns parent) {
        final AnnotatedJoinColumn formulaColumn = new AnnotatedJoinColumn();
        formulaColumn.setFormula(joinFormula.value());
        formulaColumn.setReferencedColumn(joinFormula.referencedColumnName());
        formulaColumn.setParent(parent);
        formulaColumn.bind();
        return formulaColumn;
    }
    
    static AnnotatedJoinColumn buildJoinColumn(final JoinColumn joinColumn, final String mappedBy, final AnnotatedJoinColumns parent, final PropertyHolder propertyHolder, final PropertyData inferredData, final String defaultColumnSuffix) {
        if (joinColumn == null) {
            return implicitJoinColumn(parent, inferredData, defaultColumnSuffix);
        }
        if (mappedBy != null) {
            throw new AnnotationException("Association '" + BinderHelper.getRelativePath(propertyHolder, inferredData.getPropertyName()) + "' is 'mappedBy' a different entity and may not explicitly specify the '@JoinColumn'");
        }
        return explicitJoinColumn(joinColumn, parent, inferredData, defaultColumnSuffix);
    }
    
    private static AnnotatedJoinColumn explicitJoinColumn(final JoinColumn joinColumn, final AnnotatedJoinColumns parent, final PropertyData inferredData, final String defaultColumnSuffix) {
        final AnnotatedJoinColumn column = new AnnotatedJoinColumn();
        if (StringHelper.isEmpty(column.getLogicalColumnName()) && StringHelper.isNotEmpty(defaultColumnSuffix)) {
            column.setLogicalColumnName(inferredData.getPropertyName() + defaultColumnSuffix);
        }
        column.setImplicit(false);
        column.setParent(parent);
        column.applyJoinAnnotation(joinColumn, null);
        column.applyColumnDefault(inferredData, parent.getColumns().size());
        column.bind();
        return column;
    }
    
    private static AnnotatedJoinColumn implicitJoinColumn(final AnnotatedJoinColumns parent, final PropertyData inferredData, final String defaultColumnSuffix) {
        final AnnotatedJoinColumn column = new AnnotatedJoinColumn();
        if (StringHelper.isNotEmpty(defaultColumnSuffix)) {
            column.setLogicalColumnName(inferredData.getPropertyName() + defaultColumnSuffix);
            column.setImplicit(false);
        }
        else {
            column.setImplicit(true);
        }
        column.setParent(parent);
        column.applyColumnDefault(inferredData, parent.getColumns().size());
        column.bind();
        return column;
    }
    
    public void applyJoinAnnotation(final JoinColumn joinColumn, final String defaultName) {
        if (joinColumn == null) {
            this.setImplicit(true);
        }
        else {
            this.setImplicit(false);
            if (!joinColumn.columnDefinition().isEmpty()) {
                this.setSqlType(this.getBuildingContext().getObjectNameNormalizer().applyGlobalQuoting(joinColumn.columnDefinition()));
            }
            if (!joinColumn.name().isEmpty()) {
                this.setLogicalColumnName(joinColumn.name());
            }
            this.setNullable(joinColumn.nullable());
            this.setUnique(joinColumn.unique());
            this.setInsertable(joinColumn.insertable());
            this.setUpdatable(joinColumn.updatable());
            this.setReferencedColumn(joinColumn.referencedColumnName());
            if (joinColumn.table().isEmpty()) {
                this.setExplicitTableName("");
            }
            else {
                final Database database = this.getBuildingContext().getMetadataCollector().getDatabase();
                final Identifier logicalIdentifier = database.toIdentifier(joinColumn.table());
                final Identifier physicalIdentifier = this.getBuildingContext().getBuildingOptions().getPhysicalNamingStrategy().toPhysicalTableName(logicalIdentifier, database.getJdbcEnvironment());
                this.setExplicitTableName(physicalIdentifier.render(database.getDialect()));
            }
        }
    }
    
    public static AnnotatedJoinColumn buildInheritanceJoinColumn(final PrimaryKeyJoinColumn primaryKeyJoinColumn, final JoinColumn joinColumn, final Value identifier, final AnnotatedJoinColumns parent, final MetadataBuildingContext context) {
        final String defaultColumnName = context.getMetadataCollector().getLogicalColumnName(identifier.getTable(), identifier.getColumns().get(0).getQuotedName());
        return (primaryKeyJoinColumn != null || joinColumn != null) ? buildExplicitInheritanceJoinColumn(primaryKeyJoinColumn, joinColumn, parent, context, defaultColumnName) : buildImplicitInheritanceJoinColumn(parent, context, defaultColumnName);
    }
    
    private static AnnotatedJoinColumn buildExplicitInheritanceJoinColumn(final PrimaryKeyJoinColumn primaryKeyJoinColumn, final JoinColumn joinColumn, final AnnotatedJoinColumns parent, final MetadataBuildingContext context, final String defaultColumnName) {
        String columnName;
        String columnDefinition;
        String referencedColumnName;
        if (primaryKeyJoinColumn != null) {
            columnName = primaryKeyJoinColumn.name();
            columnDefinition = primaryKeyJoinColumn.columnDefinition();
            referencedColumnName = primaryKeyJoinColumn.referencedColumnName();
        }
        else {
            columnName = joinColumn.name();
            columnDefinition = joinColumn.columnDefinition();
            referencedColumnName = joinColumn.referencedColumnName();
        }
        final ObjectNameNormalizer normalizer = context.getObjectNameNormalizer();
        final String columnDef = columnDefinition.isEmpty() ? null : normalizer.toDatabaseIdentifierText(columnDefinition);
        final String logicalColumnName = columnName.isEmpty() ? normalizer.normalizeIdentifierQuotingAsString(defaultColumnName) : normalizer.normalizeIdentifierQuotingAsString(columnName);
        final AnnotatedJoinColumn column = new AnnotatedJoinColumn();
        column.setSqlType(columnDef);
        column.setLogicalColumnName(logicalColumnName);
        column.setReferencedColumn(referencedColumnName);
        column.setImplicit(false);
        column.setNullable(false);
        column.setParent(parent);
        column.bind();
        return column;
    }
    
    private static AnnotatedJoinColumn buildImplicitInheritanceJoinColumn(final AnnotatedJoinColumns parent, final MetadataBuildingContext context, final String defaultColumnName) {
        final AnnotatedJoinColumn column = new AnnotatedJoinColumn();
        final ObjectNameNormalizer normalizer = context.getObjectNameNormalizer();
        column.setLogicalColumnName(normalizer.normalizeIdentifierQuotingAsString(defaultColumnName));
        column.setImplicit(true);
        column.setNullable(false);
        column.setParent(parent);
        column.bind();
        return column;
    }
    
    public static void checkIfJoinColumn(final Object columns, final PropertyHolder holder, final PropertyData property) {
        if (!(columns instanceof AnnotatedJoinColumn[])) {
            throw new AnnotationException("Property '" + BinderHelper.getRelativePath(holder, property.getPropertyName()) + "' is an association and may not use '@Column' to specify column mappings (use '@JoinColumn' instead)");
        }
    }
    
    public void copyReferencedStructureAndCreateDefaultJoinColumns(final PersistentClass referencedEntity, final SimpleValue referencedValue, final SimpleValue value) {
        if (!this.isNameDeferred()) {
            throw new AssertionFailure("Building implicit column but the column is not implicit");
        }
        for (final Column synthCol : referencedValue.getColumns()) {
            this.linkValueUsingDefaultColumnNaming(synthCol, referencedEntity, value);
        }
        this.setMappingColumn(null);
    }
    
    public void linkValueUsingDefaultColumnNaming(final Column referencedColumn, final PersistentClass referencedEntity, final SimpleValue value) {
        final int columnIndex = this.getParent().getJoinColumns().indexOf(this);
        this.linkValueUsingDefaultColumnNaming(columnIndex, referencedColumn, referencedEntity, value);
    }
    
    public void linkValueUsingDefaultColumnNaming(final int columnIndex, final Column referencedColumn, final PersistentClass referencedEntity, final SimpleValue value) {
        final String logicalReferencedColumn = this.getBuildingContext().getMetadataCollector().getLogicalColumnName(referencedEntity.getTable(), referencedColumn.getQuotedName());
        final String columnName = this.defaultColumnName(columnIndex, referencedEntity, logicalReferencedColumn);
        this.setLogicalColumnName(columnName);
        this.setImplicit(true);
        this.setReferencedColumn(logicalReferencedColumn);
        final Column mappingColumn = this.getMappingColumn();
        this.initMappingColumn(columnName, null, referencedColumn.getLength(), referencedColumn.getPrecision(), referencedColumn.getScale(), referencedColumn.getTemporalPrecision(), referencedColumn.getArrayLength(), mappingColumn != null && mappingColumn.isNullable(), referencedColumn.getSqlType(), mappingColumn != null && mappingColumn.isUnique(), false);
        this.linkWithValue(value);
    }
    
    private String defaultColumnName(final int columnIndex, final PersistentClass referencedEntity, final String logicalReferencedColumn) {
        final AnnotatedJoinColumns parent = this.getParent();
        if (parent.hasMapsId()) {
            final Column column = parent.resolveMapsId().getValue().getColumns().get(columnIndex);
            if (column.isExplicit()) {
                throw new AnnotationException("Association '" + parent.getPropertyName() + "' in entity '" + parent.getPropertyHolder().getEntityName() + "' is annotated '@MapsId' but refers to a property '" + parent.getMapsId() + "' which has an explicit column mapping");
            }
        }
        return parent.buildDefaultColumnName(referencedEntity, logicalReferencedColumn);
    }
    
    public void addDefaultJoinColumnName(final PersistentClass referencedEntity, final String logicalReferencedColumn) {
        final String columnName = this.getParent().buildDefaultColumnName(referencedEntity, logicalReferencedColumn);
        this.getMappingColumn().setName(columnName);
        this.setLogicalColumnName(columnName);
    }
    
    public void linkValueUsingAColumnCopy(final Column column, final SimpleValue value) {
        this.initMappingColumn(column.getQuotedName(), null, column.getLength(), column.getPrecision(), column.getScale(), column.getTemporalPrecision(), column.getArrayLength(), this.getMappingColumn().isNullable(), column.getSqlType(), this.getMappingColumn().isUnique(), false);
        this.linkWithValue(value);
    }
    
    @Override
    protected void addColumnBinding(final SimpleValue value) {
        if (!this.getParent().hasMappedBy()) {
            final boolean isLogicalColumnQuoted = StringHelper.isQuoted(this.getLogicalColumnName());
            final ObjectNameNormalizer normalizer = this.getBuildingContext().getObjectNameNormalizer();
            final String logicalColumnName = normalizer.normalizeIdentifierQuotingAsString(this.getLogicalColumnName());
            final String referencedColumn = normalizer.normalizeIdentifierQuotingAsString(this.getReferencedColumn());
            final String unquotedLogColName = StringHelper.unquote(logicalColumnName);
            final String unquotedRefColumn = StringHelper.unquote(referencedColumn);
            final String collectionColName = StringHelper.isNotEmpty(unquotedLogColName) ? unquotedLogColName : (this.getParent().getPropertyName() + "_" + unquotedRefColumn);
            final InFlightMetadataCollector collector = this.getBuildingContext().getMetadataCollector();
            final String logicalCollectionColumnName = collector.getDatabase().getJdbcEnvironment().getIdentifierHelper().toIdentifier(collectionColName, isLogicalColumnQuoted).render();
            collector.addColumnNameBinding(value.getTable(), logicalCollectionColumnName, this.getMappingColumn());
        }
    }
    
    public void overrideFromReferencedColumnIfNecessary(final Column column) {
        final Column mappingColumn = this.getMappingColumn();
        if (mappingColumn != null) {
            if (StringHelper.isEmpty(this.sqlType)) {
                mappingColumn.setSqlType(this.sqlType = column.getSqlType());
            }
            mappingColumn.setLength(column.getLength());
            mappingColumn.setPrecision(column.getPrecision());
            mappingColumn.setScale(column.getScale());
            mappingColumn.setArrayLength(column.getArrayLength());
        }
    }
    
    @Override
    public void redefineColumnName(final String columnName, final String propertyName, final boolean applyNamingStrategy) {
        super.redefineColumnName(columnName, null, applyNamingStrategy);
    }
    
    static AnnotatedJoinColumn buildImplicitJoinTableJoinColumn(final AnnotatedJoinColumns parent, final PropertyHolder propertyHolder, final PropertyData inferredData) {
        final AnnotatedJoinColumn column = new AnnotatedJoinColumn();
        column.setImplicit(true);
        column.setParent(parent);
        column.bind();
        column.setNullable(false);
        return column;
    }
    
    static AnnotatedJoinColumn buildExplicitJoinTableJoinColumn(final AnnotatedJoinColumns parent, final PropertyHolder propertyHolder, final PropertyData inferredData, final JoinColumn joinColumn) {
        final AnnotatedJoinColumn column = new AnnotatedJoinColumn();
        column.setImplicit(true);
        column.setParent(parent);
        column.applyJoinAnnotation(joinColumn, inferredData.getPropertyName());
        column.bind();
        column.setNullable(false);
        return column;
    }
    
    @Override
    public String toString() {
        final StringBuilder string = new StringBuilder();
        string.append(this.getClass().getSimpleName()).append("(");
        if (StringHelper.isNotEmpty(this.getLogicalColumnName())) {
            string.append("column='").append(this.getLogicalColumnName()).append("',");
        }
        if (StringHelper.isNotEmpty(this.referencedColumn)) {
            string.append("referencedColumn='").append(this.referencedColumn).append("',");
        }
        if (string.charAt() == ',') {
            string.setLength();
        }
        string.append(")");
        return string.toString();
    }
    
    @Override
    public AnnotatedJoinColumns getParent() {
        return (AnnotatedJoinColumns)super.getParent();
    }
    
    @Override
    public void setParent(final AnnotatedColumns parent) {
        if (!(parent instanceof AnnotatedJoinColumns)) {
            throw new UnsupportedOperationException("wrong kind of parent");
        }
        super.setParent(parent);
    }
    
    public void setParent(final AnnotatedJoinColumns parent) {
        super.setParent(parent);
    }
}
