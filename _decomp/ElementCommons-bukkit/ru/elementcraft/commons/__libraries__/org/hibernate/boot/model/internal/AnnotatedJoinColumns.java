// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.EntityNaming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitPrimaryKeyJoinColumnNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitJoinColumnNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.RecoverableException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JoinFormula;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JoinColumnOrFormula;
import java.util.ArrayList;
import java.util.List;

public class AnnotatedJoinColumns extends AnnotatedColumns
{
    private final List<AnnotatedJoinColumn> columns;
    private String propertyName;
    private String mappedBy;
    private String mapsId;
    private String mappedByPropertyName;
    private String mappedByTableName;
    private String mappedByEntityName;
    private boolean elementCollection;
    private String manyToManyOwnerSideEntityName;
    
    public AnnotatedJoinColumns() {
        this.columns = new ArrayList<AnnotatedJoinColumn>();
    }
    
    public static AnnotatedJoinColumns buildJoinColumnsOrFormulas(final JoinColumnOrFormula[] joinColumnOrFormulas, final String mappedBy, final Map<String, Join> joins, final PropertyHolder propertyHolder, final PropertyData inferredData, final MetadataBuildingContext context) {
        final AnnotatedJoinColumns parent = new AnnotatedJoinColumns();
        parent.setBuildingContext(context);
        parent.setJoins(joins);
        parent.setPropertyHolder(propertyHolder);
        parent.setPropertyName(BinderHelper.getRelativePath(propertyHolder, inferredData.getPropertyName()));
        parent.setMappedBy(mappedBy);
        for (final JoinColumnOrFormula columnOrFormula : joinColumnOrFormulas) {
            final JoinFormula formula = columnOrFormula.formula();
            final JoinColumn column = columnOrFormula.column();
            final String annotationString = formula.value();
            if (StringHelper.isNotEmpty(annotationString)) {
                AnnotatedJoinColumn.buildJoinFormula(formula, parent);
            }
            else {
                AnnotatedJoinColumn.buildJoinColumn(column, mappedBy, parent, propertyHolder, inferredData);
            }
        }
        return parent;
    }
    
    static AnnotatedJoinColumns buildJoinColumnsWithFormula(final JoinFormula joinFormula, final Map<String, Join> secondaryTables, final PropertyHolder propertyHolder, final PropertyData inferredData, final MetadataBuildingContext context) {
        final AnnotatedJoinColumns joinColumns = new AnnotatedJoinColumns();
        joinColumns.setBuildingContext(context);
        joinColumns.setJoins(secondaryTables);
        joinColumns.setPropertyHolder(propertyHolder);
        joinColumns.setPropertyName(BinderHelper.getRelativePath(propertyHolder, inferredData.getPropertyName()));
        AnnotatedJoinColumn.buildJoinFormula(joinFormula, joinColumns);
        return joinColumns;
    }
    
    public static AnnotatedJoinColumns buildJoinColumns(final JoinColumn[] joinColumns, final String mappedBy, final Map<String, Join> joins, final PropertyHolder propertyHolder, final PropertyData inferredData, final MetadataBuildingContext buildingContext) {
        return buildJoinColumnsWithDefaultColumnSuffix(joinColumns, mappedBy, joins, propertyHolder, inferredData, "", buildingContext);
    }
    
    public static AnnotatedJoinColumns buildJoinColumnsWithDefaultColumnSuffix(final JoinColumn[] joinColumns, final String mappedBy, final Map<String, Join> joins, final PropertyHolder propertyHolder, final PropertyData inferredData, final String defaultColumnSuffix, final MetadataBuildingContext context) {
        assert !mappedBy.isEmpty();
        final String propertyName = inferredData.getPropertyName();
        final String path = StringHelper.qualify(propertyHolder.getPath(), propertyName);
        final JoinColumn[] overriddes = propertyHolder.getOverriddenJoinColumn(path);
        final JoinColumn[] actualColumns = (overriddes == null) ? joinColumns : overriddes;
        final AnnotatedJoinColumns parent = new AnnotatedJoinColumns();
        parent.setBuildingContext(context);
        parent.setJoins(joins);
        parent.setPropertyHolder(propertyHolder);
        parent.setPropertyName(BinderHelper.getRelativePath(propertyHolder, propertyName));
        parent.setMappedBy(mappedBy);
        if (actualColumns == null || actualColumns.length == 0) {
            AnnotatedJoinColumn.buildJoinColumn(null, mappedBy, parent, propertyHolder, inferredData, defaultColumnSuffix);
        }
        else {
            parent.setMappedBy(mappedBy);
            for (final JoinColumn actualColumn : actualColumns) {
                AnnotatedJoinColumn.buildJoinColumn(actualColumn, mappedBy, parent, propertyHolder, inferredData, defaultColumnSuffix);
            }
        }
        return parent;
    }
    
