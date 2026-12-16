// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import java.util.Arrays;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.table.RangeTable;
import ru.elementcraft.commons.__libraries__.h2.table.DualTable;
import ru.elementcraft.commons.__libraries__.h2.table.MetaTable;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.security.SHA256;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;

public final class User extends RightOwner
{
    private final boolean systemUser;
    private byte[] salt;
    private byte[] passwordHash;
    private boolean admin;
    
    public User(final Database database, final int n, final String s, final boolean systemUser) {
        super(database, n, s, 13);
        this.systemUser = systemUser;
    }
    
    public void setAdmin(final boolean admin) {
        this.admin = admin;
    }
    
    public boolean isAdmin() {
        return this.admin;
    }
    
    public void setSaltAndHash(final byte[] salt, final byte[] passwordHash) {
        this.salt = salt;
        this.passwordHash = passwordHash;
    }
    
    public void setUserPasswordHash(final byte[] array) {
        if (array != null) {
            if (array.length == 0) {
                this.passwordHash = array;
                this.salt = array;
            }
            else {
                MathUtils.randomBytes(this.salt = new byte[8]);
                this.passwordHash = SHA256.getHashWithSalt(array, this.salt);
            }
        }
    }
    
    @Override
    public String getCreateSQL() {
        return this.getCreateSQL(true);
    }
    
    public String getCreateSQL(final boolean b) {
        final StringBuilder sb = new StringBuilder("CREATE USER IF NOT EXISTS ");
        this.getSQL(sb, 0);
        if (this.comment != null) {
            sb.append(" COMMENT ");
            StringUtils.quoteStringSQL(sb, this.comment);
        }
        if (b) {
            sb.append(" SALT '");
            StringUtils.convertBytesToHex(sb, this.salt).append("' HASH '");
            StringUtils.convertBytesToHex(sb, this.passwordHash).append('\'');
        }
        else {
            sb.append(" PASSWORD ''");
        }
        if (this.admin) {
            sb.append(" ADMIN");
        }
        return sb.toString();
    }
    
    boolean validateUserPasswordHash(byte[] keyPasswordHash) {
        if (keyPasswordHash.length == 0 && this.passwordHash.length == 0) {
            return true;
        }
        if (keyPasswordHash.length == 0) {
            keyPasswordHash = SHA256.getKeyPasswordHash(this.getName(), new char[0]);
        }
        return Utils.compareSecure(SHA256.getHashWithSalt(keyPasswordHash, this.salt), this.passwordHash);
    }
    
    public void checkAdmin() {
        if (!this.admin) {
            throw DbException.get(90040);
        }
    }
    
    public void checkSchemaAdmin() {
        if (!this.hasSchemaRight(null)) {
            throw DbException.get(90040);
        }
    }
    
    public void checkSchemaOwner(final Schema schema) {
        if (!this.hasSchemaRight(schema)) {
            throw DbException.get(90096, schema.getTraceSQL());
        }
    }
    
    private boolean hasSchemaRight(final Schema schema) {
        return this.admin || this.database.getPublicRole().isSchemaRightGrantedRecursive(schema) || this.isSchemaRightGrantedRecursive(schema);
    }
    
    public void checkTableRight(final Table table, final int n) {
        if (!this.hasTableRight(table, n)) {
            throw DbException.get(90096, table.getTraceSQL());
        }
    }
    
    public boolean hasTableRight(final Table table, final int n) {
        if (n != 1 && !this.systemUser) {
            table.checkWritingAllowed();
        }
        return this.admin || this.database.getPublicRole().isTableRightGrantedRecursive(table, n) || (table instanceof MetaTable || table instanceof DualTable || table instanceof RangeTable) || table.getTableType() == null || (table.isTemporary() && !table.isGlobalTemporary()) || this.isTableRightGrantedRecursive(table, n);
    }
    
    @Override
    public int getType() {
        return 2;
    }
    
    @Override
    public ArrayList<DbObject> getChildren() {
        final ArrayList list = new ArrayList();
        for (final Right e : this.database.getAllRights()) {
            if (e.getGrantee() == this) {
                list.add(e);
            }
        }
        for (final Schema e2 : this.database.getAllSchemas()) {
            if (e2.getOwner() == this) {
                list.add(e2);
            }
        }
        return list;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        for (final Right right : this.database.getAllRights()) {
            if (right.getGrantee() == this) {
                this.database.removeDatabaseObject(sessionLocal, right);
            }
        }
        this.database.removeMeta(sessionLocal, this.getId());
        this.salt = null;
        Arrays.fill(this.passwordHash, (byte)0);
        this.passwordHash = null;
        this.invalidate();
    }
}
