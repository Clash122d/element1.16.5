// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.schema.FunctionAlias;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class DropFunctionAlias extends SchemaOwnerCommand
{
    private String aliasName;
    private boolean ifExists;
    
    public DropFunctionAlias(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    @Override
    long update(final Schema schema) {
        final Database database = this.session.getDatabase();
        final FunctionAlias function = schema.findFunction(this.aliasName);
        if (function == null) {
            if (!this.ifExists) {
                throw DbException.get(90077, this.aliasName);
            }
        }
        else {
            database.removeSchemaObject(this.session, function);
        }
        return 0L;
    }
    
    public void setAliasName(final String aliasName) {
        this.aliasName = aliasName;
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    @Override
    public int getType() {
        return 39;
    }
}
