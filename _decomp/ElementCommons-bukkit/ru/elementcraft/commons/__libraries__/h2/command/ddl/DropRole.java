// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.Role;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class DropRole extends DefineCommand
{
    private String roleName;
    private boolean ifExists;
    
    public DropRole(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setRoleName(final String roleName) {
        this.roleName = roleName;
    }
    
    @Override
    public long update() {
        this.session.getUser().checkAdmin();
        final Database database = this.session.getDatabase();
        final Role role = database.findRole(this.roleName);
        if (role == null) {
            if (!this.ifExists) {
                throw DbException.get(90070, this.roleName);
            }
        }
        else {
            if (role == database.getPublicRole()) {
                throw DbException.get(90091, this.roleName);
            }
            role.checkOwnsNoSchemas();
            database.removeDatabaseObject(this.session, role);
        }
        return 0L;
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    @Override
    public int getType() {
        return 41;
    }
}
