// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.List;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class UserDefinedObjectType extends AbstractUserDefinedType
{
    private final Map<String, Column> columns;
    private int[] orderMapping;
    private String comment;
    
    public UserDefinedObjectType(final String contributor, final Namespace namespace, final Identifier physicalTypeName) {
        super(contributor, namespace, physicalTypeName);
        this.columns = new LinkedHashMap<String, Column>();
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
            this.columns.put(column.getCanonicalName(), column);
            column.uniqueInteger = this.columns.size();
        }
        else {
            column.uniqueInteger = old.uniqueInteger;
        }
    }
    
    public int getColumnSpan() {
        return this.columns.size();
    }
    
    public Collection<Column> getColumns() {
        return this.columns.values();
    }
    
    public boolean containsColumn(final Column column) {
        return this.columns.containsValue(column);
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    @Internal
    public void reorderColumns(final List<Column> columns) {
        if (this.orderMapping != null) {
            return;
        }
        this.orderMapping = new int[columns.size()];
        int i = 0;
        for (final Column column : this.columns.values()) {
            this.orderMapping[columns.indexOf(column)] = i++;
        }
        this.columns.clear();
        for (final Column column : columns) {
            this.columns.put(column.getCanonicalName(), column);
        }
    }
    
    @Internal
    public int[] getOrderMapping() {
        return this.orderMapping;
    }
}
