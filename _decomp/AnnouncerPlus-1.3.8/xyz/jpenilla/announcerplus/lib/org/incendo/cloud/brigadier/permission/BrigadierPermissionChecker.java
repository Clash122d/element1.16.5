// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.permission;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import org.apiguardian.api.API;

@FunctionalInterface
@API(status = API.Status.INTERNAL, since = "2.0.0")
public interface BrigadierPermissionChecker<C>
{
    boolean hasPermission(final C sender, final Permission permission);
}
