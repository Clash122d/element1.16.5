// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class AlterTableRename extends AlterTable
{
    private String newTableName;
    private boolean hidden;
    
    public AlterTableRename(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setNewTableName(final String newTableName) {
        this.newTableName = newTableName;
    }
    
    public long update(final Table table) {
        final Database database = this.session.getDatabase();
        final Table tableOrView = this.getSchema().findTableOrView(this.session, this.newTableName);
        if (tableOrView != null && this.hidden && this.newTableName.equals(table.getName())) {
            if (!tableOrView.isHidden()) {
                tableOrView.setHidden(this.hidden);
                table.setHidden(true);
                database.updateMeta(this.session, table);
            }
            return 0L;
        }
        if (tableOrView != null || this.newTableName.equals(table.getName())) {
            throw DbException.get(42101, this.newTableName);
        }
        if (table.isTemporary()) {
            throw DbException.getUnsupportedException("temp table");
        }
        database.renameSchemaObject(this.session, table, this.newTableName);
        return 0L;
    }
    
    @Override
    public int getType() {
        return 15;
    }
    
    public void setHidden(final boolean hidden) {
        this.hidden = hidden;
    }
}
