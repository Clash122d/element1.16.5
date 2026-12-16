// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import java.util.HashMap;
import java.util.Map;

public class UniqueKey extends Constraint
{
    private final Map<Column, String> columnOrderMap;
    private boolean nameExplicit;
    private boolean explicit;
    
    public UniqueKey() {
        this.columnOrderMap = new HashMap<Column, String>();
    }
    
    @Deprecated(since = "6.2", forRemoval = true)
    @Override
    public String sqlConstraintString(final SqlStringGenerationContext context, final String constraintName, final String defaultCatalog, final String defaultSchema) {
        return "";
    }
    
    public void addColumn(final Column column, final String order) {
        this.addColumn(column);
        if (StringHelper.isNotEmpty(order)) {
            this.columnOrderMap.put(column, order);
        }
    }
    
    public Map<Column, String> getColumnOrderMap() {
        return this.columnOrderMap;
    }
    
    @Deprecated(forRemoval = true)
    @Override
    public String generatedConstraintNamePrefix() {
        return "UK_";
    }
    
    @Override
    public String getExportIdentifier() {
        return StringHelper.qualify(this.getTable().getExportIdentifier(), "UK-" + this.getName());
    }
    
    public boolean isNameExplicit() {
        return this.nameExplicit;
    }
    
    public void setNameExplicit(final boolean nameExplicit) {
        this.nameExplicit = nameExplicit;
    }
    
    public boolean isExplicit() {
        return this.explicit;
    }
    
    public void setExplicit(final boolean explicit) {
        this.explicit = explicit;
    }
    
    public boolean hasNullableColumn() {
        for (final Column column : this.getColumns()) {
            final Column tableColumn = this.getTable().getColumn(column);
            if (tableColumn != null && tableColumn.isNullable()) {
                return true;
            }
        }
        return false;
    }
}
