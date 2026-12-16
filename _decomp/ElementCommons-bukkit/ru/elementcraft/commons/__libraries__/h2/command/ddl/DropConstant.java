// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.schema.Constant;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class DropConstant extends SchemaOwnerCommand
{
    private String constantName;
    private boolean ifExists;
    
    public DropConstant(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    public void setConstantName(final String constantName) {
        this.constantName = constantName;
    }
    
    @Override
    long update(final Schema schema) {
        final Database database = this.session.getDatabase();
        final Constant constant = schema.findConstant(this.constantName);
        if (constant == null) {
            if (!this.ifExists) {
                throw DbException.get(90115, this.constantName);
            }
        }
        else {
            database.removeSchemaObject(this.session, constant);
        }
        return 0L;
    }
    
    @Override
    public int getType() {
        return 37;
    }
}
