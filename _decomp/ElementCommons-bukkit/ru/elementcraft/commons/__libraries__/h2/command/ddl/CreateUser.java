// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.security.SHA256;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public class CreateUser extends DefineCommand
{
    private String userName;
    private boolean admin;
    private Expression password;
    private Expression salt;
    private Expression hash;
    private boolean ifNotExists;
    private String comment;
    
    public CreateUser(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    public void setUserName(final String userName) {
        this.userName = userName;
    }
    
    public void setPassword(final Expression password) {
        this.password = password;
    }
    
    static void setSaltAndHash(final User user, final SessionLocal sessionLocal, final Expression expression, final Expression expression2) {
        user.setSaltAndHash(getByteArray(sessionLocal, expression), getByteArray(sessionLocal, expression2));
    }
    
    private static byte[] getByteArray(final SessionLocal sessionLocal, final Expression expression) {
        final Value value = expression.optimize(sessionLocal).getValue(sessionLocal);
        if (DataType.isBinaryStringType(value.getValueType())) {
            final byte[] bytes = value.getBytes();
            return (bytes == null) ? new byte[0] : bytes;
        }
        final String string = value.getString();
        return (string == null) ? new byte[0] : StringUtils.convertHexToBytes(string);
    }
    
    static void setPassword(final User user, final SessionLocal sessionLocal, final Expression expression) {
        final String string = expression.optimize(sessionLocal).getValue(sessionLocal).getString();
        final char[] array = (string == null) ? new char[0] : string.toCharArray();
        final String name = user.getName();
        byte[] keyPasswordHash;
        if (name.isEmpty() && array.length == 0) {
            keyPasswordHash = new byte[0];
        }
        else {
            keyPasswordHash = SHA256.getKeyPasswordHash(name, array);
        }
        user.setUserPasswordHash(keyPasswordHash);
    }
    
    @Override
    public long update() {
        this.session.getUser().checkAdmin();
        final Database database = this.session.getDatabase();
        final RightOwner userOrRole = database.findUserOrRole(this.userName);
        if (userOrRole == null) {
            final User user = new User(database, this.getObjectId(), this.userName, false);
            user.setAdmin(this.admin);
            user.setComment(this.comment);
            if (this.hash != null && this.salt != null) {
                setSaltAndHash(user, this.session, this.salt, this.hash);
            }
            else {
                if (this.password == null) {
                    throw DbException.getInternalError();
                }
                setPassword(user, this.session, this.password);
            }
            database.addDatabaseObject(this.session, user);
            return 0L;
        }
        if (!(userOrRole instanceof User)) {
            throw DbException.get(90069, this.userName);
        }
        if (this.ifNotExists) {
            return 0L;
        }
        throw DbException.get(90033, this.userName);
    }
    
    public void setSalt(final Expression salt) {
        this.salt = salt;
    }
    
    public void setHash(final Expression hash) {
        this.hash = hash;
    }
    
    public void setAdmin(final boolean admin) {
        this.admin = admin;
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    @Override
    public int getType() {
        return 32;
    }
}
