// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects;

import org.bukkit.entity.Player;

public interface ScoreboardImplementation
{
    boolean hasMaxLength();
    
    boolean hasScoreboard(final Player p0, final String p1);
    
    boolean isInitialized(final PlayerScoreboard p0);
    
    void initialize(final PlayerScoreboard p0, final String p1);
    
    boolean isValid(final PlayerScoreboard p0);
    
    void setTitle(final PlayerScoreboard p0, final String p1);
    
    void setLine(final Player p0, final String p1, final String p2, final String p3, final boolean p4);
    
    void remove(final PlayerScoreboard p0);
    
    void updateScore(final PlayerScoreboard p0, final String p1, final int p2, final boolean p3);
    
    void resetScores(final Player p0, final PlayerScoreboard p1, final String p2);
    
    void registerTeam(final Player p0, final String p1, final String p2, final boolean p3);
    
    void unregisterTeam(final Player p0, final String p1);
}
