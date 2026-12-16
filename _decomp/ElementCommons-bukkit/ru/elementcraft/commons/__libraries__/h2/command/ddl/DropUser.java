// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class DropUser extends DefineCommand
{
    private boolean ifExists;
    private String userName;
    
    public DropUser(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    public void setUserName(final String userName) {
        this.userName = userName;
    }
    
    @Override
    public long update() {
        this.session.getUser().checkAdmin();
        final Database database = this.session.getDatabase();
        final User user = database.findUser(this.userName);
        if (user == null) {
            if (!this.ifExists) {
                throw DbException.get(90032, this.userName);
            }
        }
        else {
            if (user == this.session.getUser()) {
                int n = 0;
                for (final RightOwner rightOwner : database.getAllUsersAndRoles()) {
                    if (rightOwner instanceof User && ((User)rightOwner).isAdmin()) {
                        ++n;
                    }
                }
                if (n == 1) {
                    throw DbException.get(90019);
                }
            }
            user.checkOwnsNoSchemas();
            database.removeDatabaseObject(this.session, user);
        }
        return 0L;
    }
    
    @Override
    public boolean isTransactional() {
        return false;
    }
    
    @Override
    public int getType() {
        return 46;
    }
}
