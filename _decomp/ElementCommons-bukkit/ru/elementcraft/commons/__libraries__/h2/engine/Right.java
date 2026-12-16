// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.table.Table;

public final class Right extends DbObject
{
    public static final int SELECT = 1;
    public static final int DELETE = 2;
    public static final int INSERT = 4;
    public static final int UPDATE = 8;
    public static final int ALTER_ANY_SCHEMA = 16;
    public static final int SCHEMA_OWNER = 32;
    public static final int ALL = 15;
    private RightOwner grantee;
    private Role grantedRole;
    private int grantedRight;
    private DbObject grantedObject;
    
    public Right(final Database database, final int i, final RightOwner grantee, final Role grantedRole) {
        super(database, i, "RIGHT_" + i, 13);
        this.grantee = grantee;
        this.grantedRole = grantedRole;
    }
    
    public Right(final Database database, final int i, final RightOwner grantee, final int grantedRight, final DbObject grantedObject) {
        super(database, i, Integer.toString(i), 13);
        this.grantee = grantee;
        this.grantedRight = grantedRight;
        this.grantedObject = grantedObject;
    }
    
    private static boolean appendRight(final StringBuilder sb, final int n, final int n2, final String str, final boolean b) {
        if ((n & n2) != 0x0) {
            if (b) {
                sb.append(", ");
            }
            sb.append(str);
            return true;
        }
        return b;
    }
    
    public String getRights() {
        final StringBuilder sb = new StringBuilder();
        if (this.grantedRight == 15) {
            sb.append("ALL");
        }
        else {
            appendRight(sb, this.grantedRight, 16, "ALTER ANY SCHEMA", appendRight(sb, this.grantedRight, 8, "UPDATE", appendRight(sb, this.grantedRight, 4, "INSERT", appendRight(sb, this.grantedRight, 2, "DELETE", appendRight(sb, this.grantedRight, 1, "SELECT", false)))));
        }
        return sb.toString();
    }
    
    public Role getGrantedRole() {
        return this.grantedRole;
    }
    
    public DbObject getGrantedObject() {
        return this.grantedObject;
    }
    
    public DbObject getGrantee() {
        return this.grantee;
    }
    
    @Override
    public String getCreateSQLForCopy(final Table table, final String s) {
        return this.getCreateSQLForCopy(table);
    }
    
    private String getCreateSQLForCopy(final DbObject dbObject) {
        final StringBuilder sb = new StringBuilder();
        sb.append("GRANT ");
        if (this.grantedRole != null) {
            this.grantedRole.getSQL(sb, 0);
        }
        else {
            sb.append(this.getRights());
            if (dbObject != null) {
                if (dbObject instanceof Schema) {
                    sb.append(" ON SCHEMA ");
                    dbObject.getSQL(sb, 0);
                }
                else if (dbObject instanceof Table) {
                    sb.append(" ON ");
                    dbObject.getSQL(sb, 0);
                }
            }
        }
        sb.append(" TO ");
        this.grantee.getSQL(sb, 0);
        return sb.toString();
    }
    
    @Override
    public String getCreateSQL() {
        return this.getCreateSQLForCopy(this.grantedObject);
    }
    
    @Override
    public int getType() {
        return 8;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        if (this.grantedRole != null) {
            this.grantee.revokeRole(this.grantedRole);
        }
        else {
            this.grantee.revokeRight(this.grantedObject);
        }
        this.database.removeMeta(sessionLocal, this.getId());
        this.grantedRole = null;
        this.grantedObject = null;
        this.grantee = null;
        this.invalidate();
    }
    
    @Override
    public void checkRename() {
        throw DbException.getInternalError();
    }
    
    public void setRightMask(final int grantedRight) {
        this.grantedRight = grantedRight;
    }
    
    public int getRightMask() {
        return this.grantedRight;
    }
}
