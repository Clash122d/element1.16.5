// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.subjects.permissions;

import java.util.Set;
import java.util.HashSet;
import java.util.Collection;
import net.skinsrestorer.shared.subjects.messages.Message;

public enum PermissionGroup
{
    PLAYER(Permission.of("skinsrestorer.player"), Permission.of("skinsrestorer.command.*"), Message.PERMISSION_PLAYER_WILDCARD, new PermissionRegistry[] { PermissionRegistry.SKIN, PermissionRegistry.SKIN_SET, PermissionRegistry.SKIN_SET_URL, PermissionRegistry.SKIN_CLEAR, PermissionRegistry.SKIN_UPDATE, PermissionRegistry.SKIN_SEARCH, PermissionRegistry.SKINS }), 
    ADMIN(Permission.of("skinsrestorer.admin"), Permission.of("skinsrestorer.admincommand.*"), Message.PERMISSION_ADMIN_WILDCARD, new PermissionGroup[] { PermissionGroup.PLAYER }, new PermissionRegistry[] { PermissionRegistry.SR, PermissionRegistry.SKIN_SET_OTHER, PermissionRegistry.SKIN_CLEAR_OTHER, PermissionRegistry.SKIN_UPDATE_OTHER, PermissionRegistry.SR_STATUS, PermissionRegistry.SR_DROP, PermissionRegistry.SR_INFO, PermissionRegistry.SR_APPLY_SKIN, PermissionRegistry.SR_CREATE_CUSTOM, PermissionRegistry.BYPASS_COOLDOWN, PermissionRegistry.BYPASS_DISABLED });
    
    public static final PermissionGroup[] VALUES;
    public static final PermissionGroup DEFAULT_GROUP;
    private final Permission basePermission;
    private final Permission wildcard;
    private final Message description;
    private final PermissionGroup[] parents;
    private final PermissionRegistry[] permissions;
    
    private PermissionGroup(final Permission basePermission, final Permission wildcard, final Message description, final PermissionRegistry[] permissions) {
        this(basePermission, wildcard, description, new PermissionGroup[0], permissions);
    }
    
    private PermissionGroup(final Permission basePermission, final Permission wildcard, final Message description, final PermissionGroup... parents, final PermissionRegistry[] permissions) {
        this.basePermission = basePermission;
        this.wildcard = wildcard;
        this.description = description;
        this.parents = parents;
        this.permissions = permissions;
    }
    
    public static Collection<PermissionGroup> getGrantedBy(final Permission permission) {
        final Set<PermissionGroup> groups = new HashSet<PermissionGroup>();
        for (final PermissionGroup group : values()) {
            if (group.hasPermission(permission)) {
                groups.add(group);
            }
        }
        return groups;
    }
    
    public boolean hasPermission(final Permission permission) {
        for (final PermissionRegistry registry : this.permissions) {
            if (registry.getPermission() == permission) {
                return true;
            }
        }
        for (final PermissionGroup parent : this.parents) {
            if (parent.hasPermission(permission)) {
                return true;
            }
        }
        return false;
    }
    
    public Permission getBasePermission() {
        return this.basePermission;
    }
    
    public Permission getWildcard() {
        return this.wildcard;
    }
    
    public Message getDescription() {
        return this.description;
    }
    
    public PermissionGroup[] getParents() {
        return this.parents;
    }
    
    public PermissionRegistry[] getPermissions() {
        return this.permissions;
    }
    
    static {
        VALUES = values();
        DEFAULT_GROUP = PermissionGroup.PLAYER;
    }
}
