// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.Right;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.engine.Role;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.ArrayList;

public class GrantRevoke extends DefineCommand
{
    private ArrayList<String> roleNames;
    private int operationType;
    private int rightMask;
    private final ArrayList<Table> tables;
    private Schema schema;
    private RightOwner grantee;
    
    public GrantRevoke(final SessionLocal sessionLocal) {
        super(sessionLocal);
        this.tables = Utils.newSmallArrayList();
    }
    
    public void setOperationType(final int operationType) {
        this.operationType = operationType;
    }
    
    public void addRight(final int n) {
        this.rightMask |= n;
    }
    
    public void addRoleName(final String e) {
        if (this.roleNames == null) {
            this.roleNames = Utils.newSmallArrayList();
        }
        this.roleNames.add(e);
    }
    
    public void setGranteeName(final String s) {
        this.grantee = this.session.getDatabase().findUserOrRole(s);
        if (this.grantee == null) {
            throw DbException.get(90071, s);
        }
    }
    
    @Override
    public long update() {
        final Database database = this.session.getDatabase();
        final User user = this.session.getUser();
        if (this.roleNames != null) {
            user.checkAdmin();
            for (final String s : this.roleNames) {
                final Role role = database.findRole(s);
                if (role == null) {
                    throw DbException.get(90070, s);
                }
                if (this.operationType == 49) {
                    this.grantRole(role);
                }
                else {
                    if (this.operationType != 50) {
                        throw DbException.getInternalError("type=" + this.operationType);
                    }
                    this.revokeRole(role);
                }
            }
        }
        else {
            if ((this.rightMask & 0x10) != 0x0) {
                user.checkAdmin();
            }
            else {
                if (this.schema != null) {
                    user.checkSchemaOwner(this.schema);
                }
                final Iterator<Table> iterator2 = this.tables.iterator();
                while (iterator2.hasNext()) {
                    user.checkSchemaOwner(iterator2.next().getSchema());
                }
            }
            if (this.operationType == 49) {
                this.grantRight();
            }
            else {
                if (this.operationType != 50) {
                    throw DbException.getInternalError("type=" + this.operationType);
                }
                this.revokeRight();
            }
        }
        return 0L;
    }
    
    private void grantRight() {
        if (this.schema != null) {
            this.grantRight(this.schema);
        }
        final Iterator<Table> iterator = this.tables.iterator();
        while (iterator.hasNext()) {
            this.grantRight(iterator.next());
        }
    }
    
    private void grantRight(final DbObject dbObject) {
        final Database database = this.session.getDatabase();
        final Right rightForObject = this.grantee.getRightForObject(dbObject);
        if (rightForObject == null) {
            int n = this.getPersistedObjectId();
            if (n == 0) {
                n = this.session.getDatabase().allocateObjectId();
            }
            final Right right = new Right(database, n, this.grantee, this.rightMask, dbObject);
            this.grantee.grantRight(dbObject, right);
            database.addDatabaseObject(this.session, right);
        }
        else {
            rightForObject.setRightMask(rightForObject.getRightMask() | this.rightMask);
            database.updateMeta(this.session, rightForObject);
        }
    }
    
    private void grantRole(final Role role) {
        if (role != this.grantee && this.grantee.isRoleGranted(role)) {
            return;
        }
        if (this.grantee instanceof Role && role.isRoleGranted((Role)this.grantee)) {
            throw DbException.get(90074, role.getTraceSQL());
        }
        final Database database = this.session.getDatabase();
        final Right right = new Right(database, this.getObjectId(), this.grantee, role);
        database.addDatabaseObject(this.session, right);
        this.grantee.grantRole(role, right);
    }
    
    private void revokeRight() {
        if (this.schema != null) {
            this.revokeRight(this.schema);
        }
        final Iterator<Table> iterator = this.tables.iterator();
        while (iterator.hasNext()) {
            this.revokeRight(iterator.next());
        }
    }
    
    private void revokeRight(final DbObject dbObject) {
        final Right rightForObject = this.grantee.getRightForObject(dbObject);
        if (rightForObject == null) {
            return;
        }
        final int rightMask = rightForObject.getRightMask() & ~this.rightMask;
        final Database database = this.session.getDatabase();
        if (rightMask == 0) {
            database.removeDatabaseObject(this.session, rightForObject);
        }
        else {
            rightForObject.setRightMask(rightMask);
            database.updateMeta(this.session, rightForObject);
        }
    }
    
    private void revokeRole(final Role role) {
        final Right rightForRole = this.grantee.getRightForRole(role);
        if (rightForRole == null) {
            return;
        }
        this.session.getDatabase().removeDatabaseObject(this.session, rightForRole);
    }
    
    @Override
    public boolean isTransactional() {
        return false;
    }
    
    public void addTable(final Table e) {
        this.tables.add(e);
    }
    
    public void setSchema(final Schema schema) {
        this.schema = schema;
    }
    
    @Override
    public int getType() {
        return this.operationType;
    }
}
