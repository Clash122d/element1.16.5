// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import java.util.ArrayList;

public final class Role extends RightOwner
{
    private final boolean system;
    
    public Role(final Database database, final int n, final String s, final boolean system) {
        super(database, n, s, 13);
        this.system = system;
    }
    
    public String getCreateSQL(final boolean b) {
        if (this.system) {
            return null;
        }
        final StringBuilder sb = new StringBuilder("CREATE ROLE ");
        if (b) {
            sb.append("IF NOT EXISTS ");
        }
        return this.getSQL(sb, 0).toString();
    }
    
    @Override
    public String getCreateSQL() {
        return this.getCreateSQL(false);
    }
    
    @Override
    public int getType() {
        return 7;
    }
    
    @Override
    public ArrayList<DbObject> getChildren() {
        final ArrayList list = new ArrayList();
        for (final Schema e : this.database.getAllSchemas()) {
            if (e.getOwner() == this) {
                list.add(e);
            }
        }
        return list;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        final Iterator<RightOwner> iterator = this.database.getAllUsersAndRoles().iterator();
        while (iterator.hasNext()) {
            final Right rightForRole = iterator.next().getRightForRole(this);
            if (rightForRole != null) {
                this.database.removeDatabaseObject(sessionLocal, rightForRole);
            }
        }
        for (final Right right : this.database.getAllRights()) {
            if (right.getGrantee() == this) {
                this.database.removeDatabaseObject(sessionLocal, right);
            }
        }
        this.database.removeMeta(sessionLocal, this.getId());
        this.invalidate();
    }
}
