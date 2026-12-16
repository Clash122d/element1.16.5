// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import org.bukkit.event.EventHandler;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.entity.MyPet;
import me.maker56.survivalgames.events.UserLobbyJoinedEvent;
import me.maker56.survivalgames.SurvivalGames;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.AllowedHook;

@PluginHookName(value = "SurvivalGames", classPath = "me.maker56.survivalgames.SurvivalGames")
public class UltimateSurvivalGamesHook implements AllowedHook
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
    public boolean isPetAllowed(final MyPetPlayer owner) {
        try {
            return !SurvivalGames.getUserManager().isPlaying(owner.getPlayer().getName()) && !SurvivalGames.getUserManager().isSpectator(owner.getPlayer().getName());
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @EventHandler
    public void onJoinPvPArena(final UserLobbyJoinedEvent event) {
        if (MyPetApi.getPlayerManager().isMyPetPlayer(event.getUser().getPlayer())) {
            final MyPetPlayer player = MyPetApi.getPlayerManager().getMyPetPlayer(event.getUser().getPlayer());
            if (player.hasMyPet() && player.getMyPet().getStatus() == MyPet.PetState.Here) {
                player.getMyPet().removePet();
                player.getPlayer().sendMessage(Translation.getString("Message.No.AllowedHere", player.getPlayer()));
            }
        }
    }
}
