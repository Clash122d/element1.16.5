// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import de.myzelyam.api.vanish.PlayerShowEvent;
import org.bukkit.event.EventPriority;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.MyPet;
import de.myzelyam.api.vanish.PlayerHideEvent;
import org.bukkit.event.EventHandler;
import de.Keyle.MyPet.api.event.MyPetCallEvent;
import de.myzelyam.api.vanish.VanishAPI;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("SuperVanish")
public class SuperVanishHook implements PlayerVersusPlayerHook
{
    @Override
    public boolean onEnable() {
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
        return true;
    }
    
    @Override
    public void onDisable() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            return !VanishAPI.isInvisible(defender);
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @EventHandler
    public void on(final MyPetCallEvent e) {
        try {
            if (VanishAPI.isInvisible(e.getOwner().getPlayer())) {
                e.setCancelled(true);
            }
        }
        catch (final Throwable t) {}
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void on(final PlayerHideEvent e) {
        if (MyPetApi.getPlayerManager().isMyPetPlayer(e.getPlayer())) {
            final MyPetPlayer player = MyPetApi.getPlayerManager().getMyPetPlayer(e.getPlayer());
            if (player.hasMyPet() && player.getMyPet().getStatus() == MyPet.PetState.Here) {
                player.getMyPet().removePet(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void on(final PlayerShowEvent e) {
        if (MyPetApi.getPlayerManager().isMyPetPlayer(e.getPlayer())) {
            final MyPetPlayer player = MyPetApi.getPlayerManager().getMyPetPlayer(e.getPlayer());
            if (player.hasMyPet() && player.getMyPet().getStatus() == MyPet.PetState.Despawned && player.getMyPet().wantsToRespawn()) {
                player.getMyPet().createEntity();
            }
        }
    }
}
