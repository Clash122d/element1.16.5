// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.constraint;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;

public class DomainColumnResolver implements ColumnResolver
{
    private final Column column;
    private Value value;
    private String name;
    
    public DomainColumnResolver(final TypeInfo typeInfo) {
        this.column = new Column("VALUE", typeInfo);
    }
    
    public void setValue(final Value value) {
        this.value = value;
    }
    
    @Override
    public Value getValue(final Column column) {
        return this.value;
    }
    
    @Override
    public Column[] getColumns() {
        return new Column[] { this.column };
    }
    
    @Override
    public Column findColumn(final String s) {
        return null;
    }
    
    void setColumnName(final String name) {
        this.name = name;
    }
    
    void resetColumnName() {
        this.name = null;
    }
    
    public String getColumnName() {
        return this.name;
    }
    
    public TypeInfo getValueType() {
        return this.column.getType();
    }
}
