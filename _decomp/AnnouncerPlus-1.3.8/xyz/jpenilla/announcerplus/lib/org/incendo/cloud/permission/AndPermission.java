// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission;

import java.util.Objects;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class AndPermission implements Permission
{
    private final Set<Permission> permissions;
    
    AndPermission(final Set<Permission> permissions) {
        if (permissions.isEmpty()) {
            throw new IllegalArgumentException("AndPermission may not have an empty set of permissions");
        }
        this.permissions = Collections.unmodifiableSet((Set<? extends Permission>)permissions);
    }
    
    @Override
    public Collection<Permission> permissions() {
        return this.permissions;
    }
    
    @Override
    public boolean isEmpty() {
        return false;
    }
    
    @Override
    public String permissionString() {
        final StringBuilder stringBuilder = new StringBuilder();
        final Iterator<Permission> iterator = this.permissions.iterator();
        while (iterator.hasNext()) {
            final Permission permission = iterator.next();
            stringBuilder.append('(').append(permission.permissionString()).append(')');
            if (iterator.hasNext()) {
                stringBuilder.append(" & ");
            }
        }
        return stringBuilder.toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AndPermission that = (AndPermission)o;
        return this.permissions.equals(that.permissions);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.permissions());
    }
    
    @Override
    public String toString() {
        return this.permissionString();
    }
}
