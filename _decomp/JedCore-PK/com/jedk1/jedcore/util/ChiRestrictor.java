// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import java.util.HashSet;
import java.util.HashMap;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.plugin.Plugin;
import com.jedk1.jedcore.JedCore;
import org.bukkit.scheduler.BukkitRunnable;
import com.projectkorra.projectkorra.event.BendingReloadEvent;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.entity.Player;
import java.util.Set;
import java.lang.reflect.Method;
import com.projectkorra.projectkorra.ability.ChiAbility;
import java.util.Map;
import org.bukkit.event.Listener;

public class ChiRestrictor implements Listener
{
    private static Map<Class<? extends ChiAbility>, Method> cache;
    private static Set<String> whitelist;
    private static boolean enabled;
    private static boolean resetCooldown;
    private static double meleeDistanceSq;
    
    public static void reloadConfig() {
        ChiRestrictor.whitelist.clear();
        final ConfigurationSection config = JedCoreConfig.getConfig((Player)null);
        ChiRestrictor.enabled = config.getBoolean("Properties.ChiRestrictor.Enabled");
        ChiRestrictor.resetCooldown = config.getBoolean("Properties.ChiRestrictor.ResetCooldown");
        final double meleeDistance = config.getDouble("Properties.ChiRestrictor.MeleeDistance");
        ChiRestrictor.meleeDistanceSq = meleeDistance * meleeDistance;
        for (final String abilityName : config.getStringList("Properties.ChiRestrictor.Whitelist")) {
            ChiRestrictor.whitelist.add(abilityName.toLowerCase());
        }
    }
    
    private static boolean isWhitelisted(final String name) {
        return ChiRestrictor.whitelist.contains(name.toLowerCase());
    }
    
    private static Entity getTarget(final ChiAbility ability) {
        final Class<? extends ChiAbility> clazz = ability.getClass();
        Method method;
        if (ChiRestrictor.cache.containsKey(clazz)) {
            method = ChiRestrictor.cache.get(clazz);
            if (method == null) {
                return null;
            }
        }
        else {
            try {
                method = clazz.getDeclaredMethod("getTarget", (Class<?>[])new Class[0]);
                ChiRestrictor.cache.put(clazz, method);
            }
            catch (final NoSuchMethodException e2) {
                ChiRestrictor.cache.put(clazz, null);
                return null;
            }
        }
        try {
            final Object entity = method.invoke(ability, new Object[0]);
            if (entity instanceof final Entity entity2) {
                return entity2;
            }
            return null;
        }
        catch (final IllegalAccessException | InvocationTargetException ex2) {
            return null;
        }
    }
    
    @EventHandler
    public void onBendingReload(final BendingReloadEvent event) {
        new BukkitRunnable() {
            public void run() {
                ChiRestrictor.reloadConfig();
            }
        }.runTaskLater((Plugin)JedCore.plugin, 1L);
    }
    
    @EventHandler
    public void onAbilityStart(final AbilityStartEvent event) {
        if (!ChiRestrictor.enabled || event.isCancelled() || !(event.getAbility() instanceof ChiAbility)) {
            return;
        }
        final ChiAbility ability = (ChiAbility)event.getAbility();
        if (isWhitelisted(ability.getName())) {
            return;
        }
        final Entity target = getTarget(ability);
        if (target == null) {
            return;
        }
        final Player player = event.getAbility().getPlayer();
        if (player.getWorld() != target.getWorld()) {
            return;
        }
        final double distanceSq = target.getLocation().distanceSquared(player.getLocation());
        if (distanceSq > ChiRestrictor.meleeDistanceSq) {
            event.setCancelled(true);
            if (ChiRestrictor.resetCooldown) {
                ability.getBendingPlayer().removeCooldown((CoreAbility)ability);
            }
        }
    }
    
    static {
        ChiRestrictor.cache = new HashMap<Class<? extends ChiAbility>, Method>();
        ChiRestrictor.whitelist = new HashSet<String>();
        reloadConfig();
    }
}
