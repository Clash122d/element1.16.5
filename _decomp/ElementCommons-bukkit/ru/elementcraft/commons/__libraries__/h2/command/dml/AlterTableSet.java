// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.SchemaCommand;

public class AlterTableSet extends SchemaCommand
{
    private boolean ifTableExists;
    private String tableName;
    private final int type;
    private final boolean value;
    private boolean checkExisting;
    
    public AlterTableSet(final SessionLocal sessionLocal, final Schema schema, final int type, final boolean value) {
        super(sessionLocal, schema);
        this.type = type;
        this.value = value;
    }
    
    public void setCheckExisting(final boolean checkExisting) {
        this.checkExisting = checkExisting;
    }
    
    @Override
    public boolean isTransactional() {
        return true;
    }
    
    public void setIfTableExists(final boolean ifTableExists) {
        this.ifTableExists = ifTableExists;
    }
    
    public void setTableName(final String tableName) {
        this.tableName = tableName;
    }
    
    @Override
    public long update() {
        final Table resolveTableOrView = this.getSchema().resolveTableOrView(this.session, this.tableName);
        if (resolveTableOrView == null) {
            if (this.ifTableExists) {
                return 0L;
            }
            throw DbException.get(42102, this.tableName);
        }
        else {
            this.session.getUser().checkTableRight(resolveTableOrView, 32);
            resolveTableOrView.lock(this.session, 2);
            switch (this.type) {
                case 55: {
                    resolveTableOrView.setCheckForeignKeyConstraints(this.session, this.value, this.value && this.checkExisting);
                    return 0L;
                }
                default: {
                    throw DbException.getInternalError("type=" + this.type);
                }
            }
        }
    }
    
    @Override
    public int getType() {
        return this.type;
    }
}
