// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.event.BendingPlayerCreationEvent;
import java.util.Iterator;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.event.BendingReloadEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import com.projectkorra.projectkorra.BendingPlayer;
import java.util.UUID;
import java.util.Map;
import java.lang.reflect.Field;
import org.bukkit.event.Listener;

public class CooldownEnforcer implements Listener
{
    private static Field cooldownField;
    private static boolean enabled;
    private static boolean onReload;
    private final Map<UUID, BendingPlayer> playerCache;
    
    public CooldownEnforcer() {
        this.playerCache = (Map<UUID, BendingPlayer>)FastMap.newMap();
    }
    
    public static void onConfigReload() {
        final ConfigurationSection config = JedCoreConfig.getConfig((Player)null);
        CooldownEnforcer.enabled = config.getBoolean("Properties.CooldownEnforcer.Enabled");
        CooldownEnforcer.onReload = config.getBoolean("Properties.CooldownEnforcer.OnReload");
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerLogin(final PlayerLoginEvent event) {
        if (!this.isEnabled()) {
            return;
        }
        final Player player = event.getPlayer();
        this.cachePlayer(player);
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onBendingReload(final BendingReloadEvent event) {
        if (!this.isEnabled() || !CooldownEnforcer.onReload) {
            return;
        }
        for (final Player player : Bukkit.getOnlinePlayers()) {
            this.cachePlayer(player);
        }
    }
    
    @EventHandler
    public void onBendingPlayerCreation(final BendingPlayerCreationEvent event) {
        if (!this.isEnabled()) {
            return;
        }
        final BendingPlayer newBendingPlayer = event.getBendingPlayer();
        final BendingPlayer oldBendingPlayer = this.playerCache.get(newBendingPlayer.getUUID());
        if (oldBendingPlayer == null) {
            return;
        }
        this.playerCache.remove(newBendingPlayer.getUUID());
        try {
            final Object cooldowns = CooldownEnforcer.cooldownField.get(oldBendingPlayer);
            CooldownEnforcer.cooldownField.set(newBendingPlayer, cooldowns);
        }
        catch (final IllegalAccessException ex) {}
    }
    
    public boolean isEnabled() {
        return CooldownEnforcer.cooldownField != null && CooldownEnforcer.enabled;
    }
    
    private void cachePlayer(final Player player) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player.getUniqueId());
        if (bPlayer == null) {
            return;
        }
        this.playerCache.put(player.getUniqueId(), bPlayer);
    }
    
    static {
        CooldownEnforcer.cooldownField = null;
        try {
            final Class<?> bPlayerClass = Class.forName("com.projectkorra.projectkorra.BendingPlayer");
            (CooldownEnforcer.cooldownField = bPlayerClass.getDeclaredField("cooldowns")).setAccessible(true);
        }
        catch (final ClassNotFoundException | NoSuchFieldException ex2) {
            JedCore.log.warning("Failed to load BendingPlayer#cooldowns field. Disabling CooldownEnforcer.");
            CooldownEnforcer.cooldownField = null;
        }
        onConfigReload();
    }
}
