// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.schema.MetaSchema;

public final class PgCatalogSchema extends MetaSchema
{
    private volatile HashMap<String, Table> tables;
    
    public PgCatalogSchema(final Database database, final User user) {
        super(database, -1000, database.sysIdentifier("PG_CATALOG"), user);
    }
    
    @Override
    protected Map<String, Table> getMap(final SessionLocal sessionLocal) {
        HashMap<String, Table> hashMap = this.tables;
        if (hashMap == null) {
            hashMap = this.fillMap();
        }
        return hashMap;
    }
    
    private synchronized HashMap<String, Table> fillMap() {
        Map<K, V> tables = (Map<K, V>)this.tables;
        if (tables == null) {
            tables = (Map<K, V>)this.database.newStringMap();
            for (int i = 0; i < 19; ++i) {
                final PgCatalogTable value = new PgCatalogTable(this, -1000 - i, i);
                ((HashMap<String, PgCatalogTable>)tables).put(value.getName(), value);
            }
            this.tables = (HashMap<String, Table>)tables;
        }
        return (HashMap<String, Table>)tables;
    }
}
