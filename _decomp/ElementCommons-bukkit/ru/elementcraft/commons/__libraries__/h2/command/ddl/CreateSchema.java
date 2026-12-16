// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.ArrayList;

public class CreateSchema extends DefineCommand
{
    private String schemaName;
    private String authorization;
    private boolean ifNotExists;
    private ArrayList<String> tableEngineParams;
    
    public CreateSchema(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    @Override
    public long update() {
        this.session.getUser().checkSchemaAdmin();
        final Database database = this.session.getDatabase();
        final RightOwner userOrRole = database.findUserOrRole(this.authorization);
        if (userOrRole == null) {
            throw DbException.get(90071, this.authorization);
        }
        if (database.findSchema(this.schemaName) == null) {
            final Schema schema = new Schema(database, this.getObjectId(), this.schemaName, userOrRole, false);
            schema.setTableEngineParams(this.tableEngineParams);
            database.addDatabaseObject(this.session, schema);
            return 0L;
        }
        if (this.ifNotExists) {
            return 0L;
        }
        throw DbException.get(90078, this.schemaName);
    }
    
    public void setSchemaName(final String schemaName) {
        this.schemaName = schemaName;
    }
    
    public void setAuthorization(final String authorization) {
        this.authorization = authorization;
    }
    
    public void setTableEngineParams(final ArrayList<String> tableEngineParams) {
        this.tableEngineParams = tableEngineParams;
    }
    
    @Override
    public int getType() {
        return 28;
    }
}
