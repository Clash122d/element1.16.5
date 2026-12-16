// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.schema;

import java.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;

public abstract class MetaSchema extends Schema
{
    public MetaSchema(final Database database, final int n, final String s, final User user) {
        super(database, n, s, user, true);
    }
    
    @Override
    public Table findTableOrView(final SessionLocal sessionLocal, final String s) {
        final Table table = this.getMap(sessionLocal).get(s);
        if (table != null) {
            return table;
        }
        return super.findTableOrView(sessionLocal, s);
    }
    
    @Override
    public Collection<Table> getAllTablesAndViews(final SessionLocal sessionLocal) {
        final Collection<Table> allTablesAndViews = super.getAllTablesAndViews(sessionLocal);
        if (sessionLocal == null) {
            return allTablesAndViews;
        }
        final Collection<Table> values = this.getMap(sessionLocal).values();
        if (allTablesAndViews.isEmpty()) {
            return values;
        }
        final ArrayList list = new ArrayList(values.size() + allTablesAndViews.size());
        list.addAll((Collection)values);
        list.addAll((Collection)allTablesAndViews);
        return (Collection<Table>)list;
    }
    
    @Override
    public Table getTableOrView(final SessionLocal sessionLocal, final String s) {
        final Table table = this.getMap(sessionLocal).get(s);
        if (table != null) {
            return table;
        }
        return super.getTableOrView(sessionLocal, s);
    }
    
    @Override
    public Table getTableOrViewByName(final SessionLocal sessionLocal, final String s) {
        final Table table = this.getMap(sessionLocal).get(s);
        if (table != null) {
            return table;
        }
        return super.getTableOrViewByName(sessionLocal, s);
    }
    
    protected abstract Map<String, Table> getMap(final SessionLocal p0);
    
    @Override
    public boolean isEmpty() {
        return false;
    }
}
