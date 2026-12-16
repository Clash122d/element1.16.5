// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;

public class AlterIndexRename extends DefineCommand
{
    private boolean ifExists;
    private Schema oldSchema;
    private String oldIndexName;
    private String newIndexName;
    
    public AlterIndexRename(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    public void setOldSchema(final Schema oldSchema) {
        this.oldSchema = oldSchema;
    }
    
    public void setOldName(final String oldIndexName) {
        this.oldIndexName = oldIndexName;
    }
    
    public void setNewName(final String newIndexName) {
        this.newIndexName = newIndexName;
    }
    
    @Override
    public long update() {
        final Database database = this.session.getDatabase();
        final Index index = this.oldSchema.findIndex(this.session, this.oldIndexName);
        if (index == null) {
            if (!this.ifExists) {
                throw DbException.get(42112, this.newIndexName);
            }
            return 0L;
        }
        else {
            if (this.oldSchema.findIndex(this.session, this.newIndexName) != null || this.newIndexName.equals(this.oldIndexName)) {
                throw DbException.get(42111, this.newIndexName);
            }
            this.session.getUser().checkTableRight(index.getTable(), 32);
            database.renameSchemaObject(this.session, index, this.newIndexName);
            return 0L;
        }
    }
    
    @Override
    public int getType() {
        return 1;
    }
}
