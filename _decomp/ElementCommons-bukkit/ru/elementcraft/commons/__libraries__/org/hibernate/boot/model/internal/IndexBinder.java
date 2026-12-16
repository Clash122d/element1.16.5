// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.UniqueConstraint;
import java.util.List;
import java.util.ArrayList;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Index;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitIndexNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitUniqueKeyNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Formula;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

class IndexBinder
{
    private final MetadataBuildingContext context;
    
    IndexBinder(final MetadataBuildingContext context) {
        this.context = context;
    }
    
    private Database getDatabase() {
        return this.context.getMetadataCollector().getDatabase();
    }
    
    private ImplicitNamingStrategy getImplicitNamingStrategy() {
        return this.context.getBuildingOptions().getImplicitNamingStrategy();
    }
    
    private PhysicalNamingStrategy getPhysicalNamingStrategy() {
        return this.context.getBuildingOptions().getPhysicalNamingStrategy();
    }
    
    private Dialect getDialect() {
        return this.getDatabase().getJdbcEnvironment().getDialect();
    }
    
    private Selectable selectable(final Table table, final String columnNameOrFormula) {
        if (columnNameOrFormula.startsWith("(")) {
            return new Formula(columnNameOrFormula);
        }
        return this.createColumn(columnNameOrFormula);
    }
    
    private Column column(final Table table, final String columnName) {
        return this.createColumn(columnName);
    }
    
    private Column createColumn(final String logicalName) {
        final Database database = this.getDatabase();
        final String physicalName = this.getPhysicalNamingStrategy().toPhysicalColumnName(database.toIdentifier(logicalName), database.getJdbcEnvironment()).render(this.getDialect());
        return new Column(physicalName);
    }
    
    private Selectable[] selectables(final Table table, final String name, final String[] columnNames) {
        final int size = columnNames.length;
        if (size == 0) {
            throw new AnnotationException("Index" + (StringHelper.isEmpty(name) ? "" : (" '" + name)) + " on table '" + table.getName() + "' has no columns");
        }
        final Selectable[] columns = new Selectable[size];
        for (int index = 0; index < size; ++index) {
            final String columnName = columnNames[index];
            if (StringHelper.isEmpty(columnName)) {
                throw new AnnotationException("Index" + (StringHelper.isEmpty(name) ? "" : (" '" + name)) + " on table '" + table.getName() + "' has an empty column name");
            }
            columns[index] = this.selectable(table, columnName);
        }
        return columns;
    }
    
    private Column[] columns(final Table table, final String name, final String[] columnNames) {
        final int size = columnNames.length;
        if (size == 0) {
            throw new AnnotationException("Unique constraint" + (StringHelper.isEmpty(name) ? "" : (" '" + name)) + " on table '" + table.getName() + "' has no columns");
        }
        final Column[] columns = new Column[size];
        for (int index = 0; index < size; ++index) {
            final String columnName = columnNames[index];
            if (StringHelper.isEmpty(columnName)) {
                throw new AnnotationException("Unique constraint" + (StringHelper.isEmpty(name) ? "" : (" '" + name)) + " on table '" + table.getName() + "' has an empty column name");
            }
            columns[index] = this.column(table, columnName);
        }
        return columns;
    }
    
    private void createIndexOrUniqueKey(final Table table, final String originalKeyName, final boolean nameExplicit, final String[] columnNames, final String[] orderings, final boolean unique, final Selectable[] columns) {
        final IndexOrUniqueKeyNameSource source = new IndexOrUniqueKeyNameSource(this.context, table, columnNames, originalKeyName);
        boolean hasFormula = false;
        for (final Selectable selectable : columns) {
            if (selectable.isFormula()) {
                hasFormula = true;
            }
        }
        if (unique && !hasFormula) {
            final String keyName = this.getImplicitNamingStrategy().determineUniqueKeyName(source).render(this.getDialect());
            final UniqueKey uniqueKey = table.getOrCreateUniqueKey(keyName);
            uniqueKey.setExplicit(true);
            uniqueKey.setNameExplicit(nameExplicit);
            for (int i = 0; i < columns.length; ++i) {
                uniqueKey.addColumn((Column)columns[i], (orderings != null) ? orderings[i] : null);
            }
        }
        else {
            final String keyName = this.getImplicitNamingStrategy().determineIndexName(source).render(this.getDialect());
            final Index index = table.getOrCreateIndex(keyName);
            index.setUnique(unique);
            for (int i = 0; i < columns.length; ++i) {
                index.addColumn(columns[i], (orderings != null) ? orderings[i] : null);
            }
        }
    }
    
