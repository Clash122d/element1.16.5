// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event.plugin;

import com.Acrobot.ChestShop.Events.PreTransactionEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.HumanEntity;
import java.util.HashMap;
import org.bukkit.GameMode;
import fr.k0bus.creativemanager.settings.Protections;
import com.Acrobot.ChestShop.Events.PreShopCreationEvent;
import java.util.Set;
import org.bukkit.plugin.PluginManager;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import org.bukkit.permissions.Permission;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.Listener;

public class ChestShop implements Listener
{
    final CreativeManager plugin;
    
    public ChestShop(final CreativeManager plugin) {
        this.plugin = plugin;
        final PluginManager pm = plugin.getServer().getPluginManager();
        final Set<Permission> permissions = pm.getPermissions();
        final Permission perm = new Permission("creativemanager.bypass.chestshop");
        if (!permissions.contains(perm)) {
            pm.addPermission(perm);
        }
        K0busCore.getLog().log("&2ChestShop permissions registered ! &7[1]");
    }
    
    @EventHandler
    public void onShopCreation(final PreShopCreationEvent e) {
        if (!CreativeManager.getSettings().getProtection(Protections.PL_CHESTSHOP)) {
            return;
        }
        if (!e.getPlayer().getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (e.getPlayer().hasPermission("creativemanager.bypass.chestshop")) {
            return;
        }
        final HashMap<String, String> replaceMap = new HashMap<String, String>();
        replaceMap.put("{PLUGIN}", "ChestShop");
        K0busCore.sendMessage((HumanEntity)e.getPlayer(), CreativeManager.TAG + CreativeManager.getLang().getString("permission.plugins", replaceMap));
        e.setCancelled(true);
    }
    
    @EventHandler
    public void onShopTransaction(final PreTransactionEvent e) {
        if (!CreativeManager.getSettings().getProtection(Protections.PL_CHESTSHOP)) {
            return;
        }
        if (!e.getClient().getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (e.getClient().hasPermission("creativemanager.bypass.chestshop")) {
            return;
        }
        final HashMap<String, String> replaceMap = new HashMap<String, String>();
        replaceMap.put("{PLUGIN}", "ChestShop");
        K0busCore.sendMessage((HumanEntity)e.getClient(), CreativeManager.TAG + CreativeManager.getLang().getString("permission.plugins", replaceMap));
        e.setCancelled(true);
    }
}
