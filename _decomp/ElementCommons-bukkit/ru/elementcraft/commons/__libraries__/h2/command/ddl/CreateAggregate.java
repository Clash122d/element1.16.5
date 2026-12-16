// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.schema.UserAggregate;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class CreateAggregate extends SchemaCommand
{
    private String name;
    private String javaClassMethod;
    private boolean ifNotExists;
    private boolean force;
    
    public CreateAggregate(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    @Override
    public long update() {
        this.session.getUser().checkAdmin();
        final Database database = this.session.getDatabase();
        final Schema schema = this.getSchema();
        if (schema.findFunctionOrAggregate(this.name) != null) {
            if (!this.ifNotExists) {
                throw DbException.get(90076, this.name);
            }
        }
        else {
            database.addSchemaObject(this.session, new UserAggregate(schema, this.getObjectId(), this.name, this.javaClassMethod, this.force));
        }
        return 0L;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public void setJavaClassMethod(final String javaClassMethod) {
        this.javaClassMethod = javaClassMethod;
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    public void setForce(final boolean force) {
        this.force = force;
    }
    
    @Override
    public int getType() {
        return 22;
    }
}
