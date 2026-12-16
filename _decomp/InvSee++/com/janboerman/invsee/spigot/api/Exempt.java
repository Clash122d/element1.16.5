// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api;

import org.bukkit.World;
import java.util.UUID;
import com.janboerman.invsee.spigot.api.target.UsernameTarget;
import com.janboerman.invsee.spigot.api.target.UniqueIdTarget;
import com.janboerman.invsee.spigot.api.target.PlayerTarget;
import com.janboerman.invsee.spigot.api.target.Target;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicesManager;
import java.util.Objects;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.Server;

public class Exempt
{
    private static final String EXEMPT_INVENTORY = "invseeplusplus.exempt.invsee";
    private static final String EXEMPT_ENDERCHEST = "invseeplusplus.exempt.endersee";
    public static final String BYPASS_EXEMPT_INVENTORY = "invseeplusplus.bypass-exempt.invsee";
    public static final String BYPASS_EXEMPT_ENDERCHEST = "invseeplusplus.bypass-exempt.endersee";
    private Server server;
    private Permission permission;
    
    Exempt(final Server server) {
        this.server = Objects.requireNonNull(server);
        if (server.getPluginManager().isPluginEnabled("Vault")) {
            final ServicesManager servicesManager = server.getServicesManager();
            final RegisteredServiceProvider<Permission> provider = (RegisteredServiceProvider<Permission>)servicesManager.getRegistration((Class)Permission.class);
            if (provider != null) {
                this.permission = (Permission)provider.getProvider();
            }
        }
    }
    
    private boolean vaultPermissionEnabled() {
        return this.permission != null && this.permission.isEnabled();
    }
    
    public boolean isExemptedFromHavingMainInventorySpectated(final Target target) {
        return this.isExempted(target, "invseeplusplus.exempt.invsee");
    }
    
    public boolean isExemptedFromHavingEnderchestSpectated(final Target target) {
        return this.isExempted(target, "invseeplusplus.exempt.endersee");
    }
    
    private boolean isExempted(final Target target, final String permission) {
        if (target instanceof PlayerTarget) {
            return ((PlayerTarget)target).getPlayer().hasPermission(permission);
        }
        if (this.vaultPermissionEnabled()) {
            if (target instanceof UniqueIdTarget) {
                return this.vaultHasPermission(((UniqueIdTarget)target).getUniqueId(), permission);
            }
            if (target instanceof UsernameTarget) {
                return this.vaultHasPermission(((UsernameTarget)target).getUsername(), permission);
            }
        }
        return false;
    }
    
    private boolean vaultHasPermission(final UUID uniqueId, final String permission) {
        return this.permission.playerHas(this.server.getWorlds().get(0).getName(), this.server.getOfflinePlayer(uniqueId), permission);
    }
    
    @Deprecated
    private boolean vaultHasPermission(final String username, final String permission) {
        return this.permission.playerHas(this.server.getWorlds().get(0).getName(), username, permission);
    }
    
    private boolean vaultHasPermission(final UUID uniqueId, final String world, final String permission) {
        return this.permission.playerHas(world, this.server.getOfflinePlayer(uniqueId), permission);
    }
    
    @Deprecated
    private boolean vaultHasPermission(final String username, final String world, final String permission) {
        return this.permission.playerHas(world, username, permission);
    }
    
    public boolean isExemptedFromHavingMainInventorySpectated(final Target target, final String world) {
        return this.isExempted(target, world, "invseeplusplus.exempt.invsee");
    }
    
    public boolean isExemptedFromHavingEnderchestSpectated(final Target target, final String world) {
        return this.isExempted(target, world, "invseeplusplus.exempt.endersee");
    }
    
    private boolean isExempted(final Target target, final String world, final String permission) {
        if (target instanceof PlayerTarget) {
            return ((PlayerTarget)target).getPlayer().hasPermission(permission);
        }
        if (this.vaultPermissionEnabled()) {
            if (target instanceof UniqueIdTarget) {
                return this.vaultHasPermission(((UniqueIdTarget)target).getUniqueId(), world, permission);
            }
            if (target instanceof UsernameTarget) {
                return this.vaultHasPermission(((UsernameTarget)target).getUsername(), world, permission);
            }
        }
        return false;
    }
}
