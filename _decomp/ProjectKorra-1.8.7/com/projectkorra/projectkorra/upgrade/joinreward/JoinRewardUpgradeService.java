// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.upgrade.joinreward;

import java.util.concurrent.CompletableFuture;
import net.kyori.adventure.audience.Audience;
import com.projectkorra.projectkorra.config.GeneralConfig;
import com.projectkorra.projectkorra.config.JoinRewardConfig;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import java.util.HashSet;
import org.bukkit.entity.Player;
import java.util.Set;
import com.projectkorra.projectkorra.ProjectKorra;
import lombok.Generated;
import java.util.logging.Logger;

public class JoinRewardUpgradeService
{
    @Generated
    private static final Logger log;
    private final ProjectKorra projectKorra;
    private final Set<Player> checkedPlayers;
    
    public JoinRewardUpgradeService(final ProjectKorra projectKorra) {
        this.checkedPlayers = new HashSet<Player>();
        this.projectKorra = projectKorra;
        Bukkit.getPluginManager().registerEvents((Listener)new JoinRewardUpgradeListener(this), (Plugin)projectKorra);
    }
    
    public void onWorldChange(final Player player, final World world) {
        if (this.checkedPlayers.contains(player)) {
            return;
        }
        if (!JoinRewardConfig.getInstance().isGiveRewardOnJoin()) {
            return;
        }
        if (!GeneralConfig.getInstance().isGameWorld(world)) {
            return;
        }
        this.giveReward(player).thenAccept(isRewarded -> {
            this.checkedPlayers.add(player);
            if (!(!isRewarded)) {
                JoinRewardConfig.getInstance().getMessageReward().send((Audience)player);
                player.playSound(JoinRewardConfig.getInstance().getSoundReward().getSound());
            }
        });
    }
    
    public void onQuit(final Player player) {
        this.checkedPlayers.remove(player);
    }
    
    public CompletableFuture<Boolean> isRewarded(final String player) {
        final JoinRewardUpgradeSqlService sqlService = ProjectKorra.getJoinRewardUpgradeSqlService();
        if (!sqlService.isConnected()) {
            return CompletableFuture.completedFuture(false);
        }
        return CompletableFuture.supplyAsync(() -> sqlService.isRewarded(player));
    }
    
    public CompletableFuture<Boolean> isRewarded(final Player player) {
        final String playerName = player.getName();
        return this.isRewarded(playerName);
    }
    
    public CompletableFuture<Boolean> giveReward(final String player) {
        return this.isRewarded(player).thenApply(isRewarded -> {
            if (isRewarded) {
                return Boolean.valueOf(false);
            }
            else {
                final int gemRewardAmount = JoinRewardConfig.getInstance().getGemRewardAmount();
                final boolean isGemsGave = ProjectKorra.getGemUpgradeSqlService().giveGems(player, gemRewardAmount);
                if (!isGemsGave) {
                    return Boolean.valueOf(false);
                }
                else {
                    final boolean isRewardGave = ProjectKorra.getJoinRewardUpgradeSqlService().giveReward(player, gemRewardAmount);
                    if (!isRewardGave) {
                        ProjectKorra.getGemUpgradeSqlService().takeGems(player, gemRewardAmount);
                        return Boolean.valueOf(false);
                    }
                    else {
                        return Boolean.valueOf(true);
                    }
                }
            }
        });
    }
    
    public CompletableFuture<Boolean> giveReward(final Player player) {
        final String playerName = player.getName();
        return this.giveReward(playerName);
    }
    
    static {
        log = Logger.getLogger(JoinRewardUpgradeService.class.getName());
    }
}
