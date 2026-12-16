// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scoreboard;

import org.bukkit.entity.Player;
import org.bukkit.scoreboard.DisplaySlot;
import javax.annotation.Nullable;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public interface Scoreboard
{
    ScoreboardTeam createTeam(final String p0, final String p1, final boolean p2);
    
    default ScoreboardTeam createTeam(final String id, final String title) {
        return this.createTeam(id, title, true);
    }
    
    default ScoreboardTeam createTeam(final String title, final boolean autoSubscribe) {
        return this.createTeam(Long.toHexString(System.nanoTime()), title, autoSubscribe);
    }
    
    default ScoreboardTeam createTeam(final String title) {
        return this.createTeam(title, true);
    }
    
    @Nullable
    ScoreboardTeam getTeam(final String p0);
    
    boolean removeTeam(final String p0);
    
    ScoreboardObjective createObjective(final String p0, final String p1, final DisplaySlot p2, final boolean p3);
    
    default ScoreboardObjective createObjective(final String id, final String title, final DisplaySlot displaySlot) {
        return this.createObjective(id, title, displaySlot, true);
    }
    
    default ScoreboardObjective createObjective(final String title, final DisplaySlot displaySlot, final boolean autoSubscribe) {
        return this.createObjective(Long.toHexString(System.nanoTime()), title, displaySlot, autoSubscribe);
    }
    
    default ScoreboardObjective createObjective(final String title, final DisplaySlot displaySlot) {
        return this.createObjective(title, displaySlot, true);
    }
    
    @Nullable
    ScoreboardObjective getObjective(final String p0);
    
    boolean removeObjective(final String p0);
    
    ScoreboardTeam createPlayerTeam(final Player p0, final String p1, final String p2, final boolean p3);
    
    default ScoreboardTeam createPlayerTeam(final Player player, final String id, final String title) {
        return this.createPlayerTeam(player, id, title, true);
    }
    
    default ScoreboardTeam createPlayerTeam(final Player player, final String title, final boolean autoSubscribe) {
        return this.createPlayerTeam(player, Long.toHexString(System.nanoTime()), title, autoSubscribe);
    }
    
    default ScoreboardTeam createPlayerTeam(final Player player, final String title) {
        return this.createPlayerTeam(player, title, true);
    }
    
    @Nullable
    ScoreboardTeam getPlayerTeam(final Player p0, final String p1);
    
    boolean removePlayerTeam(final Player p0, final String p1);
    
    ScoreboardObjective createPlayerObjective(final Player p0, final String p1, final String p2, final DisplaySlot p3, final boolean p4);
    
    default ScoreboardObjective createPlayerObjective(final Player player, final String id, final String title, final DisplaySlot displaySlot) {
        return this.createPlayerObjective(player, id, title, displaySlot, true);
    }
    
    default ScoreboardObjective createPlayerObjective(final Player player, final String title, final DisplaySlot displaySlot, final boolean autoSubscribe) {
        return this.createPlayerObjective(player, Long.toHexString(System.nanoTime()), title, displaySlot, autoSubscribe);
    }
    
    default ScoreboardObjective createPlayerObjective(final Player player, final String title, final DisplaySlot displaySlot) {
        return this.createPlayerObjective(player, title, displaySlot, true);
    }
    
    @Nullable
    ScoreboardObjective getPlayerObjective(final Player p0, final String p1);
    
    boolean removePlayerObjective(final Player p0, final String p1);
}
