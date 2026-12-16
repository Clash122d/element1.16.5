// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Map;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.HashMap;

public abstract class RightOwner extends DbObject
{
    private HashMap<Role, Right> grantedRoles;
    private HashMap<DbObject, Right> grantedRights;
    
    protected RightOwner(final Database database, final int n, final String s, final int n2) {
        super(database, n, StringUtils.toUpperEnglish(s), n2);
    }
    
    @Override
    public void rename(final String s) {
        super.rename(StringUtils.toUpperEnglish(s));
    }
    
    public boolean isRoleGranted(final Role role) {
        if (role == this) {
            return true;
        }
        if (this.grantedRoles != null) {
            for (final Role role2 : this.grantedRoles.keySet()) {
                if (role2 == role) {
                    return true;
                }
                if (role2.isRoleGranted(role)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    final boolean isTableRightGrantedRecursive(final Table key, final int n) {
        final Schema schema = key.getSchema();
        if (schema.getOwner() == this) {
            return true;
        }
        if (this.grantedRights != null) {
            final Right right = this.grantedRights.get(null);
            if (right != null && (right.getRightMask() & 0x10) == 0x10) {
                return true;
            }
            final Right right2 = this.grantedRights.get(schema);
            if (right2 != null && (right2.getRightMask() & n) == n) {
                return true;
            }
            final Right right3 = this.grantedRights.get(key);
            if (right3 != null && (right3.getRightMask() & n) == n) {
                return true;
            }
        }
        if (this.grantedRoles != null) {
            final Iterator<Role> iterator = this.grantedRoles.keySet().iterator();
            while (iterator.hasNext()) {
                if (iterator.next().isTableRightGrantedRecursive(key, n)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    final boolean isSchemaRightGrantedRecursive(final Schema schema) {
        if (schema != null && schema.getOwner() == this) {
            return true;
        }
        if (this.grantedRights != null) {
            final Right right = this.grantedRights.get(null);
            if (right != null && (right.getRightMask() & 0x10) == 0x10) {
                return true;
            }
        }
        if (this.grantedRoles != null) {
            final Iterator<Role> iterator = this.grantedRoles.keySet().iterator();
            while (iterator.hasNext()) {
                if (iterator.next().isSchemaRightGrantedRecursive(schema)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public void grantRight(final DbObject key, final Right value) {
        if (this.grantedRights == null) {
            this.grantedRights = new HashMap<DbObject, Right>();
        }
        this.grantedRights.put(key, value);
    }
    
    void revokeRight(final DbObject key) {
        if (this.grantedRights == null) {
            return;
        }
        this.grantedRights.remove(key);
        if (this.grantedRights.size() == 0) {
            this.grantedRights = null;
        }
    }
    
    public void grantRole(final Role key, final Right value) {
        if (this.grantedRoles == null) {
            this.grantedRoles = new HashMap<Role, Right>();
        }
        this.grantedRoles.put(key, value);
    }
    
    void revokeRole(final Role role) {
        if (this.grantedRoles == null) {
            return;
        }
        if (this.grantedRoles.get(role) == null) {
            return;
        }
        this.grantedRoles.remove(role);
        if (this.grantedRoles.size() == 0) {
            this.grantedRoles = null;
        }
    }
    
    public void revokeTemporaryRightsOnRoles() {
        if (this.grantedRoles == null) {
            return;
        }
        final ArrayList list = new ArrayList();
        for (final Map.Entry entry : this.grantedRoles.entrySet()) {
            if (((Right)entry.getValue()).isTemporary() || !((Right)entry.getValue()).isValid()) {
                list.add(entry.getKey());
            }
        }
        final Iterator iterator2 = list.iterator();
        while (iterator2.hasNext()) {
            this.revokeRole((Role)iterator2.next());
        }
    }
    
    public Right getRightForObject(final DbObject key) {
        if (this.grantedRights == null) {
            return null;
        }
        return this.grantedRights.get(key);
    }
    
    public Right getRightForRole(final Role key) {
        if (this.grantedRoles == null) {
            return null;
        }
        return this.grantedRoles.get(key);
    }
    
    public final void checkOwnsNoSchemas() {
        for (final Schema schema : this.database.getAllSchemas()) {
            if (this == schema.getOwner()) {
                throw DbException.get(90107, this.getName(), schema.getName());
            }
        }
    }
}
