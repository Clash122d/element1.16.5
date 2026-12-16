// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.schema.TriggerObject;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class DropTrigger extends SchemaCommand
{
    private String triggerName;
    private boolean ifExists;
    
    public DropTrigger(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    public void setTriggerName(final String triggerName) {
        this.triggerName = triggerName;
    }
    
    @Override
    public long update() {
        final Database database = this.session.getDatabase();
        final TriggerObject trigger = this.getSchema().findTrigger(this.triggerName);
        if (trigger == null) {
            if (!this.ifExists) {
                throw DbException.get(90042, this.triggerName);
            }
        }
        else {
            this.session.getUser().checkTableRight(trigger.getTable(), 32);
            database.removeSchemaObject(this.session, trigger);
        }
        return 0L;
    }
    
    @Override
    public int getType() {
        return 45;
    }
}
