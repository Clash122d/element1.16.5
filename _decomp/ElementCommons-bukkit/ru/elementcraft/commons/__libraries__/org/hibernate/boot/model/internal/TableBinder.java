// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.JoinedSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.DependantValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SortableValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitJoinTableNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.EntityNaming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitCollectionTableNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.NamingStrategyHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.UniqueConstraint;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class TableBinder
{
    private static final CoreMessageLogger LOG;
    private MetadataBuildingContext buildingContext;
    private String schema;
    private String catalog;
    private String name;
    private boolean isAbstract;
    private String ownerEntityTable;
    private String associatedEntityTable;
    private String propertyName;
    private String ownerClassName;
    private String ownerEntity;
    private String ownerJpaEntity;
    private String associatedClassName;
    private String associatedEntity;
    private String associatedJpaEntity;
    private boolean isJPA2ElementCollection;
    private UniqueConstraint[] uniqueConstraints;
    private Index[] indexes;
    
    public void setBuildingContext(final MetadataBuildingContext buildingContext) {
        this.buildingContext = buildingContext;
    }
    
    public void setSchema(final String schema) {
        this.schema = schema;
    }
    
    public void setCatalog(final String catalog) {
        this.catalog = catalog;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public void setAbstract(final boolean anAbstract) {
        this.isAbstract = anAbstract;
    }
    
    public void setUniqueConstraints(final UniqueConstraint[] uniqueConstraints) {
        this.uniqueConstraints = uniqueConstraints;
    }
    
    public void setJpaIndex(final Index[] indexes) {
        this.indexes = indexes;
    }
    
    public void setJPA2ElementCollection(final boolean isJPA2ElementCollection) {
        this.isJPA2ElementCollection = isJPA2ElementCollection;
    }
    
    public Table bind() {
        final Identifier ownerEntityTableNameIdentifier = this.toIdentifier(this.ownerEntityTable);
        final String unquotedOwnerTable = StringHelper.unquote(this.ownerEntityTable);
        final String unquotedAssocTable = StringHelper.unquote(this.associatedEntityTable);
        final ObjectNameSource nameSource = this.buildNameContext();
        final boolean ownerEntityTableQuoted = StringHelper.isQuoted(this.ownerEntityTable);
        final boolean associatedEntityTableQuoted = StringHelper.isQuoted(this.associatedEntityTable);
        final NamingStrategyHelper namingStrategyHelper = new NamingStrategyHelper() {
            @Override
            public Identifier determineImplicitName(final MetadataBuildingContext buildingContext) {
                final ImplicitNamingStrategy namingStrategy = buildingContext.getBuildingOptions().getImplicitNamingStrategy();
                Identifier name;
                if (TableBinder.this.isJPA2ElementCollection) {
                    name = namingStrategy.determineCollectionTableName(new ImplicitCollectionTableNameSource() {
                        private final EntityNaming entityNaming = new EntityNaming() {
                            @Override
                            public String getClassName() {
                                return TableBinder.this.ownerClassName;
                            }
                            
                            @Override
                            public String getEntityName() {
                                return TableBinder.this.ownerEntity;
                            }
                            
                            @Override
                            public String getJpaEntityName() {
                                return TableBinder.this.ownerJpaEntity;
                            }
                        };
                        
                        @Override
                        public Identifier getOwningPhysicalTableName() {
                            return ownerEntityTableNameIdentifier;
                        }
                        
                        @Override
                        public EntityNaming getOwningEntityNaming() {
                            return this.entityNaming;
                        }
                        
                        @Override
                        public AttributePath getOwningAttributePath() {
                            return AttributePath.parse(TableBinder.this.propertyName);
                        }
                        
                        @Override
                        public MetadataBuildingContext getBuildingContext() {
                            return buildingContext;
                        }
                    });
                }
                else {
                    name = namingStrategy.determineJoinTableName(new ImplicitJoinTableNameSource() {
                        private final EntityNaming owningEntityNaming = new EntityNaming() {
                            @Override
                            public String getClassName() {
                                return TableBinder.this.ownerClassName;
                            }
                            
                            @Override
                            public String getEntityName() {
                                return TableBinder.this.ownerEntity;
                            }
                            
                            @Override
                            public String getJpaEntityName() {
                                return TableBinder.this.ownerJpaEntity;
                            }
                        };
                        private final EntityNaming nonOwningEntityNaming = new EntityNaming() {
                            @Override
                            public String getClassName() {
                                return TableBinder.this.associatedClassName;
                            }
                            
                            @Override
                            public String getEntityName() {
                                return TableBinder.this.associatedEntity;
                            }
                            
                            @Override
                            public String getJpaEntityName() {
                                return TableBinder.this.associatedJpaEntity;
                            }
                        };
                        
                        @Override
                        public String getOwningPhysicalTableName() {
                            return unquotedOwnerTable;
                        }
                        
                        @Override
                        public EntityNaming getOwningEntityNaming() {
                            return this.owningEntityNaming;
                        }
                        
                        @Override
                        public String getNonOwningPhysicalTableName() {
                            return unquotedAssocTable;
                        }
                        
                        @Override
                        public EntityNaming getNonOwningEntityNaming() {
                            return this.nonOwningEntityNaming;
                        }
                        
                        @Override
                        public AttributePath getAssociationOwningAttributePath() {
                            return AttributePath.parse(TableBinder.this.propertyName);
                        }
                        
                        @Override
                        public MetadataBuildingContext getBuildingContext() {
                            return buildingContext;
                        }
                    });
                }
                if (ownerEntityTableQuoted || associatedEntityTableQuoted) {
                    name = Identifier.quote(name);
                }
                return name;
            }
            
            @Override
            public Identifier handleExplicitName(final String explicitName, final MetadataBuildingContext buildingContext) {
                return buildingContext.getMetadataCollector().getDatabase().toIdentifier(explicitName);
            }
            
            @Override
            public Identifier toPhysicalName(final Identifier logicalName, final MetadataBuildingContext buildingContext) {
                return buildingContext.getBuildingOptions().getPhysicalNamingStrategy().toPhysicalTableName(logicalName, buildingContext.getMetadataCollector().getDatabase().getJdbcEnvironment());
            }
        };
        return buildAndFillTable(this.schema, this.catalog, StringHelper.isNotEmpty(nameSource.getExplicitName()) ? namingStrategyHelper.handleExplicitName(nameSource.getExplicitName(), this.buildingContext) : namingStrategyHelper.determineImplicitName(this.buildingContext), this.isAbstract, this.uniqueConstraints, this.indexes, this.buildingContext, null, null);
    }
    
    private Identifier toIdentifier(final String tableName) {
        return this.buildingContext.getMetadataCollector().getDatabase().getJdbcEnvironment().getIdentifierHelper().toIdentifier(tableName);
    }
    
    private ObjectNameSource buildNameContext() {
        if (this.name != null) {
            return new AssociationTableNameSource(this.name, null);
        }
        Identifier logicalName;
        if (this.isJPA2ElementCollection) {
            logicalName = this.buildingContext.getBuildingOptions().getImplicitNamingStrategy().determineCollectionTableName(new ImplicitCollectionTableNameSource() {
                private final EntityNaming owningEntityNaming = new EntityNaming() {
                    @Override
                    public String getClassName() {
                        return TableBinder.this.ownerClassName;
                    }
                    
                    @Override
                    public String getEntityName() {
                        return TableBinder.this.ownerEntity;
                    }
                    
                    @Override
                    public String getJpaEntityName() {
                        return TableBinder.this.ownerJpaEntity;
                    }
                };
                
                @Override
                public Identifier getOwningPhysicalTableName() {
                    return TableBinder.this.toIdentifier(TableBinder.this.ownerEntityTable);
                }
                
                @Override
                public EntityNaming getOwningEntityNaming() {
                    return this.owningEntityNaming;
                }
                
                @Override
                public AttributePath getOwningAttributePath() {
                    return AttributePath.parse(TableBinder.this.propertyName);
                }
                
                @Override
                public MetadataBuildingContext getBuildingContext() {
                    return TableBinder.this.buildingContext;
                }
            });
        }
        else {
            logicalName = this.buildingContext.getBuildingOptions().getImplicitNamingStrategy().determineJoinTableName(new ImplicitJoinTableNameSource() {
                private final EntityNaming owningEntityNaming = new EntityNaming() {
                    @Override
                    public String getClassName() {
                        return TableBinder.this.ownerClassName;
                    }
                    
                    @Override
                    public String getEntityName() {
                        return TableBinder.this.ownerEntity;
                    }
                    
                    @Override
                    public String getJpaEntityName() {
                        return TableBinder.this.ownerJpaEntity;
                    }
                };
                private final EntityNaming nonOwningEntityNaming = new EntityNaming() {
                    @Override
                    public String getClassName() {
                        return TableBinder.this.associatedClassName;
                    }
                    
                    @Override
                    public String getEntityName() {
                        return TableBinder.this.associatedEntity;
                    }
                    
                    @Override
                    public String getJpaEntityName() {
                        return TableBinder.this.associatedJpaEntity;
                    }
                };
                
                @Override
                public String getOwningPhysicalTableName() {
                    return TableBinder.this.ownerEntityTable;
                }
                
                @Override
                public EntityNaming getOwningEntityNaming() {
                    return this.owningEntityNaming;
                }
                
                @Override
                public String getNonOwningPhysicalTableName() {
                    return TableBinder.this.associatedEntityTable;
                }
                
                @Override
                public EntityNaming getNonOwningEntityNaming() {
                    return this.nonOwningEntityNaming;
                }
                
                @Override
                public AttributePath getAssociationOwningAttributePath() {
                    return AttributePath.parse(TableBinder.this.propertyName);
                }
                
                @Override
                public MetadataBuildingContext getBuildingContext() {
                    return TableBinder.this.buildingContext;
                }
            });
        }
        return new AssociationTableNameSource(this.name, logicalName.render());
    }
    
    public static Table buildAndFillTable(final String schema, final String catalog, final Identifier logicalName, final boolean isAbstract, final UniqueConstraint[] uniqueConstraints, final MetadataBuildingContext buildingContext) {
        return buildAndFillTable(schema, catalog, logicalName, isAbstract, uniqueConstraints, null, buildingContext, null, null);
    }
    
    public static Table buildAndFillTable(final String schema, final String catalog, final Identifier logicalName, final boolean isAbstract, final UniqueConstraint[] uniqueConstraints, final MetadataBuildingContext buildingContext, final String subselect, final InFlightMetadataCollector.EntityTableXref denormalizedSuperTableXref) {
        return buildAndFillTable(schema, catalog, logicalName, isAbstract, uniqueConstraints, null, buildingContext, subselect, denormalizedSuperTableXref);
    }
    
    private static Table buildAndFillTable(final String schema, final String catalog, final Identifier logicalName, final boolean isAbstract, final UniqueConstraint[] uniqueConstraints, final Index[] indexes, final MetadataBuildingContext buildingContext, final String subselect, final InFlightMetadataCollector.EntityTableXref denormalizedSuperTableXref) {
        final InFlightMetadataCollector metadataCollector = buildingContext.getMetadataCollector();
        final Table table = addTable(StringHelper.nullIfEmpty(schema), StringHelper.nullIfEmpty(catalog), logicalName, isAbstract, buildingContext, subselect, denormalizedSuperTableXref, metadataCollector);
        if (uniqueConstraints != null) {
            new IndexBinder(buildingContext).bindUniqueConstraints(table, uniqueConstraints);
        }
        if (indexes != null) {
            new IndexBinder(buildingContext).bindIndexes(table, indexes);
        }
        metadataCollector.addTableNameBinding(logicalName, table);
        return table;
    }
    
    private static Table addTable(final String schema, final String catalog, final Identifier logicalName, final boolean isAbstract, final MetadataBuildingContext buildingContext, final String subselect, final InFlightMetadataCollector.EntityTableXref denormalizedSuperTableXref, final InFlightMetadataCollector metadataCollector) {
        if (denormalizedSuperTableXref != null) {
            return metadataCollector.addDenormalizedTable(schema, catalog, logicalName.render(), isAbstract, subselect, denormalizedSuperTableXref.getPrimaryTable(), buildingContext);
        }
        return metadataCollector.addTable(schema, catalog, logicalName.render(), subselect, isAbstract, buildingContext);
    }
    
    public static void bindForeignKey(final PersistentClass referencedEntity, final PersistentClass destinationEntity, final AnnotatedJoinColumns joinColumns, final SimpleValue value, final boolean unique, final MetadataBuildingContext buildingContext) {
        PersistentClass associatedClass;
        if (destinationEntity != null) {
            associatedClass = destinationEntity;
        }
        else {
            final PropertyHolder holder = joinColumns.getPropertyHolder();
            associatedClass = ((holder == null) ? null : holder.getPersistentClass());
        }
        final AnnotatedJoinColumn firstColumn = joinColumns.getJoinColumns().get(0);
        if (joinColumns.hasMappedBy()) {
            bindUnownedAssociation(joinColumns, value, associatedClass, joinColumns.getMappedBy());
        }
        else if (firstColumn.isImplicit()) {
            bindImplicitColumns(referencedEntity, joinColumns, value);
            if (value instanceof ToOne) {
                ((ToOne)value).setSorted(true);
            }
        }
        else {
            bindExplicitColumns(referencedEntity, joinColumns, value, buildingContext, associatedClass);
        }
        value.createForeignKey(referencedEntity, joinColumns);
        if (unique) {
            value.createUniqueKey(buildingContext);
        }
    }
    
    private static void bindExplicitColumns(final PersistentClass referencedEntity, final AnnotatedJoinColumns joinColumns, final SimpleValue value, final MetadataBuildingContext buildingContext, final PersistentClass associatedClass) {
        switch (joinColumns.getReferencedColumnsType(referencedEntity)) {
            case NON_PRIMARY_KEY_REFERENCE: {
                bindNonPrimaryKeyReference(referencedEntity, joinColumns, value);
                break;
            }
            case IMPLICIT_PRIMARY_KEY_REFERENCE: {
                bindImplicitPrimaryKeyReference(referencedEntity, joinColumns, value, associatedClass);
                break;
            }
            case EXPLICIT_PRIMARY_KEY_REFERENCE: {
                bindPrimaryKeyReference(referencedEntity, joinColumns, value, associatedClass, buildingContext);
                break;
            }
        }
    }
    
    private static void bindImplicitPrimaryKeyReference(final PersistentClass referencedEntity, final AnnotatedJoinColumns joinColumns, final SimpleValue value, final PersistentClass associatedClass) {
        if (joinColumns.getColumns().size() != referencedEntity.getIdentifier().getColumnSpan()) {
            throw new AnnotationException("An association that targets entity '" + referencedEntity.getEntityName() + "' from entity '" + associatedClass.getEntityName() + "' has " + joinColumns.getColumns().size() + " '@JoinColumn's but the primary key has " + referencedEntity.getIdentifier().getColumnSpan() + " columns");
        }
        linkJoinColumnWithValueOverridingNameIfImplicit(referencedEntity, referencedEntity.getIdentifier(), joinColumns, value);
        if (value instanceof SortableValue) {
            ((SortableValue)value).sortProperties();
        }
    }
    
    private static void bindPrimaryKeyReference(final PersistentClass referencedEntity, final AnnotatedJoinColumns joinColumns, final SimpleValue value, final PersistentClass associatedClass, final MetadataBuildingContext buildingContext) {
        final KeyValue key = referencedEntity.getKey();
        if (key instanceof Component) {
            ((Component)key).sortProperties();
        }
        final InFlightMetadataCollector metadataCollector = buildingContext.getMetadataCollector();
        final Dialect dialect = metadataCollector.getDatabase().getJdbcEnvironment().getDialect();
        for (int j = 0; j < key.getColumnSpan(); ++j) {
            if (!matchUpJoinColumnsWithKeyColumns(referencedEntity, joinColumns, value, metadataCollector, dialect, j)) {
                throw new AnnotationException("An association that targets entity '" + referencedEntity.getEntityName() + "' from entity '" + associatedClass.getEntityName() + "' has no '@JoinColumn' referencing column '" + key.getColumns().get(j).getName());
            }
        }
        if (value instanceof ToOne) {
            ((ToOne)value).setSorted(true);
        }
        else {
            if (!(value instanceof DependantValue)) {
                throw new AssertionError("This should never happen, value can only be ToOne or DependantValue,instead it's '" + value.getClass().getName());
            }
            ((DependantValue)value).setSorted(true);
        }
    }
    
    private static boolean matchUpJoinColumnsWithKeyColumns(final PersistentClass referencedEntity, final AnnotatedJoinColumns joinColumns, final SimpleValue value, final InFlightMetadataCollector metadataCollector, final Dialect dialect, final int index) {
        for (final AnnotatedJoinColumn joinColumn : joinColumns.getJoinColumns()) {
            final String referencedNamed = joinColumn.getReferencedColumn();
            String referencedColumn = null;
            List<Column> columns = null;
            try {
                final Table referencedTable = referencedEntity.getTable();
                referencedColumn = metadataCollector.getPhysicalColumnName(referencedTable, referencedNamed);
                columns = referencedEntity.getKey().getColumns();
            }
            catch (final MappingException me) {
                for (final Join join : referencedEntity.getJoins()) {
                    try {
                        final Table referencedTable2 = join.getTable();
                        referencedColumn = metadataCollector.getPhysicalColumnName(referencedTable2, referencedNamed);
                        columns = referencedTable2.getPrimaryKey().getColumns();
                    }
                    catch (final MappingException ex) {
                        continue;
                    }
                    break;
                }
                if (referencedColumn == null) {
                    throw me;
                }
            }
            final Column column = columns.get(index);
            final String quotedName = column.getQuotedName(dialect);
            if (referencedColumn.equalsIgnoreCase(quotedName)) {
                if (joinColumn.isNameDeferred()) {
                    joinColumn.linkValueUsingDefaultColumnNaming(column, referencedEntity, value);
                }
                else {
                    joinColumn.linkWithValue(value);
                }
                joinColumn.overrideFromReferencedColumnIfNecessary(column);
                return true;
            }
        }
        return false;
    }
    
    private static void bindNonPrimaryKeyReference(final PersistentClass referencedEntity, final AnnotatedJoinColumns joinColumns, final SimpleValue value) {
        String referencedPropertyName;
        if (value instanceof ToOne) {
            referencedPropertyName = ((ToOne)value).getReferencedPropertyName();
        }
        else {
            if (!(value instanceof DependantValue)) {
                throw new AssertionFailure("Property ref to an unexpected Value type: " + value.getClass().getName());
            }
            final String propertyName = joinColumns.getPropertyName();
            if (propertyName == null) {
                throw new AnnotationException("The '@JoinColumn' for a secondary table must reference the primary key");
            }
            final Collection collection = (Collection)referencedEntity.getRecursiveProperty(propertyName).getValue();
            referencedPropertyName = collection.getReferencedPropertyName();
        }
        if (referencedPropertyName == null) {
            throw new AssertionFailure("No property ref found");
        }
        final Property synthProp = referencedEntity.getReferencedProperty(referencedPropertyName);
        if (synthProp == null) {
            throw new AssertionFailure("Cannot find synthetic property: " + referencedEntity.getEntityName() + "." + referencedPropertyName);
        }
        linkJoinColumnWithValueOverridingNameIfImplicit(referencedEntity, synthProp.getValue(), joinColumns, value);
        ((SortableValue)value).sortProperties();
    }
    
    private static void bindImplicitColumns(final PersistentClass referencedEntity, final AnnotatedJoinColumns joinColumns, final SimpleValue value) {
        final KeyValue keyValue = (referencedEntity instanceof JoinedSubclass) ? referencedEntity.getKey() : referencedEntity.getIdentifier();
        final List<Column> idColumns = keyValue.getColumns();
        for (int i = 0; i < idColumns.size(); ++i) {
            final Column column = idColumns.get(i);
            final AnnotatedJoinColumn firstColumn = joinColumns.getJoinColumns().get(0);
            firstColumn.linkValueUsingDefaultColumnNaming(i, column, referencedEntity, value);
            firstColumn.overrideFromReferencedColumnIfNecessary(column);
            final Column createdColumn = firstColumn.getMappingColumn();
            if (createdColumn != null) {
                final String logicalColumnName = createdColumn.getQuotedName();
                if (logicalColumnName != null && joinColumns.hasMapsId()) {
                    final Value idValue = joinColumns.resolveMapsId().getValue();
                    final Column idColumn = idValue.getColumns().get(i);
                    if (!idColumn.getQuotedName().equals(logicalColumnName)) {
                        idColumn.setName(logicalColumnName);
                        idValue.getTable().columnRenamed(idColumn);
                    }
                }
            }
        }
        if (keyValue instanceof Component && ((Component)keyValue).isSorted() && value instanceof DependantValue) {
            ((DependantValue)value).setSorted(true);
        }
    }
    
    private static void bindUnownedAssociation(final AnnotatedJoinColumns joinColumns, final SimpleValue value, final PersistentClass associatedClass, final String mappedByProperty) {
        final AnnotatedJoinColumn firstColumn = joinColumns.getJoinColumns().get(0);
        for (final Column column : mappedByColumns(associatedClass, mappedByProperty)) {
            firstColumn.overrideFromReferencedColumnIfNecessary(column);
            firstColumn.linkValueUsingAColumnCopy(column, value);
        }
    }
    
    private static List<Column> mappedByColumns(final PersistentClass associatedClass, final String mappedByProperty) {
        TableBinder.LOG.debugf("Retrieving property %s.%s", associatedClass.getEntityName(), mappedByProperty);
        final Value value = associatedClass.getRecursiveProperty(mappedByProperty).getValue();
        if (value instanceof Collection) {
            final Value element = ((Collection)value).getElement();
            if (element == null) {
                throw new AnnotationException("Both sides of the bidirectional association '" + associatedClass.getEntityName() + "." + mappedByProperty + "' specify 'mappedBy'");
            }
            return element.getColumns();
        }
        else {
            if (value instanceof Any) {
                return ((Any)value).getKeyDescriptor().getColumns();
            }
            return value.getColumns();
        }
    }
    
    public static void linkJoinColumnWithValueOverridingNameIfImplicit(final PersistentClass referencedEntity, final Value value, final AnnotatedJoinColumns joinColumns, final SimpleValue simpleValue) {
        final List<Column> valueColumns = value.getColumns();
        final List<AnnotatedJoinColumn> columns = joinColumns.getJoinColumns();
        final boolean mapsId = joinColumns.hasMapsId();
        final List<Column> idColumns = mapsId ? joinColumns.resolveMapsId().getColumns() : null;
        for (int i = 0; i < columns.size(); ++i) {
            final AnnotatedJoinColumn joinColumn = columns.get(i);
            if (mapsId) {
                final Column column = idColumns.get(i);
                final String logicalColumnName = joinColumn.getLogicalColumnName();
                if (logicalColumnName != null) {
                    column.setName(logicalColumnName);
                    simpleValue.getTable().columnRenamed(column);
                }
            }
            final Column synthCol = valueColumns.get(i);
            if (joinColumn.isNameDeferred()) {
                joinColumn.linkValueUsingDefaultColumnNaming(synthCol, referencedEntity, simpleValue);
            }
            else {
                joinColumn.linkWithValue(simpleValue);
                joinColumn.overrideFromReferencedColumnIfNecessary(synthCol);
            }
        }
    }
    
    static void addIndexes(final Table table, final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Index[] indexes, final MetadataBuildingContext context) {
        for (final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Index index : indexes) {
            context.getMetadataCollector().addSecondPass(new IndexOrUniqueKeySecondPass(table, index.name(), index.columnNames(), context));
        }
    }
    
    public void setDefaultName(final String ownerClassName, final String ownerEntity, final String ownerJpaEntity, final String ownerEntityTable, final String associatedClassName, final String associatedEntity, final String associatedJpaEntity, final String associatedEntityTable, final String propertyName) {
        this.ownerClassName = ownerClassName;
        this.ownerEntity = ownerEntity;
        this.ownerJpaEntity = ownerJpaEntity;
        this.ownerEntityTable = ownerEntityTable;
        this.associatedClassName = associatedClassName;
        this.associatedEntity = associatedEntity;
        this.associatedJpaEntity = associatedJpaEntity;
        this.associatedEntityTable = associatedEntityTable;
        this.propertyName = propertyName;
        this.name = null;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, TableBinder.class.getName());
    }
    
    private static class AssociationTableNameSource implements ObjectNameSource
    {
        private final String explicitName;
        private final String logicalName;
        
        private AssociationTableNameSource(final String explicitName, final String logicalName) {
            this.explicitName = explicitName;
            this.logicalName = logicalName;
        }
        
        @Override
        public String getExplicitName() {
            return this.explicitName;
        }
        
        @Override
        public String getLogicalName() {
            return this.logicalName;
        }
    }
}