    public static AnnotatedJoinColumns buildJoinTableJoinColumns(final JoinColumn[] joinColumns, final Map<String, Join> secondaryTables, final PropertyHolder propertyHolder, final PropertyData inferredData, final String mappedBy, final MetadataBuildingContext context) {
        final AnnotatedJoinColumns parent = new AnnotatedJoinColumns();
        parent.setBuildingContext(context);
        parent.setJoins(secondaryTables);
        parent.setPropertyHolder(propertyHolder);
        parent.setPropertyName(BinderHelper.getRelativePath(propertyHolder, inferredData.getPropertyName()));
        parent.setMappedBy(mappedBy);
        if (joinColumns == null) {
            AnnotatedJoinColumn.buildImplicitJoinTableJoinColumn(parent, propertyHolder, inferredData);
        }
        else {
            for (final JoinColumn joinColumn : joinColumns) {
                AnnotatedJoinColumn.buildExplicitJoinTableJoinColumn(parent, propertyHolder, inferredData, joinColumn);
            }
        }
        return parent;
    }
    
    Property resolveMapsId() {
        final PersistentClass persistentClass = this.getPropertyHolder().getPersistentClass();
        final KeyValue identifier = persistentClass.getIdentifier();
        try {
            if (identifier instanceof Component) {
                final Component embeddedIdType = (Component)identifier;
                return embeddedIdType.getProperty(this.getMapsId());
            }
            return persistentClass.getProperty(this.getMapsId());
        }
        catch (final MappingException me) {
            throw new AnnotationException("Identifier field '" + this.getMapsId() + "' named in '@MapsId' does not exist in entity '" + persistentClass.getEntityName(), (Throwable)me);
        }
    }
    
    public List<AnnotatedJoinColumn> getJoinColumns() {
        return this.columns;
    }
    
    @Override
    public void addColumn(final AnnotatedColumn child) {
        if (!(child instanceof AnnotatedJoinColumn)) {
            throw new AssertionFailure("wrong sort of column");
        }
        this.addColumn((AnnotatedJoinColumn)child);
    }
    
    public void addColumn(final AnnotatedJoinColumn child) {
        super.addColumn(child);
        this.columns.add(child);
    }
    
    public String getMappedBy() {
        return this.mappedBy;
    }
    
    public void setMappedBy(final String mappedBy) {
        this.mappedBy = StringHelper.nullIfEmpty(mappedBy);
    }
    
    public boolean hasMappedBy() {
        return this.mappedBy != null;
    }
    
    public String getMappedByEntityName() {
        return this.mappedByEntityName;
    }
    
    public String getMappedByPropertyName() {
        return this.mappedByPropertyName;
    }
    
    public String getMappedByTableName() {
        return this.mappedByTableName;
    }
    
    public boolean isElementCollection() {
        return this.elementCollection;
    }
    
    public void setElementCollection(final boolean elementCollection) {
        this.elementCollection = elementCollection;
    }
    
    public void setManyToManyOwnerSideEntityName(final String entityName) {
        this.manyToManyOwnerSideEntityName = entityName;
    }
    
    public String getManyToManyOwnerSideEntityName() {
        return this.manyToManyOwnerSideEntityName;
    }
    
    public void setMappedBy(final String entityName, final String logicalTableName, final String mappedByProperty) {
        this.mappedByEntityName = entityName;
        this.mappedByTableName = logicalTableName;
        this.mappedByPropertyName = mappedByProperty;
    }
    
