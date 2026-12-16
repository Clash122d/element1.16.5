// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.Vault;

import org.bukkit.entity.Player;
import ru.tehkode.permissions.bukkit.PermissionsEx;
import ru.tehkode.permissions.PermissionManager;

public class PEXHook extends GenericVault
{
    private static PermissionManager perms;
    private static PEXHook instance;
    
    public PEXHook() {
        try {
            PEXHook.perms = PermissionsEx.getPermissionManager();
        }
        catch (final Exception ex) {
            GenericVaultManager.errorConsumer.accept("Failed to hook PermissionsEx. ItemsAdder supports PEX 1.23.4");
        }
    }
    
    public static PEXHook inst() {
        if (PEXHook.instance == null) {
            PEXHook.instance = new PEXHook();
        }
        return PEXHook.instance;
    }
    
    @Override
    public void setPlayerPrefix(final Player player, final String s) {
        PEXHook.perms.getUser(player).setPrefix(s, (String)null);
    }
    
    @Override
    public void setPlayerSuffix(final Player player, final String s) {
        PEXHook.perms.getUser(player).setSuffix(s, (String)null);
    }
    
    @Override
    public String getPlayerPrefix(final Player player) {
        return PEXHook.perms.getUser(player).getPrefix();
    }
    
    @Override
    public String getPlayerSuffix(final Player player) {
        return PEXHook.perms.getUser(player).getSuffix();
    }
}
