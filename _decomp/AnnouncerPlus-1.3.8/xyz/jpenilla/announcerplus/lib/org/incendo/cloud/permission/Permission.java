// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission;

import java.util.Objects;
import java.util.Collections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import java.util.Collection;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface Permission
{
    public static final Permission EMPTY = permission("");
    
    default Permission permission(final String permission) {
        return PermissionImpl.of(permission);
    }
    
    default Permission of(final String permission) {
        return permission(permission);
    }
    
    default Permission empty() {
        return Permission.EMPTY;
    }
    
    default Permission allOf(final Collection<Permission> permissions) {
        final Set<Permission> objects = new HashSet<Permission>();
        for (final Permission permission : permissions) {
            if (permission instanceof AndPermission) {
                objects.addAll(permission.permissions());
            }
            else {
                objects.add(permission);
            }
        }
        return new AndPermission(objects);
    }
    
    default Permission allOf(final Permission... permissions) {
        return allOf(Arrays.asList(permissions));
    }
    
    default Permission anyOf(final Collection<Permission> permissions) {
        final Set<Permission> objects = new HashSet<Permission>();
        for (final Permission permission : permissions) {
            if (permission instanceof OrPermission) {
                objects.addAll(permission.permissions());
            }
            else {
                objects.add(permission);
            }
        }
        return new OrPermission(objects);
    }
    
    default Permission anyOf(final Permission... permissions) {
        return anyOf(Arrays.asList(permissions));
    }
    
    default Collection<Permission> permissions() {
        return Collections.singleton(this);
    }
    
    String permissionString();
    
    @API(status = API.Status.STABLE)
    default boolean isEmpty() {
        return this.permissionString().isEmpty();
    }
    
    @API(status = API.Status.STABLE)
    default Permission or(final Permission other) {
        Objects.requireNonNull(other, "other");
        final Set<Permission> permission = new HashSet<Permission>(2);
        permission.add(this);
        permission.add(other);
        return anyOf(permission);
    }
    
    @API(status = API.Status.STABLE)
    default Permission or(final Permission... other) {
        Objects.requireNonNull(other, "other");
        final Set<Permission> permission = new HashSet<Permission>(other.length + 1);
        permission.add(this);
        permission.addAll(Arrays.asList(other));
        return anyOf(permission);
    }
    
    @API(status = API.Status.STABLE)
    default Permission and(final Permission other) {
        Objects.requireNonNull(other, "other");
        final Set<Permission> permission = new HashSet<Permission>(2);
        permission.add(this);
        permission.add(other);
        return allOf(permission);
    }
    
    @API(status = API.Status.STABLE)
    default Permission and(final Permission... other) {
        Objects.requireNonNull(other, "other");
        final Set<Permission> permission = new HashSet<Permission>(other.length + 1);
        permission.add(this);
        permission.addAll(Arrays.asList(other));
        return allOf(permission);
    }
}
