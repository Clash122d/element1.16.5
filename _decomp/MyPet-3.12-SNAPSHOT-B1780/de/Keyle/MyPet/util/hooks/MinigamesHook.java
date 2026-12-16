// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import au.com.mineauz.minigames.events.SpectateMinigameEvent;
import org.bukkit.event.EventHandler;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.entity.MyPet;
import au.com.mineauz.minigames.events.JoinMinigameEvent;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.MyPetApi;
import au.com.mineauz.minigames.Minigames;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.AllowedHook;

@PluginHookName(value = "Minigames", classPath = "au.com.mineauz.minigames.Minigames")
public class MinigamesHook implements AllowedHook
{
    protected Minigames minigames;
    
    @Override
    public boolean onEnable() {
        this.minigames = MyPetApi.getPluginHookManager().getPluginInstance(Minigames.class).get();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
        return true;
    }
    
    @Override
    public void onDisable() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    @Override
    public boolean isPetAllowed(final MyPetPlayer owner) {
        try {
            final Player p = owner.getPlayer();
            return !this.minigames.pdata.getMinigamePlayer(p).isInMinigame();
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @EventHandler
    public void onJoinMinigame(final JoinMinigameEvent event) {
        if (MyPetApi.getPlayerManager().isMyPetPlayer(event.getPlayer())) {
            final MyPetPlayer player = MyPetApi.getPlayerManager().getMyPetPlayer(event.getPlayer());
            if (player.hasMyPet() && player.getMyPet().getStatus() == MyPet.PetState.Here) {
                player.getMyPet().removePet();
                player.getPlayer().sendMessage(Translation.getString("Message.No.AllowedHere", player.getPlayer()));
            }
        }
    }
    
    @EventHandler
    public void onSpectateMinigame(final SpectateMinigameEvent event) {
        if (MyPetApi.getPlayerManager().isMyPetPlayer(event.getPlayer())) {
            final MyPetPlayer player = MyPetApi.getPlayerManager().getMyPetPlayer(event.getPlayer());
            if (player.hasMyPet() && player.getMyPet().getStatus() == MyPet.PetState.Here) {
                player.getMyPet().removePet();
                player.getPlayer().sendMessage(Translation.getString("Message.No.AllowedHere", player.getPlayer()));
            }
        }
    }
}
