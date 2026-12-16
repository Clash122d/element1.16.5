// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons;

import com.projectkorra.projectkorra.ability.CoreAbility;
import me.simplicitee.project.addons.ability.water.PlantArmor;
import java.util.Iterator;
import java.util.Arrays;
import me.realized.duels.api.event.request.RequestAcceptEvent;
import me.realized.duels.api.event.match.MatchStartEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import me.realized.duels.api.event.match.MatchEndEvent;
import org.bukkit.event.Listener;

public class ArenaListener implements Listener
{
    @EventHandler
    public void onMatchEnd(final MatchEndEvent event) {
        final Player player = Bukkit.getPlayer(event.getWinner());
        this.removePlantArmor(player);
    }
    
    @EventHandler
    public void onMatchStart(final MatchStartEvent event) {
        for (final Player player : event.getPlayers()) {
            this.removePlantArmor(player);
        }
    }
    
    @EventHandler
    public void onDuelAccept(final RequestAcceptEvent event) {
        if (event.isCancelled()) {
            return;
        }
        for (final Player player : Arrays.asList(event.getSource(), event.getTarget())) {
            this.removePlantArmor(player);
        }
    }
    
    private void removePlantArmor(final Player player) {
        if (player == null) {
            return;
        }
        if (!player.isOnline()) {
            return;
        }
        final PlantArmor plantArmor = (PlantArmor)CoreAbility.getAbility(player, (Class)PlantArmor.class);
        if (plantArmor == null) {
            return;
        }
        plantArmor.remove();
    }
}
