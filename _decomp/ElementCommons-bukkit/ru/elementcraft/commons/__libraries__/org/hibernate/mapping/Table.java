// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitUniqueKeyNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.StandardTableMigrator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.TableInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import java.util.Collections;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.InitCommand;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import java.util.function.Function;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ContributableDatabaseObject;
import java.io.Serializable;

public class Table implements Serializable, ContributableDatabaseObject
{
    private static final Logger log;
    private static final Column[] EMPTY_COLUMN_ARRAY;
    private final String contributor;
    private Identifier catalog;
    private Identifier schema;
    private Identifier name;
    private final Map<String, Column> columns;
    private PrimaryKey primaryKey;
    private final Map<ForeignKeyKey, ForeignKey> foreignKeys;
    private final Map<String, Index> indexes;
    private final Map<String, UniqueKey> uniqueKeys;
    private int uniqueInteger;
    private final List<CheckConstraint> checkConstraints;
    private String rowId;
    private String subselect;
    private boolean isAbstract;
    private boolean hasDenormalizedTables;
    private String comment;
    private String viewQuery;
    private List<Function<SqlStringGenerationContext, InitCommand>> initCommandProducers;
    private int sizeOfUniqueKeyMapOnLastCleanse;
    
    @Deprecated(since = "6.2", forRemoval = true)
    public Table() {
        this("orm");
    }
    
    public Table(final String contributor) {
        this(contributor, null);
    }
    
    public Table(final String contributor, final String name) {
        this.columns = new LinkedHashMap<String, Column>();
        this.foreignKeys = new LinkedHashMap<ForeignKeyKey, ForeignKey>();
        this.indexes = new LinkedHashMap<String, Index>();
        this.uniqueKeys = new LinkedHashMap<String, UniqueKey>();
        this.checkConstraints = new ArrayList<CheckConstraint>();
        this.contributor = contributor;
        this.setName(name);
    }
    
    public Table(final String contributor, final Namespace namespace, final Identifier physicalTableName, final boolean isAbstract) {
        this.columns = new LinkedHashMap<String, Column>();
        this.foreignKeys = new LinkedHashMap<ForeignKeyKey, ForeignKey>();
        this.indexes = new LinkedHashMap<String, Index>();
        this.uniqueKeys = new LinkedHashMap<String, UniqueKey>();
        this.checkConstraints = new ArrayList<CheckConstraint>();
        this.contributor = contributor;
        this.catalog = namespace.getPhysicalName().getCatalog();
        this.schema = namespace.getPhysicalName().getSchema();
        this.name = physicalTableName;
        this.isAbstract = isAbstract;
    }
    
    public Table(final String contributor, final Namespace namespace, final Identifier physicalTableName, final String subselect, final boolean isAbstract) {
        this.columns = new LinkedHashMap<String, Column>();
        this.foreignKeys = new LinkedHashMap<ForeignKeyKey, ForeignKey>();
        this.indexes = new LinkedHashMap<String, Index>();
        this.uniqueKeys = new LinkedHashMap<String, UniqueKey>();
        this.checkConstraints = new ArrayList<CheckConstraint>();
        this.contributor = contributor;
        this.catalog = namespace.getPhysicalName().getCatalog();
        this.schema = namespace.getPhysicalName().getSchema();
        this.name = physicalTableName;
        this.subselect = subselect;
        this.isAbstract = isAbstract;
    }
    
    public Table(final String contributor, final Namespace namespace, final String subselect, final boolean isAbstract) {
        this.columns = new LinkedHashMap<String, Column>();
        this.foreignKeys = new LinkedHashMap<ForeignKeyKey, ForeignKey>();
        this.indexes = new LinkedHashMap<String, Index>();
        this.uniqueKeys = new LinkedHashMap<String, UniqueKey>();
        this.checkConstraints = new ArrayList<CheckConstraint>();
        this.contributor = contributor;
        this.catalog = namespace.getPhysicalName().getCatalog();
        this.schema = namespace.getPhysicalName().getSchema();
        this.subselect = subselect;
        this.isAbstract = isAbstract;
    }
    
    @Override
    public String getContributor() {
        return this.contributor;
    }
    
    public String getQualifiedName(final SqlStringGenerationContext context) {
        return (this.subselect != null) ? ("( " + this.subselect + " )") : context.format(new QualifiedTableName(this.catalog, this.schema, this.name));
    }
    
