// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.hook;

import java.util.List;
import org.black_ixx.playerpoints.models.SortedPlayer;
import org.black_ixx.playerpoints.util.PointsUtils;
import org.bukkit.OfflinePlayer;
import org.black_ixx.playerpoints.manager.LocaleManager;
import org.black_ixx.playerpoints.manager.LeaderboardManager;
import org.black_ixx.playerpoints.manager.DataManager;
import org.black_ixx.playerpoints.PlayerPoints;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class PointsPlaceholderExpansion extends PlaceholderExpansion
{
    private final PlayerPoints playerPoints;
    private final DataManager dataManager;
    private final LeaderboardManager leaderboardManager;
    private final LocaleManager localeManager;
    
    public PointsPlaceholderExpansion(final PlayerPoints playerPoints) {
        this.playerPoints = playerPoints;
        this.dataManager = playerPoints.getManager(DataManager.class);
        this.leaderboardManager = playerPoints.getManager(LeaderboardManager.class);
        this.localeManager = playerPoints.getManager(LocaleManager.class);
    }
    
    public String onRequest(final OfflinePlayer player, final String placeholder) {
        if (player != null) {
            final String lowerCase = placeholder.toLowerCase();
            switch (lowerCase) {
                case "points": {
                    return String.valueOf(this.dataManager.getEffectivePoints(player.getUniqueId()));
                }
                case "points_formatted": {
                    return PointsUtils.formatPoints(this.dataManager.getEffectivePoints(player.getUniqueId()));
                }
                case "points_shorthand": {
                    return PointsUtils.formatPointsShorthand(this.dataManager.getEffectivePoints(player.getUniqueId()));
                }
                case "leaderboard_position": {
                    final Long position = this.leaderboardManager.getPlayerLeaderboardPosition(player.getUniqueId());
                    return String.valueOf((position != null) ? position : -1L);
                }
                case "leaderboard_position_formatted": {
                    try {
                        final Long position2 = this.leaderboardManager.getPlayerLeaderboardPosition(player.getUniqueId());
                        return PointsUtils.formatPoints((position2 != null) ? ((long)position2) : -1L);
                    }
                    catch (final Exception e) {
                        return null;
                    }
                    break;
                }
            }
        }
        if (placeholder.toLowerCase().startsWith("leaderboard_")) {
            try {
                String suffix = placeholder.substring("leaderboard_".length());
                final int underscoreIndex = suffix.indexOf(95);
                int position3;
                if (underscoreIndex != -1) {
                    final String positionValue = suffix.substring(0, underscoreIndex);
                    suffix = suffix.substring(underscoreIndex + 1);
                    position3 = Integer.parseInt(positionValue);
                }
                else {
                    position3 = Integer.parseInt(suffix);
                    suffix = "";
                }
                final List<SortedPlayer> leaderboard = this.leaderboardManager.getLeaderboard();
                if (position3 > leaderboard.size()) {
                    return this.localeManager.getLocaleMessage("leaderboard-empty-entry");
                }
                final SortedPlayer leader = leaderboard.get(position3 - 1);
                if (suffix.isEmpty()) {
                    return leader.getUsername();
                }
                final String lowerCase2 = suffix.toLowerCase();
                switch (lowerCase2) {
                    case "amount": {
                        return String.valueOf(leader.getPoints());
                    }
                    case "amount_formatted": {
                        return PointsUtils.formatPoints(leader.getPoints());
                    }
                    case "amount_shorthand": {
                        return PointsUtils.formatPointsShorthand(leader.getPoints());
                    }
                }
            }
            catch (final Exception e2) {
                return null;
            }
        }
        return null;
    }
    
    public boolean persist() {
        return true;
    }
    
    public String getIdentifier() {
        return this.playerPoints.getDescription().getName().toLowerCase();
    }
    
    public String getAuthor() {
        return this.playerPoints.getDescription().getAuthors().get(0);
    }
    
    public String getVersion() {
        return this.playerPoints.getDescription().getVersion();
    }
}
