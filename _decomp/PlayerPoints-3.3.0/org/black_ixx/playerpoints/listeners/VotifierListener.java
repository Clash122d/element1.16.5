// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.listeners;

import org.black_ixx.playerpoints.models.Tuple;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.black_ixx.playerpoints.util.PointsUtils;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.black_ixx.playerpoints.manager.LocaleManager;
import org.bukkit.Bukkit;
import java.util.UUID;
import org.black_ixx.playerpoints.config.SettingKey;
import com.vexsoftware.votifier.model.VotifierEvent;
import org.black_ixx.playerpoints.PlayerPoints;
import org.bukkit.event.Listener;

public class VotifierListener implements Listener
{
    private final PlayerPoints plugin;
    
    public VotifierListener(final PlayerPoints plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void vote(final VotifierEvent event) {
        if (event.getVote().getUsername() == null) {
            return;
        }
        final String name = event.getVote().getUsername();
        PointsUtils.getPlayerByName(name, playerInfo -> {
            if (playerInfo != null) {
                final int amount = SettingKey.VOTE_AMOUNT.get();
                final Player player = Bukkit.getPlayer((UUID)playerInfo.getFirst());
                if (!SettingKey.VOTE_ONLINE.get() || player != null) {
                    this.plugin.getAPI().give(playerInfo.getFirst(), amount);
                    if (player != null) {
                        this.plugin.getManager(LocaleManager.class).sendMessage((CommandSender)player, "votifier-voted", StringPlaceholders.builder("service", event.getVote().getServiceName()).add("amount", SettingKey.VOTE_AMOUNT.get()).build());
                    }
                }
            }
        });
    }
}