    @Deprecated
    public static String qualify(final String catalog, final String schema, final String table) {
        final StringBuilder qualifiedName = new StringBuilder();
        if (catalog != null) {
            qualifiedName.append(catalog).append('.');
        }
        if (schema != null) {
            qualifiedName.append(schema).append('.');
        }
        return qualifiedName.append(table).toString();
    }
    
    public void setName(final String name) {
        this.name = Identifier.toIdentifier(name);
    }
    
    public String getName() {
        return (this.name == null) ? null : this.name.getText();
    }
    
    public Identifier getNameIdentifier() {
        return this.name;
    }
    
    public Identifier getSchemaIdentifier() {
        return this.schema;
    }
    
    public Identifier getCatalogIdentifier() {
        return this.catalog;
    }
    
    public String getQuotedName() {
        return (this.name == null) ? null : this.name.toString();
    }
    
    public String getQuotedName(final Dialect dialect) {
        return (this.name == null) ? null : this.name.render(dialect);
    }
    
    public QualifiedTableName getQualifiedTableName() {
        return (this.name == null) ? null : new QualifiedTableName(this.catalog, this.schema, this.name);
    }
    
    public boolean isQuoted() {
        return this.name.isQuoted();
    }
    
    public void setQuoted(final boolean quoted) {
        if (quoted != this.name.isQuoted()) {
            this.name = new Identifier(this.name.getText(), quoted);
        }
    }
    
    public void setSchema(final String schema) {
        this.schema = Identifier.toIdentifier(schema);
    }
    
    public String getSchema() {
        return (this.schema == null) ? null : this.schema.getText();
    }
    
    public String getQuotedSchema() {
        return (this.schema == null) ? null : this.schema.toString();
    }
    
    public String getQuotedSchema(final Dialect dialect) {
        return (this.schema == null) ? null : this.schema.render(dialect);
    }
    
    public boolean isSchemaQuoted() {
        return this.schema != null && this.schema.isQuoted();
    }
    
    public void setCatalog(final String catalog) {
        this.catalog = Identifier.toIdentifier(catalog);
    }
    
    public String getCatalog() {
        return (this.catalog == null) ? null : this.catalog.getText();
    }
    
    public String getQuotedCatalog() {
        return (this.catalog == null) ? null : this.catalog.render();
    }
    
    public String getQuotedCatalog(final Dialect dialect) {
        return (this.catalog == null) ? null : this.catalog.render(dialect);
    }
    
    public boolean isCatalogQuoted() {
        return this.catalog != null && this.catalog.isQuoted();
    }
    
    public Column getColumn(final Column column) {
        if (column == null) {
            return null;
        }
        final Column existing = this.columns.get(column.getCanonicalName());
        return column.equals(existing) ? existing : null;
    }
    
    public Column getColumn(final Identifier name) {
        if (name == null) {
            return null;
        }
        return this.columns.get(name.getCanonicalName());
    }
    
    @Internal
    public Column getColumn(final InFlightMetadataCollector collector, final String logicalName) {
        if (this.name == null) {
            return null;
        }
        return this.getColumn(new Column(collector.getPhysicalColumnName(this, logicalName)));
    }
    
    public Column getColumn(final int n) {
        final Iterator<Column> iter = this.columns.values().iterator();
        for (int i = 0; i < n - 1; ++i) {
            iter.next();
        }
        return iter.next();
    }
    
    public void addColumn(final Column column) {
        final Column old = this.getColumn(column);
        if (old == null) {
            if (this.primaryKey != null) {
                for (final Column pkColumn : this.primaryKey.getColumns()) {
                    if (pkColumn.getCanonicalName().equals(column.getCanonicalName())) {
                        column.setNullable(false);
                        if (!Table.log.isDebugEnabled()) {
                            continue;
                        }
                        Table.log.debugf("Forcing column [%s] to be non-null as it is part of the primary key for table [%s]", column.getCanonicalName(), this.getNameIdentifier().getCanonicalName());
                    }
                }
            }
            this.columns.put(column.getCanonicalName(), column);
            column.uniqueInteger = this.columns.size();
        }
        else {
            column.uniqueInteger = old.uniqueInteger;
        }
    }
    
