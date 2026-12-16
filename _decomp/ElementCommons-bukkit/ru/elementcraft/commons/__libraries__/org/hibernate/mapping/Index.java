// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;

public class Index implements Exportable, Serializable
{
    private Identifier name;
    private Table table;
    private boolean unique;
    private final List<Selectable> selectables;
    private final Map<Selectable, String> selectableOrderMap;
    
    public Index() {
        this.selectables = new ArrayList<Selectable>();
        this.selectableOrderMap = new HashMap<Selectable, String>();
    }
    
    @Deprecated(forRemoval = true)
    public static String buildSqlDropIndexString(final String name, final String tableName) {
        return "drop index " + StringHelper.qualify(tableName, name);
    }
    
    @Deprecated(forRemoval = true)
    public static String buildSqlCreateIndexString(final Dialect dialect, final String name, final String tableName, final List<Column> columns, final Map<Column, String> columnOrderMap, final boolean unique) {
        final StringBuilder statement = new StringBuilder(dialect.getCreateIndexString(unique)).append(" ").append(dialect.qualifyIndexName() ? name : StringHelper.unqualify(name)).append(" on ").append(tableName).append(" (");
        boolean first = true;
        for (final Column column : columns) {
            if (first) {
                first = false;
            }
            else {
                statement.append(", ");
            }
            statement.append(column.getQuotedName(dialect));
            if (columnOrderMap.containsKey(column)) {
                statement.append(" ").append(columnOrderMap.get(column));
            }
        }
        statement.append(")");
        statement.append(dialect.getCreateIndexTail(unique, columns));
        return statement.toString();
    }
    
    @Deprecated(forRemoval = true)
    public static String buildSqlCreateIndexString(final SqlStringGenerationContext context, final String name, final Table table, final List<Column> columns, final Map<Column, String> columnOrderMap, final boolean unique, final Metadata metadata) {
        return buildSqlCreateIndexString(context.getDialect(), name, context.format(table.getQualifiedTableName()), columns, columnOrderMap, unique);
    }
    
    public Table getTable() {
        return this.table;
    }
    
    public void setTable(final Table table) {
        this.table = table;
    }
    
    public void setUnique(final boolean unique) {
        this.unique = unique;
    }
    
    public boolean isUnique() {
        return this.unique;
    }
    
    public int getColumnSpan() {
        return this.selectables.size();
    }
    
    public List<Selectable> getSelectables() {
        return Collections.unmodifiableList((List<? extends Selectable>)this.selectables);
    }
    
    public Map<Selectable, String> getSelectableOrderMap() {
        return Collections.unmodifiableMap((Map<? extends Selectable, ? extends String>)this.selectableOrderMap);
    }
    
    @Deprecated(since = "6.3")
    public List<Column> getColumns() {
        return this.selectables.stream().map(s -> s).collect((Collector<? super Object, ?, List<Column>>)Collectors.toUnmodifiableList());
    }
    
    @Deprecated(since = "6.3")
    public Map<Column, String> getColumnOrderMap() {
        return this.selectableOrderMap.entrySet().stream().collect(Collectors.toUnmodifiableMap(e -> e.getKey(), (Function<? super Object, ? extends String>)Map.Entry::getValue));
    }
    
    public void addColumn(final Selectable selectable) {
        if (!this.selectables.contains(selectable)) {
            this.selectables.add(selectable);
        }
    }
    
    public void addColumn(final Selectable selectable, final String order) {
        this.addColumn(selectable);
        if (StringHelper.isNotEmpty(order)) {
            this.selectableOrderMap.put(selectable, order);
        }
    }
    
    @Deprecated(since = "6.3", forRemoval = true)
    public void addColumns(final List<Column> extraColumns) {
        for (final Column column : extraColumns) {
            this.addColumn(column);
        }
    }
    
    @Deprecated(since = "6.3", forRemoval = true)
    public boolean containsColumn(final Column column) {
        return this.selectables.contains(column);
    }
    
    public String getName() {
        return (this.name == null) ? null : this.name.getText();
    }
    
    public void setName(final String name) {
        this.name = Identifier.toIdentifier(name);
    }
    
    public String getQuotedName(final Dialect dialect) {
        return (this.name == null) ? null : this.name.render(dialect);
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.getName();
    }
    
    @Override
    public String getExportIdentifier() {
        return StringHelper.qualify(this.getTable().getExportIdentifier(), "IDX-" + this.getName());
    }
}
