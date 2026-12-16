// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scoreboard;

import org.bukkit.entity.Player;
import java.util.Collection;
import javax.annotation.Nullable;
import java.util.Map;
import org.bukkit.scoreboard.DisplaySlot;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public interface ScoreboardObjective
{
    String getId();
    
    boolean shouldAutoSubscribe();
    
    void setAutoSubscribe(final boolean p0);
    
    String getDisplayName();
    
    void setDisplayName(final String p0);
    
    DisplaySlot getDisplaySlot();
    
    void setDisplaySlot(final DisplaySlot p0);
    
    Map<String, Integer> getScores();
    
    boolean hasScore(final String p0);
    
    @Nullable
    Integer getScore(final String p0);
    
    void setScore(final String p0, final int p1);
    
    boolean removeScore(final String p0);
    
    void clearScores();
    
    void applyScores(final Map<String, Integer> p0);
    
    void applyLines(final String... p0);
    
    void applyLines(final Collection<String> p0);
    
    void subscribe(final Player p0);
    
    void unsubscribe(final Player p0);
    
    void unsubscribe(final Player p0, final boolean p1);
    
    void unsubscribeAll();
}
