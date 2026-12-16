// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import java.util.List;

public class AssociationKey
{
    private final String table;
    private final List<String> columns;
    private String str;
    
    public AssociationKey(final String table, final List<String> columns) {
        this.table = table;
        this.columns = columns;
    }
    
    public String getTable() {
        return this.table;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AssociationKey that = (AssociationKey)o;
        return this.table.equals(that.table) && this.columns.equals(that.columns);
    }
    
    @Override
    public int hashCode() {
        return this.table.hashCode();
    }
    
    @Override
    public String toString() {
        if (this.str == null) {
            this.str = "AssociationKey(table=" + this.table + ", columns={" + String.join(",", this.columns) + "})";
        }
        return this.str;
    }
}
