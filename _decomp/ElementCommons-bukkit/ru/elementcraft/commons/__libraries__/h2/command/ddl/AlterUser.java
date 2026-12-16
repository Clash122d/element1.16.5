// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.engine.User;

public class AlterUser extends DefineCommand
{
    private int type;
    private User user;
    private String newName;
    private Expression password;
    private Expression salt;
    private Expression hash;
    private boolean admin;
    
    public AlterUser(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setType(final int type) {
        this.type = type;
    }
    
    public void setNewName(final String newName) {
        this.newName = newName;
    }
    
    public void setUser(final User user) {
        this.user = user;
    }
    
    public void setAdmin(final boolean admin) {
        this.admin = admin;
    }
    
    public void setSalt(final Expression salt) {
        this.salt = salt;
    }
    
    public void setHash(final Expression hash) {
        this.hash = hash;
    }
    
    public void setPassword(final Expression password) {
        this.password = password;
    }
    
    @Override
    public long update() {
        final Database database = this.session.getDatabase();
        switch (this.type) {
            case 19: {
                if (this.user != this.session.getUser()) {
                    this.session.getUser().checkAdmin();
                }
                if (this.hash != null && this.salt != null) {
                    CreateUser.setSaltAndHash(this.user, this.session, this.salt, this.hash);
                    break;
                }
                CreateUser.setPassword(this.user, this.session, this.password);
                break;
            }
            case 18: {
                this.session.getUser().checkAdmin();
                if (database.findUser(this.newName) != null || this.newName.equals(this.user.getName())) {
                    throw DbException.get(90033, this.newName);
                }
                database.renameDatabaseObject(this.session, this.user, this.newName);
                break;
            }
            case 17: {
                this.session.getUser().checkAdmin();
                this.user.setAdmin(this.admin);
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.type);
            }
        }
        database.updateMeta(this.session, this.user);
        return 0L;
    }
    
    @Override
    public int getType() {
        return this.type;
    }
}
