// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import org.bukkit.event.EventPriority;
import org.bukkit.entity.Projectile;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.EventHandler;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.entity.MyPet;
import com.garbagemule.MobArena.events.ArenaPlayerJoinEvent;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import com.garbagemule.MobArena.MobArenaHandler;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.AllowedHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName(value = "MobArena", classPath = "com.garbagemule.MobArena.MobArena")
public class MobArenaHook implements PlayerVersusPlayerHook, AllowedHook
{
    public static boolean ENABLED;
    public static boolean ALLOW_PETS;
    public static boolean RESPECT_PVP_RULE;
    protected MobArenaHandler mobArenaHandler;
    
    @Override
    public boolean onEnable() {
        if (MobArenaHook.ENABLED) {
            Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
            this.mobArenaHandler = new MobArenaHandler();
            return true;
        }
        return false;
    }
    
    @Override
    public void onDisable() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    @Override
    public void loadConfig(final ConfigurationSection config) {
        config.addDefault("Enabled", (Object)MobArenaHook.ENABLED);
        config.addDefault("AllowPets", (Object)MobArenaHook.ALLOW_PETS);
        config.addDefault("RespectPvPRule", (Object)MobArenaHook.RESPECT_PVP_RULE);
        MobArenaHook.ENABLED = config.getBoolean("Enabled", true);
        MobArenaHook.ALLOW_PETS = config.getBoolean("AllowPets", true);
        MobArenaHook.RESPECT_PVP_RULE = config.getBoolean("RespectPvPRule", true);
    }
    
    @Override
    public boolean isPetAllowed(final MyPetPlayer owner) {
        if (!MobArenaHook.ALLOW_PETS) {
            try {
                return !this.mobArenaHandler.isPlayerInArena(owner.getPlayer());
            }
            catch (final Throwable t) {}
        }
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        if (MobArenaHook.RESPECT_PVP_RULE) {
            try {
                if (this.mobArenaHandler.isPlayerInArena(defender)) {
                    return this.mobArenaHandler.getArenaWithPlayer(defender).getSettings().getBoolean("pvp-enabled", true);
                }
            }
            catch (final Throwable t) {}
        }
        return true;
    }
    
    @EventHandler
    public void onJoinPvPArena(final ArenaPlayerJoinEvent event) {
        if (!MobArenaHook.ALLOW_PETS && MyPetApi.getPlayerManager().isMyPetPlayer(event.getPlayer())) {
            final MyPetPlayer player = MyPetApi.getPlayerManager().getMyPetPlayer(event.getPlayer());
            if (player.hasMyPet() && player.getMyPet().getStatus() == MyPet.PetState.Here) {
                player.getMyPet().removePet();
                player.getPlayer().sendMessage(Translation.getString("Message.No.AllowedHere", player.getPlayer()));
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onMyPetDamageInArena(final EntityDamageByEntityEvent event) {
        MyPetBukkitEntity damager;
        if (event.getDamager() instanceof MyPetBukkitEntity) {
            damager = (MyPetBukkitEntity)event.getDamager();
        }
        else {
            if (!(event.getDamager() instanceof Projectile) || !(((Projectile)event.getDamager()).getShooter() instanceof MyPetBukkitEntity)) {
                return;
            }
            damager = (MyPetBukkitEntity)((Projectile)event.getDamager()).getShooter();
        }
        if (!this.isPetAllowed(damager.getOwner())) {
            event.setCancelled(false);
        }
    }
    
    static {
        MobArenaHook.ENABLED = true;
        MobArenaHook.ALLOW_PETS = true;
        MobArenaHook.RESPECT_PVP_RULE = true;
    }
}
