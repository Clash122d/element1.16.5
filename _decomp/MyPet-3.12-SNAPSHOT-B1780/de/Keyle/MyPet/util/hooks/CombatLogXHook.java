// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import com.SirBlobman.combatlogx.utility.CombatUtil;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.api.entity.skill.ranged.CraftMyPetProjectile;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import com.SirBlobman.combatlogx.config.ConfigOptions;
import com.SirBlobman.combatlogx.event.PlayerTagEvent;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

@PluginHookName("CombatLogX")
public class CombatLogXHook implements PluginHook
{
    public static boolean IGNORE_PLUGIN_SETTINGS;
    
    @Override
    public boolean onEnable() {
        try {
            PlayerTagEvent.TagType.PLAYER.ordinal();
            Class.forName("com.SirBlobman.combatlogx.config.ConfigOptions");
            if (ReflectionUtil.getField(ConfigOptions.class, "OPTION_LINK_PROJECTILES") == null) {
                throw new Throwable();
            }
            if (ReflectionUtil.getField(ConfigOptions.class, "OPTION_LINK_PETS") == null) {
                throw new Throwable();
            }
        }
        catch (final Throwable e) {
            return false;
        }
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
        return true;
    }
    
    @Override
    public void onDisable() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    @Override
    public void loadConfig(final ConfigurationSection config) {
        config.addDefault("MyPet.Hooks.CombatLogX.Ignore-Plugin-Settings", (Object)CombatLogXHook.IGNORE_PLUGIN_SETTINGS);
        CombatLogXHook.IGNORE_PLUGIN_SETTINGS = config.getBoolean("Ignore-Plugin-Settings", false);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void on(final EntityDamageByEntityEvent e) {
        final Entity damaged = e.getEntity();
        Entity damager = e.getDamager();
        if (damager instanceof CraftMyPetProjectile && (ConfigOptions.OPTION_LINK_PROJECTILES || CombatLogXHook.IGNORE_PLUGIN_SETTINGS)) {
            damager = (Entity)((CraftMyPetProjectile)damager).getShootingMyPet();
        }
        if (damager instanceof MyPetBukkitEntity && (ConfigOptions.OPTION_LINK_PETS || CombatLogXHook.IGNORE_PLUGIN_SETTINGS)) {
            damager = (Entity)((MyPetBukkitEntity)damager).getOwner().getPlayer();
            if (damager != null && damaged instanceof LivingEntity) {
                if (damaged instanceof Player) {
                    final Player p = (Player)damaged;
                    final LivingEntity enemy = (LivingEntity)damager;
                    final PlayerTagEvent.TagReason reason = PlayerTagEvent.TagReason.ATTACKED;
                    CombatUtil.tag(p, enemy, PlayerTagEvent.TagType.PLAYER, reason);
                }
                final Player p = (Player)damager;
                final LivingEntity enemy = (LivingEntity)damaged;
                final PlayerTagEvent.TagType type = (damaged instanceof Player) ? PlayerTagEvent.TagType.PLAYER : PlayerTagEvent.TagType.MOB;
                final PlayerTagEvent.TagReason reason2 = PlayerTagEvent.TagReason.ATTACKER;
                CombatUtil.tag(p, enemy, type, reason2);
            }
        }
    }
    
    static {
        CombatLogXHook.IGNORE_PLUGIN_SETTINGS = false;
    }
}
