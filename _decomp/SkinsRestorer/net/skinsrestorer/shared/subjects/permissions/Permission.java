// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.subjects.permissions;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.Iterator;
import java.util.Collection;
import net.skinsrestorer.shared.config.CommandConfig;
import net.skinsrestorer.shared.utils.Tristate;
import java.util.function.Function;
import net.skinsrestorer.shadow.configme.SettingsManager;

public class Permission
{
    private final String permissionString;
    
    public boolean checkPermission(final SettingsManager settings, final Function<String, Tristate> predicate) {
        final Collection<PermissionGroup> permissionGroups = PermissionGroup.getGrantedBy(this);
        if (permissionGroups.isEmpty()) {
            return this.internalCheckPermission(predicate).asBoolean();
        }
        final Tristate tristate = this.internalCheckPermission(predicate);
        if (tristate != Tristate.UNDEFINED) {
            return tristate.asBoolean();
        }
        for (final PermissionGroup permissionGroup : permissionGroups) {
            if (permissionGroup == PermissionGroup.DEFAULT_GROUP && settings.getProperty(CommandConfig.FORCE_DEFAULT_PERMISSIONS)) {
                return true;
            }
            final Tristate groupTristate = permissionGroup.getBasePermission().internalCheckPermission(predicate);
            if (groupTristate != Tristate.UNDEFINED) {
                return groupTristate.asBoolean();
            }
            final Tristate wildcardTristate = permissionGroup.getWildcard().internalCheckPermission(predicate);
            if (wildcardTristate != Tristate.UNDEFINED) {
                return wildcardTristate.asBoolean();
            }
        }
        return false;
    }
    
    public Tristate internalCheckPermission(final Function<String, Tristate> predicate) {
        return predicate.apply(this.permissionString);
    }
    
    public String getPermissionString() {
        return this.permissionString;
    }
    
    private Permission(final String permissionString) {
        this.permissionString = permissionString;
    }
    
    @NotNull
    protected static Permission of(final String permissionString) {
        return new Permission(permissionString);
    }
}