    public ForeignKeyType getReferencedColumnsType(final PersistentClass referencedEntity) {
        if (this.columns.isEmpty()) {
            return ForeignKeyType.IMPLICIT_PRIMARY_KEY_REFERENCE;
        }
        final AnnotatedJoinColumn firstColumn = this.columns.get(0);
        final Object columnOwner = BinderHelper.findReferencedColumnOwner(referencedEntity, firstColumn, this.getBuildingContext());
        if (columnOwner == null) {
            try {
                throw new MappingException("A '@JoinColumn' references a column named '" + firstColumn.getReferencedColumn() + "' but the target entity '" + referencedEntity.getEntityName() + "' has no property which maps to this column");
            }
            catch (final MappingException me) {
                throw new RecoverableException(me.getMessage(), me);
            }
        }
        final Table table = table(columnOwner);
        final List<? extends Selectable> keyColumns = (List<? extends Selectable>)((table.getPrimaryKey() == null) ? referencedEntity.getKey().getSelectables() : table.getPrimaryKey().getColumns());
        boolean explicitColumnReference = false;
        for (final AnnotatedJoinColumn column : this.columns) {
            if (!column.isReferenceImplicit()) {
                explicitColumnReference = true;
                if (!keyColumns.contains(column(this.getBuildingContext(), table, column.getReferencedColumn()))) {
                    return ForeignKeyType.NON_PRIMARY_KEY_REFERENCE;
                }
                continue;
            }
        }
        if (explicitColumnReference) {
            return (keyColumns.size() == this.columns.size()) ? ForeignKeyType.EXPLICIT_PRIMARY_KEY_REFERENCE : ForeignKeyType.NON_PRIMARY_KEY_REFERENCE;
        }
        return ForeignKeyType.IMPLICIT_PRIMARY_KEY_REFERENCE;
    }
    
    private static Table table(final Object persistentClassOrJoin) {
        return (persistentClassOrJoin instanceof PersistentClass) ? ((PersistentClass)persistentClassOrJoin).getTable() : ((Join)persistentClassOrJoin).getTable();
    }
    
    private static Column column(final MetadataBuildingContext context, final Table table, final String logicalReferencedColumnName) {
        try {
            return new Column(context.getMetadataCollector().getPhysicalColumnName(table, logicalReferencedColumnName));
        }
        catch (final MappingException me) {
            throw new MappingException("No column with logical name '" + logicalReferencedColumnName + "' in table '" + table.getName());
        }
    }
    
    String buildDefaultColumnName(final PersistentClass referencedEntity, final String logicalReferencedColumn) {
        final MetadataBuildingOptions options = this.getBuildingContext().getBuildingOptions();
        final InFlightMetadataCollector collector = this.getBuildingContext().getMetadataCollector();
        final Database database = collector.getDatabase();
        final JdbcEnvironment jdbcEnvironment = database.getJdbcEnvironment();
        final Identifier columnIdentifier = this.columnIdentifier(referencedEntity, logicalReferencedColumn, options.getImplicitNamingStrategy(), collector, database);
        return options.getPhysicalNamingStrategy().toPhysicalColumnName(columnIdentifier, jdbcEnvironment).render(jdbcEnvironment.getDialect());
    }
    
    private Identifier columnIdentifier(final PersistentClass referencedEntity, final String logicalReferencedColumn, final ImplicitNamingStrategy implicitNamingStrategy, final InFlightMetadataCollector collector, final Database database) {
        final boolean isRefColumnQuoted = StringHelper.isQuoted(logicalReferencedColumn);
        if (this.isMappedBySide()) {
            final Identifier columnIdentifier = implicitNamingStrategy.determineJoinColumnName(new UnownedImplicitJoinColumnNameSource(referencedEntity, logicalReferencedColumn));
            return quoteIfNecessary(isRefColumnQuoted, this.getMappedByTableName(), columnIdentifier);
        }
        if (this.isOwnerSide()) {
            final String logicalTableName = collector.getLogicalTableName(referencedEntity.getTable());
            Identifier columnIdentifier2 = implicitNamingStrategy.determineJoinColumnName(new OwnedImplicitJoinColumnNameSource(referencedEntity, logicalTableName, logicalReferencedColumn));
            if (columnIdentifier2.getText().contains("_collection&&element_")) {
                columnIdentifier2 = Identifier.toIdentifier(columnIdentifier2.getText().replace("_collection&&element_", "_"), columnIdentifier2.isQuoted());
            }
            return quoteIfNecessary(isRefColumnQuoted, logicalTableName, columnIdentifier2);
        }
        final Identifier logicalTableName2 = database.toIdentifier(collector.getLogicalTableName(referencedEntity.getTable()));
        Identifier columnIdentifier2 = implicitNamingStrategy.determinePrimaryKeyJoinColumnName(new ImplicitPrimaryKeyJoinColumnNameSource() {
            @Override
            public MetadataBuildingContext getBuildingContext() {
                return AnnotatedJoinColumns.this.getBuildingContext();
            }
            
            @Override
            public Identifier getReferencedTableName() {
                return logicalTableName2;
            }
            
            @Override
            public Identifier getReferencedPrimaryKeyColumnName() {
                return database.toIdentifier(logicalReferencedColumn);
            }
        });
        return quoteIfNecessary(isRefColumnQuoted, logicalTableName2, columnIdentifier2);
    }
    
