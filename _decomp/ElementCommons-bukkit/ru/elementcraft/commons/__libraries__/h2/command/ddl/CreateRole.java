// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.engine.Role;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class CreateRole extends DefineCommand
{
    private String roleName;
    private boolean ifNotExists;
    
    public CreateRole(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    public void setRoleName(final String roleName) {
        this.roleName = roleName;
    }
    
    @Override
    public long update() {
        this.session.getUser().checkAdmin();
        final Database database = this.session.getDatabase();
        final RightOwner userOrRole = database.findUserOrRole(this.roleName);
        if (userOrRole == null) {
            database.addDatabaseObject(this.session, new Role(database, this.getObjectId(), this.roleName, false));
            return 0L;
        }
        if (!(userOrRole instanceof Role)) {
            throw DbException.get(90033, this.roleName);
        }
        if (this.ifNotExists) {
            return 0L;
        }
        throw DbException.get(90069, this.roleName);
    }
    
    @Override
    public int getType() {
        return 27;
    }
}
