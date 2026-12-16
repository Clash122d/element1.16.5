// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.schema.TriggerObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class CreateTrigger extends SchemaCommand
{
    private String triggerName;
    private boolean ifNotExists;
    private boolean insteadOf;
    private boolean before;
    private int typeMask;
    private boolean rowBased;
    private int queueSize;
    private boolean noWait;
    private String tableName;
    private String triggerClassName;
    private String triggerSource;
    private boolean force;
    private boolean onRollback;
    
    public CreateTrigger(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
        this.queueSize = 1024;
    }
    
    public void setInsteadOf(final boolean insteadOf) {
        this.insteadOf = insteadOf;
    }
    
    public void setBefore(final boolean before) {
        this.before = before;
    }
    
    public void setTriggerClassName(final String triggerClassName) {
        this.triggerClassName = triggerClassName;
    }
    
    public void setTriggerSource(final String triggerSource) {
        this.triggerSource = triggerSource;
    }
    
    public void setTypeMask(final int typeMask) {
        this.typeMask = typeMask;
    }
    
    public void setRowBased(final boolean rowBased) {
        this.rowBased = rowBased;
    }
    
    public void setQueueSize(final int queueSize) {
        this.queueSize = queueSize;
    }
    
    public void setNoWait(final boolean noWait) {
        this.noWait = noWait;
    }
    
    public void setTableName(final String tableName) {
        this.tableName = tableName;
    }
    
    public void setTriggerName(final String triggerName) {
        this.triggerName = triggerName;
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    @Override
    public long update() {
        this.session.getUser().checkAdmin();
        final Database database = this.session.getDatabase();
        if (this.getSchema().findTrigger(this.triggerName) == null) {
            if ((this.typeMask & 0x8) != 0x0) {
                if (this.rowBased) {
                    throw DbException.get(90005, "SELECT + FOR EACH ROW");
                }
                if (this.onRollback) {
                    throw DbException.get(90005, "SELECT + ROLLBACK");
                }
            }
            else if ((this.typeMask & 0x7) == 0x0) {
                if (this.onRollback) {
                    throw DbException.get(90005, "(!INSERT & !UPDATE & !DELETE) + ROLLBACK");
                }
                throw DbException.getInternalError();
            }
            final int objectId = this.getObjectId();
            final Table tableOrView = this.getSchema().getTableOrView(this.session, this.tableName);
            final TriggerObject triggerObject = new TriggerObject(this.getSchema(), objectId, this.triggerName, tableOrView);
            triggerObject.setInsteadOf(this.insteadOf);
            triggerObject.setBefore(this.before);
            triggerObject.setNoWait(this.noWait);
            triggerObject.setQueueSize(this.queueSize);
            triggerObject.setRowBased(this.rowBased);
            triggerObject.setTypeMask(this.typeMask);
            triggerObject.setOnRollback(this.onRollback);
            if (this.triggerClassName != null) {
                triggerObject.setTriggerClassName(this.triggerClassName, this.force);
            }
            else {
                triggerObject.setTriggerSource(this.triggerSource, this.force);
            }
            database.addSchemaObject(this.session, triggerObject);
            tableOrView.addTrigger(triggerObject);
            return 0L;
        }
        if (this.ifNotExists) {
            return 0L;
        }
        throw DbException.get(90041, this.triggerName);
    }
    
    public void setForce(final boolean force) {
        this.force = force;
    }
    
    public void setOnRollback(final boolean onRollback) {
        this.onRollback = onRollback;
    }
    
    @Override
    public int getType() {
        return 31;
    }
}
