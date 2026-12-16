// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.perm.impl;

import com.earth2me.essentials.Essentials;
import org.bukkit.OfflinePlayer;
import java.util.Objects;
import org.bukkit.entity.Player;
import java.util.Arrays;
import java.util.List;

public class ModernVaultHandler extends AbstractVaultHandler
{
    private final List<String> supportedPlugins;
    
    public ModernVaultHandler() {
        this.supportedPlugins = Arrays.asList("PermissionsEx", "LuckPerms");
    }
    
    @Override
    protected boolean emulateWildcards() {
        return false;
    }
    
    @Override
    public boolean canBuild(final Player base, final String group) {
        Objects.requireNonNull(base, "Can't check build override for nonexistent player!");
        return super.canBuild(base, group) || ModernVaultHandler.chat.getPlayerInfoBoolean(base.getWorld().getName(), (OfflinePlayer)base, "build", false);
    }
    
    @Override
    public boolean tryProvider(final Essentials ess) {
        return super.canLoad() && this.supportedPlugins.contains(this.getEnabledPermsPlugin());
    }
}