    private static Identifier quoteIfNecessary(final boolean isRefColumnQuoted, final Identifier logicalTableName, final Identifier columnIdentifier) {
        return (!columnIdentifier.isQuoted() && (isRefColumnQuoted || logicalTableName.isQuoted())) ? Identifier.quote(columnIdentifier) : columnIdentifier;
    }
    
    private static Identifier quoteIfNecessary(final boolean isRefColumnQuoted, final String logicalTableName, final Identifier columnIdentifier) {
        return (isRefColumnQuoted || StringHelper.isQuoted(logicalTableName)) ? Identifier.quote(columnIdentifier) : columnIdentifier;
    }
    
    private boolean isOwnerSide() {
        return this.getPropertyName() != null;
    }
    
    private boolean isMappedBySide() {
        return this.getMappedByTableName() != null || this.getMappedByPropertyName() != null;
    }
    
    @Override
    public String getPropertyName() {
        return this.propertyName;
    }
    
    @Override
    public void setPropertyName(final String propertyName) {
        this.propertyName = propertyName;
    }
    
    private ImplicitJoinColumnNameSource.Nature getImplicitNature() {
        if (this.getPropertyHolder().isEntity()) {
            return ImplicitJoinColumnNameSource.Nature.ENTITY;
        }
        if (this.isElementCollection()) {
            return ImplicitJoinColumnNameSource.Nature.ELEMENT_COLLECTION;
        }
        return ImplicitJoinColumnNameSource.Nature.ENTITY_COLLECTION;
    }
    
    public boolean hasMapsId() {
        return this.mapsId != null;
    }
    
    public String getMapsId() {
        return this.mapsId;
    }
    
    public void setMapsId(final String mapsId) {
        this.mapsId = StringHelper.nullIfEmpty(mapsId);
    }
    
    private class UnownedImplicitJoinColumnNameSource implements ImplicitJoinColumnNameSource
    {
        final AttributePath attributePath;
        final Nature implicitNamingNature;
        private final EntityNaming entityNaming;
        private final Identifier referencedTableName;
        private final String logicalReferencedColumn;
        final InFlightMetadataCollector collector;
        final Database database;
        
        public UnownedImplicitJoinColumnNameSource(final PersistentClass referencedEntity, final String logicalReferencedColumn) {
            this.collector = this.getBuildingContext().getMetadataCollector();
            this.database = this.collector.getDatabase();
            this.logicalReferencedColumn = logicalReferencedColumn;
            this.attributePath = AttributePath.parse(AnnotatedJoinColumns.this.getMappedByPropertyName());
            this.implicitNamingNature = AnnotatedJoinColumns.this.getImplicitNature();
            this.entityNaming = new EntityNaming() {
                @Override
                public String getClassName() {
                    return referencedEntity.getClassName();
                }
                
                @Override
                public String getEntityName() {
                    return referencedEntity.getEntityName();
                }
                
                @Override
                public String getJpaEntityName() {
                    return referencedEntity.getJpaEntityName();
                }
            };
            this.referencedTableName = this.database.toIdentifier(AnnotatedJoinColumns.this.getMappedByTableName());
        }
        
        @Override
        public Nature getNature() {
            return this.implicitNamingNature;
        }
        
        @Override
        public EntityNaming getEntityNaming() {
            return this.entityNaming;
        }
        
        @Override
        public AttributePath getAttributePath() {
            return this.attributePath;
        }
        
