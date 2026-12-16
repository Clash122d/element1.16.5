// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.schema.UserAggregate;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class DropAggregate extends SchemaOwnerCommand
{
    private String name;
    private boolean ifExists;
    
    public DropAggregate(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    @Override
    long update(final Schema schema) {
        final Database database = this.session.getDatabase();
        final UserAggregate aggregate = schema.findAggregate(this.name);
        if (aggregate == null) {
            if (!this.ifExists) {
                throw DbException.get(90132, this.name);
            }
        }
        else {
            database.removeSchemaObject(this.session, aggregate);
        }
        return 0L;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    @Override
    public int getType() {
        return 36;
    }
}
