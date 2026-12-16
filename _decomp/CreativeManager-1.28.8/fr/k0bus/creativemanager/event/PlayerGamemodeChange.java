// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.entity.HumanEntity;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import fr.k0bus.creativemanager_libs.k0buscore.utils.StringUtils;
import java.util.HashMap;
import fr.k0bus.creativemanager_libs.k0buscore.utils.ItemsUtils;
import fr.k0bus.creativemanager.settings.Protections;
import org.bukkit.GameMode;
import fr.k0bus.creativemanager.manager.InventoryManager;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.Listener;

public class PlayerGamemodeChange implements Listener
{
    private final CreativeManager plugin;
    
    public PlayerGamemodeChange(final CreativeManager instance) {
        this.plugin = instance;
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onGMChange(final PlayerGameModeChangeEvent e) {
        if (e.isCancelled()) {
            return;
        }
        if (!e.getPlayer().getOpenInventory().getType().equals((Object)InventoryType.CRAFTING)) {
            e.getPlayer().closeInventory();
        }
        if (e.getNewGameMode().equals((Object)e.getPlayer().getGameMode())) {
            return;
        }
        if (CreativeManager.getSettings().getBoolean("stop-inventory-save")) {
            return;
        }
        final Player p = e.getPlayer();
        if (!p.hasPermission("creativemanager.bypass.inventory")) {
            final InventoryManager im = new InventoryManager(p, this.plugin);
            if (!CreativeManager.getSettings().adventureInvEnable()) {
                if (e.getNewGameMode().equals((Object)GameMode.ADVENTURE)) {
                    im.saveInventory(p.getGameMode());
                    return;
                }
                if (p.getGameMode().equals((Object)GameMode.ADVENTURE)) {
                    im.saveInventory(GameMode.SURVIVAL);
                    return;
                }
            }
            if (!CreativeManager.getSettings().creativeInvEnable()) {
                if (e.getNewGameMode().equals((Object)GameMode.CREATIVE)) {
                    im.saveInventory(p.getGameMode());
                    return;
                }
                if (p.getGameMode().equals((Object)GameMode.CREATIVE)) {
                    im.saveInventory(GameMode.SURVIVAL);
                    return;
                }
            }
            if (!CreativeManager.getSettings().spectatorInvEnable()) {
                if (e.getNewGameMode().equals((Object)GameMode.SPECTATOR)) {
                    im.saveInventory(p.getGameMode());
                    return;
                }
                if (p.getGameMode().equals((Object)GameMode.SPECTATOR)) {
                    im.saveInventory(GameMode.SURVIVAL);
                    return;
                }
            }
            im.saveInventory(p.getGameMode());
            im.loadInventory(e.getNewGameMode());
            if (CreativeManager.getSettings().getProtection(Protections.ARMOR) && !p.hasPermission("creativemanager.bypass.armor") && e.getNewGameMode().equals((Object)GameMode.CREATIVE)) {
                final ConfigurationSection cs = CreativeManager.getSettings().getConfigurationSection("creative_armor");
                if (cs != null) {
                    p.getInventory().setHelmet(ItemsUtils.fromConfiguration(cs.getConfigurationSection("helmet"), e.getPlayer()));
                    p.getInventory().setChestplate(ItemsUtils.fromConfiguration(cs.getConfigurationSection("chestplate"), e.getPlayer()));
                    p.getInventory().setLeggings(ItemsUtils.fromConfiguration(cs.getConfigurationSection("leggings"), e.getPlayer()));
                    p.getInventory().setBoots(ItemsUtils.fromConfiguration(cs.getConfigurationSection("boots"), e.getPlayer()));
                }
            }
            final HashMap<String, String> replaceMap = new HashMap<String, String>();
            replaceMap.put("{GAMEMODE}", StringUtils.proper(e.getNewGameMode().name()));
            if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("inventory.change", replaceMap));
            }
        }
    }
}