        @Override
        public Identifier getReferencedTableName() {
            return this.referencedTableName;
        }
        
        @Override
        public Identifier getReferencedColumnName() {
            if (this.logicalReferencedColumn != null) {
                return this.database.toIdentifier(this.logicalReferencedColumn);
            }
            if (AnnotatedJoinColumns.this.getMappedByEntityName() == null || AnnotatedJoinColumns.this.getMappedByPropertyName() == null) {
                return null;
            }
            final Property mappedByProperty = this.collector.getEntityBinding(AnnotatedJoinColumns.this.getMappedByEntityName()).getProperty(AnnotatedJoinColumns.this.getMappedByPropertyName());
            final SimpleValue value = (SimpleValue)mappedByProperty.getValue();
            if (value.getSelectables().isEmpty()) {
                throw new AnnotationException(String.format(Locale.ENGLISH, "Association '%s' is 'mappedBy' a property '%s' of entity '%s' with no columns", AnnotatedJoinColumns.this.getPropertyHolder().getPath(), AnnotatedJoinColumns.this.getMappedByPropertyName(), AnnotatedJoinColumns.this.getMappedByEntityName()));
            }
            final Selectable selectable = value.getSelectables().get(0);
            if (!(selectable instanceof Column)) {
                throw new AnnotationException(String.format(Locale.ENGLISH, "Association '%s' is 'mappedBy' a property '%s' of entity '%s' which maps to a formula", AnnotatedJoinColumns.this.getPropertyHolder().getPath(), AnnotatedJoinColumns.this.getMappedByPropertyName(), AnnotatedJoinColumns.this.getPropertyHolder().getPath()));
            }
            if (value.getSelectables().size() > 1) {
                throw new AnnotationException(String.format(Locale.ENGLISH, "Association '%s' is 'mappedBy' a property '%s' of entity '%s' with multiple columns", AnnotatedJoinColumns.this.getPropertyHolder().getPath(), AnnotatedJoinColumns.this.getMappedByPropertyName(), AnnotatedJoinColumns.this.getPropertyHolder().getPath()));
            }
            final Column column = (Column)selectable;
            return column.getNameIdentifier(this.getBuildingContext());
        }
        
        @Override
        public MetadataBuildingContext getBuildingContext() {
            return AnnotatedJoinColumns.this.getBuildingContext();
        }
    }
    
    private class OwnedImplicitJoinColumnNameSource implements ImplicitJoinColumnNameSource
    {
        final Nature implicitNamingNature;
        private final EntityNaming entityNaming;
        private final AttributePath attributePath;
        private final Identifier referencedTableName;
        private final Identifier referencedColumnName;
        final InFlightMetadataCollector collector;
        final Database database;
        
        public OwnedImplicitJoinColumnNameSource(final PersistentClass referencedEntity, final String logicalTableName, final String logicalReferencedColumn) {
            this.collector = this.getBuildingContext().getMetadataCollector();
            this.database = this.collector.getDatabase();
            this.implicitNamingNature = AnnotatedJoinColumns.this.getImplicitNature();
            this.entityNaming = new EntityNaming() {
                @Override
                public String getClassName() {
                    return referencedEntity.getClassName();
                }
                
                @Override
                public String getEntityName() {
                    return referencedEntity.getEntityName();
                }
                
                @Override
                public String getJpaEntityName() {
                    return referencedEntity.getJpaEntityName();
                }
            };
            this.attributePath = AttributePath.parse(AnnotatedJoinColumns.this.getPropertyName());
            this.referencedTableName = this.database.toIdentifier(logicalTableName);
            this.referencedColumnName = this.database.toIdentifier(logicalReferencedColumn);
        }
        
        @Override
        public Nature getNature() {
            return this.implicitNamingNature;
        }
        
        @Override
        public EntityNaming getEntityNaming() {
            return this.entityNaming;
        }
        
        @Override
        public AttributePath getAttributePath() {
            return this.attributePath;
        }
        
        @Override
        public Identifier getReferencedTableName() {
            return this.referencedTableName;
        }
        
        @Override
        public Identifier getReferencedColumnName() {
            return this.referencedColumnName;
        }
        
        @Override
        public MetadataBuildingContext getBuildingContext() {
            return AnnotatedJoinColumns.this.getBuildingContext();
        }
    }
}
