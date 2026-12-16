// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public abstract class AlterTable extends SchemaCommand
{
    String tableName;
    boolean ifTableExists;
    
    AlterTable(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public final void setTableName(final String tableName) {
        this.tableName = tableName;
    }
    
    public final void setIfTableExists(final boolean ifTableExists) {
        this.ifTableExists = ifTableExists;
    }
    
    @Override
    public final long update() {
        final Table tableOrView = this.getSchema().findTableOrView(this.session, this.tableName);
        if (tableOrView != null) {
            this.session.getUser().checkTableRight(tableOrView, 32);
            return this.update(tableOrView);
        }
        if (this.ifTableExists) {
            return 0L;
        }
        throw DbException.get(42102, this.tableName);
    }
    
    abstract long update(final Table p0);
}