    void bindIndexes(final Table table, final ru.elementcraft.commons.__libraries__.jakarta.persistence.Index[] indexes) {
        for (final ru.elementcraft.commons.__libraries__.jakarta.persistence.Index index : indexes) {
            final StringTokenizer tokenizer = new StringTokenizer(index.columnList(), ",");
            final List<String> parsed = new ArrayList<String>();
            while (tokenizer.hasMoreElements()) {
                final String trimmed = tokenizer.nextToken().trim();
                if (!trimmed.isEmpty()) {
                    parsed.add(trimmed);
                }
            }
            final String[] columnExpressions = new String[parsed.size()];
            final String[] ordering = new String[parsed.size()];
            this.initializeColumns(columnExpressions, ordering, parsed);
            final String name = index.name();
            final boolean unique = index.unique();
            this.createIndexOrUniqueKey(table, name, !name.isEmpty(), columnExpressions, ordering, unique, this.selectables(table, name, columnExpressions));
        }
    }
    
    void bindUniqueConstraints(final Table table, final UniqueConstraint[] constraints) {
        for (final UniqueConstraint constraint : constraints) {
            final String name = constraint.name();
            final String[] columnNames = constraint.columnNames();
            this.createIndexOrUniqueKey(table, name, !name.isEmpty(), columnNames, null, true, this.columns(table, name, columnNames));
        }
    }
    
    private void initializeColumns(final String[] columns, final String[] ordering, final List<String> list) {
        for (int i = 0, size = list.size(); i < size; ++i) {
            final String description = list.get(i);
            final String tmp = description.toLowerCase(Locale.ROOT);
            if (tmp.endsWith(" desc")) {
                columns[i] = description.substring(0, description.length() - 5);
                ordering[i] = "desc";
            }
            else if (tmp.endsWith(" asc")) {
                columns[i] = description.substring(0, description.length() - 4);
                ordering[i] = "asc";
            }
            else {
                columns[i] = description;
                ordering[i] = null;
            }
        }
    }
    
    private List<Identifier> toIdentifiers(final String[] names) {
        if (names == null) {
            return Collections.emptyList();
        }
        final List<Identifier> columnNames = (List<Identifier>)CollectionHelper.arrayList(names.length);
        for (final String name : names) {
            columnNames.add(this.getDatabase().toIdentifier(name));
        }
        return columnNames;
    }
    
    private class IndexOrUniqueKeyNameSource implements ImplicitIndexNameSource, ImplicitUniqueKeyNameSource
    {
        private final MetadataBuildingContext buildingContext;
        private final Table table;
        private final String[] columnNames;
        private final String originalKeyName;
        private List<Identifier> columnNameIdentifiers;
        
        public IndexOrUniqueKeyNameSource(final MetadataBuildingContext buildingContext, final Table table, final String[] columnNames, final String originalKeyName) {
            this.buildingContext = buildingContext;
            this.table = table;
            this.columnNames = columnNames;
            this.originalKeyName = originalKeyName;
        }
        
        @Override
        public MetadataBuildingContext getBuildingContext() {
            return this.buildingContext;
        }
        
        @Override
        public Identifier getTableName() {
            return this.table.getNameIdentifier();
        }
        
        @Override
        public List<Identifier> getColumnNames() {
            if (this.columnNameIdentifiers == null) {
                this.columnNameIdentifiers = IndexBinder.this.toIdentifiers(this.columnNames);
            }
            return this.columnNameIdentifiers;
        }
        
        @Override
        public Identifier getUserProvidedIdentifier() {
            return (this.originalKeyName != null) ? Identifier.toIdentifier(this.originalKeyName) : null;
        }
    }
}
