// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.schema;

import ru.elementcraft.commons.__libraries__.h2.table.InformationSchemaTable;
import ru.elementcraft.commons.__libraries__.h2.table.InformationSchemaTableLegacy;
import java.util.Collections;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.HashMap;

public final class InformationSchema extends MetaSchema
{
    private volatile HashMap<String, Table> newTables;
    private volatile HashMap<String, Table> oldTables;
    
    public InformationSchema(final Database database, final User user) {
        super(database, -1, database.sysIdentifier("INFORMATION_SCHEMA"), user);
    }
    
    @Override
    protected Map<String, Table> getMap(final SessionLocal sessionLocal) {
        if (sessionLocal == null) {
            return Collections.emptyMap();
        }
        final boolean oldInformationSchema = sessionLocal.isOldInformationSchema();
        HashMap<String, Table> fillMap = oldInformationSchema ? this.oldTables : this.newTables;
        if (fillMap == null) {
            fillMap = this.fillMap(oldInformationSchema);
        }
        return fillMap;
    }
    
    private synchronized HashMap<String, Table> fillMap(final boolean b) {
        Map<K, V> stringMap = (Map<K, V>)(b ? this.oldTables : this.newTables);
        if (stringMap == null) {
            stringMap = (Map<K, V>)this.database.newStringMap(64);
            if (b) {
                for (int i = 0; i < 36; ++i) {
                    final InformationSchemaTableLegacy value = new InformationSchemaTableLegacy(this, -1 - i, i);
                    ((HashMap<String, InformationSchemaTableLegacy>)stringMap).put(value.getName(), value);
                }
                this.oldTables = (HashMap<String, Table>)stringMap;
            }
            else {
                for (int j = 0; j < 35; ++j) {
                    final InformationSchemaTable value2 = new InformationSchemaTable(this, -1 - j, j);
                    ((HashMap<String, InformationSchemaTableLegacy>)stringMap).put(value2.getName(), (InformationSchemaTableLegacy)value2);
                }
                this.newTables = (HashMap<String, Table>)stringMap;
            }
        }
        return (HashMap<String, Table>)stringMap;
    }
}
