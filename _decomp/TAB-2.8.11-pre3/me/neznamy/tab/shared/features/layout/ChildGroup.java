// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.layout;

import java.util.Iterator;
import java.util.ArrayList;
import me.neznamy.tab.api.TabPlayer;
import java.util.List;
import me.neznamy.tab.shared.placeholders.conditions.Condition;

public class ChildGroup
{
    private String title;
    private Condition condition;
    
    public ChildGroup(final String title, final Condition condition) {
        this.title = title;
        this.condition = condition;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public List<TabPlayer> selectPlayers(final List<TabPlayer> players) {
        if (this.condition == null) {
            return players;
        }
        final List<TabPlayer> selected = new ArrayList<TabPlayer>();
        for (final TabPlayer player : players) {
            if (this.condition == null || this.condition.isMet(player)) {
                selected.add(player);
            }
        }
        return selected;
    }
}
