// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import java.util.function.Function;
import java.util.stream.Stream;
import java.security.PermissionCollection;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.security.Permissions;
import java.security.Permission;
import java.security.AccessControlContext;

public final class AccessControlContextFactory
{
    private AccessControlContextFactory() {
    }
    
    public static AccessControlContext createAccessControlContext() {
        return createAccessControlContext(new Permission[0]);
    }
    
    public static AccessControlContext createAccessControlContext(final Permission... permissions) {
        final Permissions perms = new Permissions();
        for (final Permission permission : permissions) {
            perms.add(permission);
        }
        return new AccessControlContext(new ProtectionDomain[] { new ProtectionDomain(null, perms) });
    }
    
    public static AccessControlContext createAccessControlContext(final String... runtimePermissionNames) {
        return createAccessControlContext(makeRuntimePermissions(runtimePermissionNames));
    }
    
    private static Permission[] makeRuntimePermissions(final String... runtimePermissionNames) {
        return Stream.of(runtimePermissionNames).map((Function<? super String, ?>)RuntimePermission::new).toArray(Permission[]::new);
    }
}
