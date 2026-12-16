// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import org.bukkit.event.EventHandler;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.entity.MyPet;
import mc.alk.arena.events.players.ArenaPlayerEnterEvent;
import org.bukkit.entity.Player;
import mc.alk.arena.BattleArena;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.AllowedHook;

@PluginHookName("BattleArena")
public class BattleArenaHook implements AllowedHook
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
            final Player p = owner.getPlayer();
            return !BattleArena.inArena(p) || !BattleArena.inCompetition(p);
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @EventHandler
    public void onJoinBattleArena(final ArenaPlayerEnterEvent event) {
        if (MyPetApi.getPlayerManager().isMyPetPlayer(event.getPlayer().getName())) {
            final MyPetPlayer player = MyPetApi.getPlayerManager().getMyPetPlayer(event.getPlayer().getPlayer());
            if (player.hasMyPet() && player.getMyPet().getStatus() == MyPet.PetState.Here) {
                player.getMyPet().removePet();
                player.getPlayer().sendMessage(Translation.getString("Message.No.AllowedHere", player.getPlayer()));
            }
        }
    }
}
