// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.query;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;

public class AllColumnsForPlan
{
    private final TableFilter[] filters;
    private HashMap<Table, ArrayList<Column>> map;
    
    public AllColumnsForPlan(final TableFilter[] filters) {
        this.filters = filters;
    }
    
    public void add(final Column column) {
        ArrayList value = this.map.get(column.getTable());
        if (value == null) {
            value = new ArrayList();
            this.map.put(column.getTable(), value);
        }
        if (!value.contains(column)) {
            value.add(column);
        }
    }
    
    public ArrayList<Column> get(final Table key) {
        if (this.map == null) {
            this.map = new HashMap<Table, ArrayList<Column>>();
            ExpressionVisitor.allColumnsForTableFilters(this.filters, this);
        }
        return this.map.get(key);
    }
}