    @Internal
    public void columnRenamed(final Column column) {
        for (final Map.Entry<String, Column> entry : this.columns.entrySet()) {
            if (entry.getValue() == column) {
                this.columns.remove(entry.getKey());
                this.columns.put(column.getCanonicalName(), column);
                break;
            }
        }
    }
    
    public int getColumnSpan() {
        return this.columns.size();
    }
    
    public Collection<Column> getColumns() {
        return this.columns.values();
    }
    
    public Map<String, Index> getIndexes() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends Index>)this.indexes);
    }
    
    @Deprecated(since = "6.0", forRemoval = true)
    public Iterator<ForeignKey> getForeignKeyIterator() {
        return this.getForeignKeys().values().iterator();
    }
    
    public Map<ForeignKeyKey, ForeignKey> getForeignKeys() {
        return Collections.unmodifiableMap((Map<? extends ForeignKeyKey, ? extends ForeignKey>)this.foreignKeys);
    }
    
    @Deprecated(since = "6.0", forRemoval = true)
    public Iterator<UniqueKey> getUniqueKeyIterator() {
        return this.getUniqueKeys().values().iterator();
    }
    
    public Map<String, UniqueKey> getUniqueKeys() {
        this.cleanseUniqueKeyMapIfNeeded();
        return Collections.unmodifiableMap((Map<? extends String, ? extends UniqueKey>)this.uniqueKeys);
    }
    
    private void cleanseUniqueKeyMapIfNeeded() {
        if (this.uniqueKeys.size() == this.sizeOfUniqueKeyMapOnLastCleanse) {
            return;
        }
        this.cleanseUniqueKeyMap();
        this.sizeOfUniqueKeyMapOnLastCleanse = this.uniqueKeys.size();
    }
    
    private void cleanseUniqueKeyMap() {
        if (!this.uniqueKeys.isEmpty()) {
            if (this.uniqueKeys.size() == 1) {
                final Map.Entry<String, UniqueKey> uniqueKeyEntry = this.uniqueKeys.entrySet().iterator().next();
                if (this.isSameAsPrimaryKeyColumns(uniqueKeyEntry.getValue())) {
                    this.uniqueKeys.remove(uniqueKeyEntry.getKey());
                }
            }
            else {
                final Iterator<Map.Entry<String, UniqueKey>> uniqueKeyEntries = this.uniqueKeys.entrySet().iterator();
                while (uniqueKeyEntries.hasNext()) {
                    final Map.Entry<String, UniqueKey> uniqueKeyEntry2 = uniqueKeyEntries.next();
                    final UniqueKey uniqueKey = uniqueKeyEntry2.getValue();
                    boolean removeIt = false;
                    if (!uniqueKey.isExplicit()) {
                        for (final UniqueKey otherUniqueKey : this.uniqueKeys.values()) {
                            if (uniqueKeyEntry2.getValue() == otherUniqueKey) {
                                continue;
                            }
                            if (otherUniqueKey.getColumns().containsAll(uniqueKey.getColumns()) && uniqueKey.getColumns().containsAll(otherUniqueKey.getColumns())) {
                                removeIt = true;
                                break;
                            }
                        }
                    }
                    if (!removeIt && this.isSameAsPrimaryKeyColumns(uniqueKeyEntry2.getValue())) {
                        this.primaryKey.setOrderingUniqueKey(uniqueKeyEntry2.getValue());
                        removeIt = true;
                    }
                    if (removeIt) {
                        uniqueKeyEntries.remove();
                    }
                }
            }
        }
    }
    
    private boolean isSameAsPrimaryKeyColumns(final UniqueKey uniqueKey) {
        return this.primaryKey != null && !this.primaryKey.getColumns().isEmpty() && this.primaryKey.getColumns().containsAll(uniqueKey.getColumns()) && this.primaryKey.getColumns().size() == uniqueKey.getColumns().size();
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + ((this.catalog == null) ? 0 : this.catalog.hashCode());
        result = 31 * result + ((this.name == null) ? 0 : this.name.hashCode());
        result = 31 * result + ((this.schema == null) ? 0 : this.schema.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(final Object object) {
        return object instanceof Table && this.equals((Table)object);
    }
    
    public boolean equals(final Table table) {
        return null != table && (this == table || (Identifier.areEqual(this.name, table.name) && Identifier.areEqual(this.schema, table.schema) && Identifier.areEqual(this.catalog, table.catalog)));
    }
    
    @Deprecated(since = "6.2")
    @Remove
    public Iterator<String> sqlAlterStrings(final Dialect dialect, final Metadata metadata, final TableInformation tableInfo, final SqlStringGenerationContext sqlStringGenerationContext) throws HibernateException {
        return StandardTableMigrator.sqlAlterStrings(this, dialect, metadata, tableInfo, sqlStringGenerationContext).iterator();
    }
    
    public boolean isPrimaryKey(final Column column) {
        return this.hasPrimaryKey() && this.getPrimaryKey().getColumnSpan() == 1 && this.getPrimaryKey().containsColumn(column);
    }
    
    public boolean hasPrimaryKey() {
        return this.getPrimaryKey() != null;
    }
    
    public PrimaryKey getPrimaryKey() {
        return this.primaryKey;
    }
    
    public void setPrimaryKey(final PrimaryKey primaryKey) {
        this.primaryKey = primaryKey;
        this.checkPrimaryKeyUniqueKey();
    }
    
    public Index getOrCreateIndex(final String indexName) {
        Index index = this.indexes.get(indexName);
        if (index == null) {
            index = new Index();
            index.setName(indexName);
            index.setTable(this);
            this.indexes.put(indexName, index);
        }
        return index;
    }
    
    public Index getIndex(final String indexName) {
        return this.indexes.get(indexName);
    }
    
    public Index addIndex(final Index index) {
        final Index current = this.indexes.get(index.getName());
        if (current != null) {
            throw new MappingException("Index " + index.getName() + " already exists");
        }
        this.indexes.put(index.getName(), index);
        return index;
    }
    
    public UniqueKey addUniqueKey(final UniqueKey uniqueKey) {
        final UniqueKey current = this.uniqueKeys.get(uniqueKey.getName());
        if (current != null) {
            throw new MappingException("UniqueKey " + uniqueKey.getName() + " already exists");
        }
        this.uniqueKeys.put(uniqueKey.getName(), uniqueKey);
        return uniqueKey;
    }
    
    public void createUniqueKey(final Column column, final MetadataBuildingContext context) {
        final String keyName = context.getBuildingOptions().getImplicitNamingStrategy().determineUniqueKeyName(new ImplicitUniqueKeyNameSource() {
            @Override
            public Identifier getTableName() {
                return Table.this.name;
            }
            
            @Override
            public List<Identifier> getColumnNames() {
                return Collections.singletonList(column.getNameIdentifier(context));
            }
            
            @Override
            public Identifier getUserProvidedIdentifier() {
                return null;
            }
            
            @Override
            public MetadataBuildingContext getBuildingContext() {
                return context;
            }
        }).render(context.getMetadataCollector().getDatabase().getDialect());
        column.setUniqueKeyName(keyName);
        column.setUnique(true);
    }
    
    public void createUniqueKey(final List<Column> keyColumns, final MetadataBuildingContext context) {
        if (keyColumns.size() == 1) {
            this.createUniqueKey(keyColumns.get(0), context);
        }
        else {
            final String keyName = context.getBuildingOptions().getImplicitNamingStrategy().determineUniqueKeyName(new ImplicitUniqueKeyNameSource() {
                @Override
                public Identifier getTableName() {
                    return Table.this.name;
                }
                
                @Override
                public List<Identifier> getColumnNames() {
                    return (List)keyColumns.stream().map(column -> {
                        final Object val$context = context;
                        return column.getNameIdentifier(context);
                    }).collect(Collectors.toList());
                }
                
                @Override
                public Identifier getUserProvidedIdentifier() {
                    return null;
                }
                
                @Override
                public MetadataBuildingContext getBuildingContext() {
                    return context;
                }
            }).render(context.getMetadataCollector().getDatabase().getDialect());
            final UniqueKey uniqueKey = this.getOrCreateUniqueKey(keyName);
            for (final Column keyColumn : keyColumns) {
                uniqueKey.addColumn(keyColumn);
            }
        }
    }
    
    @Deprecated(since = "6.5", forRemoval = true)
    public void createUniqueKey(final List<Column> keyColumns) {
        if (keyColumns.size() == 1) {
            keyColumns.get(0).setUnique(true);
        }
        else {
            final String keyName = Constraint.generateName("UK_", this, keyColumns);
            final UniqueKey uniqueKey = this.getOrCreateUniqueKey(keyName);
            for (final Column keyColumn : keyColumns) {
                uniqueKey.addColumn(keyColumn);
            }
        }
    }
    
    public UniqueKey getUniqueKey(final String keyName) {
        return this.uniqueKeys.get(keyName);
    }
    
    public UniqueKey getOrCreateUniqueKey(final String keyName) {
        UniqueKey uniqueKey = this.uniqueKeys.get(keyName);
        if (uniqueKey == null) {
            uniqueKey = new UniqueKey();
            uniqueKey.setName(keyName);
            uniqueKey.setTable(this);
            this.uniqueKeys.put(keyName, uniqueKey);
        }
        return uniqueKey;
    }
    
    public void createForeignKeys(final MetadataBuildingContext context) {
    }
    
    public ForeignKey createForeignKey(final String keyName, final List<Column> keyColumns, final String referencedEntityName, final String keyDefinition) {
        return this.createForeignKey(keyName, keyColumns, referencedEntityName, keyDefinition, null);
    }
    
    public ForeignKey createForeignKey(final String keyName, final List<Column> keyColumns, final String referencedEntityName, final String keyDefinition, final List<Column> referencedColumns) {
        final ForeignKeyKey key = new ForeignKeyKey(keyColumns, referencedEntityName, referencedColumns);
        ForeignKey foreignKey = this.foreignKeys.get(key);
        if (foreignKey == null) {
            foreignKey = new ForeignKey();
            foreignKey.setTable(this);
            foreignKey.setReferencedEntityName(referencedEntityName);
            foreignKey.setKeyDefinition(keyDefinition);
            for (final Column keyColumn : keyColumns) {
                foreignKey.addColumn(keyColumn);
            }
            if (referencedColumns != null) {
                foreignKey.addReferencedColumns(referencedColumns);
            }
            foreignKey.setName(keyName);
            this.foreignKeys.put(key, foreignKey);
        }
        if (keyName != null) {
            foreignKey.setName(keyName);
        }
        return foreignKey;
    }
    
    private void checkPrimaryKeyUniqueKey() {
        final Iterator<Map.Entry<String, UniqueKey>> uniqueKeyEntries = this.uniqueKeys.entrySet().iterator();
        while (uniqueKeyEntries.hasNext()) {
            final Map.Entry<String, UniqueKey> uniqueKeyEntry = uniqueKeyEntries.next();
            if (this.isSameAsPrimaryKeyColumns(uniqueKeyEntry.getValue())) {
                this.primaryKey.setOrderingUniqueKey(uniqueKeyEntry.getValue());
                uniqueKeyEntries.remove();
            }
        }
    }
    
    public void setUniqueInteger(final int uniqueInteger) {
        this.uniqueInteger = uniqueInteger;
    }
    
    public int getUniqueInteger() {
        return this.uniqueInteger;
    }
    
    @Deprecated(since = "6.2")
    public void addCheckConstraint(final String constraint) {
        this.addCheck(new CheckConstraint(constraint));
    }
    
    public void addCheck(final CheckConstraint check) {
        this.checkConstraints.add(check);
    }
    
    public boolean containsColumn(final Column column) {
        return this.columns.containsValue(column);
    }
    
    public String getRowId() {
        return this.rowId;
    }
    
    public void setRowId(final String rowId) {
        this.rowId = rowId;
    }
    
    @Override
    public String toString() {
        final StringBuilder string = new StringBuilder().append(this.getClass().getSimpleName()).append('(');
        if (this.getCatalog() != null) {
            string.append(this.getCatalog()).append(".");
        }
        if (this.getSchema() != null) {
            string.append(this.getSchema()).append(".");
        }
        string.append(this.getName()).append(')');
        return string.toString();
    }
    
    public String getSubselect() {
        return this.subselect;
    }
    
    public void setSubselect(final String subselect) {
        this.subselect = subselect;
    }
    
    public boolean isSubselect() {
        return this.subselect != null;
    }
    
    public boolean isAbstractUnionTable() {
        return this.hasDenormalizedTables() && this.isAbstract;
    }
    
    public boolean hasDenormalizedTables() {
        return this.hasDenormalizedTables;
    }
    
    void setHasDenormalizedTables() {
        this.hasDenormalizedTables = true;
    }
    
    public void setAbstract(final boolean isAbstract) {
        this.isAbstract = isAbstract;
    }
    
    public boolean isAbstract() {
        return this.isAbstract;
    }
    
    public boolean isPhysicalTable() {
        return !this.isSubselect() && !this.isAbstractUnionTable();
    }
    
    public boolean isView() {
        return this.viewQuery != null;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    @Deprecated(since = "6.0", forRemoval = true)
    public Iterator<String> getCheckConstraintsIterator() {
        return this.getCheckConstraints().iterator();
    }
    
    @Deprecated(since = "6.2", forRemoval = true)
    public List<String> getCheckConstraints() {
        return this.checkConstraints.stream().map((Function<? super Object, ?>)CheckConstraint::getConstraint).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public List<CheckConstraint> getChecks() {
        return Collections.unmodifiableList((List<? extends CheckConstraint>)this.checkConstraints);
    }
    
    @Override
    public String getExportIdentifier() {
        return qualify(this.render(this.catalog), this.render(this.schema), this.name.render());
    }
    
    private String render(final Identifier identifier) {
        return (identifier == null) ? null : identifier.render();
    }
    
    @Internal
    public void reorderColumns(final List<Column> columns) {
        assert this.columns.size() == columns.size() && this.columns.values().containsAll(columns);
        this.columns.clear();
        for (final Column column : columns) {
            this.columns.put(column.getCanonicalName(), column);
        }
    }
    
    public String getViewQuery() {
        return this.viewQuery;
    }
    
    public void setViewQuery(final String viewQuery) {
        this.viewQuery = viewQuery;
    }
    
    @Deprecated
    public void addInitCommand(final InitCommand command) {
        this.addInitCommand(ignored -> command);
    }
    
    public void addInitCommand(final Function<SqlStringGenerationContext, InitCommand> commandProducer) {
        if (this.initCommandProducers == null) {
            this.initCommandProducers = new ArrayList<Function<SqlStringGenerationContext, InitCommand>>();
        }
        this.initCommandProducers.add(commandProducer);
    }
    
    public List<InitCommand> getInitCommands(final SqlStringGenerationContext context) {
        if (this.initCommandProducers == null) {
            return Collections.emptyList();
        }
        final List<InitCommand> initCommands = new ArrayList<InitCommand>();
        for (final Function<SqlStringGenerationContext, InitCommand> producer : this.initCommandProducers) {
            initCommands.add(producer.apply(context));
        }
        return Collections.unmodifiableList((List<? extends InitCommand>)initCommands);
    }
    
    static {
        log = Logger.getLogger(Table.class);
        EMPTY_COLUMN_ARRAY = new Column[0];
    }
    
    public static class ForeignKeyKey implements Serializable
    {
        private final String referencedClassName;
        private final Column[] columns;
        private final Column[] referencedColumns;
        
        ForeignKeyKey(final List<Column> columns, final String referencedClassName, final List<Column> referencedColumns) {
            Objects.requireNonNull(columns);
            Objects.requireNonNull(referencedClassName);
            this.referencedClassName = referencedClassName;
            this.columns = columns.toArray(Table.EMPTY_COLUMN_ARRAY);
            this.referencedColumns = ((referencedColumns != null) ? referencedColumns.toArray(Table.EMPTY_COLUMN_ARRAY) : Table.EMPTY_COLUMN_ARRAY);
        }
        
        @Override
        public int hashCode() {
            return Arrays.hashCode(this.columns) + Arrays.hashCode(this.referencedColumns);
        }
        
        @Override
        public boolean equals(final Object other) {
            if (!(other instanceof ForeignKeyKey)) {
                return false;
            }
            final ForeignKeyKey fkk = (ForeignKeyKey)other;
            return Arrays.equals(fkk.columns, this.columns) && Arrays.equals(fkk.referencedColumns, this.referencedColumns);
        }
        
        @Override
        public String toString() {
            return "ForeignKeyKey{columns=" + Arrays.toString(this.columns) + ", referencedClassName='" + this.referencedClassName + "', referencedColumns=" + Arrays.toString(this.referencedColumns);
        }
    }
}
