// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles;

import org.black_ixx.playerpoints.PlayerPoints;
import org.black_ixx.playerpoints.PlayerPointsAPI;
import org.bukkit.entity.Player;

public interface Economy
{
    int getBalance(final Player player);
    
    void withdrawBalance(final Player player, final int balance);
    
    public static class PointsEconomy implements Economy
    {
        private final PlayerPointsAPI playerPointsAPI;
        
        public PointsEconomy() {
            this.playerPointsAPI = PlayerPoints.getInstance().getAPI();
        }
        
        @Override
        public int getBalance(final Player player) {
            return this.playerPointsAPI.look(player.getUniqueId());
        }
        
        @Override
        public void withdrawBalance(final Player player, final int balance) {
            this.playerPointsAPI.take(player.getUniqueId(), balance);
        }
    }
}
