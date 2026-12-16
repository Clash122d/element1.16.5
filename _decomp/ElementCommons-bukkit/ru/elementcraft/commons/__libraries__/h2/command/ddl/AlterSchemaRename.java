// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;

public class AlterSchemaRename extends DefineCommand
{
    private Schema oldSchema;
    private String newSchemaName;
    
    public AlterSchemaRename(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setOldSchema(final Schema oldSchema) {
        this.oldSchema = oldSchema;
    }
    
    public void setNewName(final String newSchemaName) {
        this.newSchemaName = newSchemaName;
    }
    
    @Override
    public long update() {
        this.session.getUser().checkSchemaAdmin();
        final Database database = this.session.getDatabase();
        if (!this.oldSchema.canDrop()) {
            throw DbException.get(90090, this.oldSchema.getName());
        }
        if (database.findSchema(this.newSchemaName) != null || this.newSchemaName.equals(this.oldSchema.getName())) {
            throw DbException.get(90078, this.newSchemaName);
        }
        database.renameDatabaseObject(this.session, this.oldSchema, this.newSchemaName);
        final ArrayList list = new ArrayList();
        final Iterator<Schema> iterator = database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            iterator.next().getAll(list);
            final Iterator iterator2 = list.iterator();
            while (iterator2.hasNext()) {
                database.updateMeta(this.session, (DbObject)iterator2.next());
            }
            list.clear();
        }
        return 0L;
    }
    
    @Override
    public int getType() {
        return 2;
    }
}
