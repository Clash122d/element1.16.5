// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.sorting.types;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;
import java.util.LinkedHashMap;

public class Groups extends SortingType
{
    private LinkedHashMap<String, String> sortedGroups;
    
    public Groups(final String sortingPlaceholder) {
        super(sortingPlaceholder);
        this.sortedGroups = this.loadSortingList();
    }
    
    @Override
    public String getChars(final TabPlayer p) {
        final String group = p.getGroup();
        String chars = this.sortedGroups.get(group.toLowerCase());
        if (chars == null) {
            chars = "9";
            if (!group.equals("<null>")) {
                TAB.getInstance().getErrorManager().oneTimeConsoleError("Group \"&e" + group + "&c\" is not defined in sorting list! This will result in players in that group not being sorted correctly. To fix this, add group \"&e" + group + "&c\" into &egroup-sorting-priority-list in config.yml&c. Your current list: " + this.sortedGroups.keySet());
            }
            p.setTeamNameNote("&cPlayer's primary group is not in sorting list");
        }
        else {
            p.setTeamNameNote("Primary group is #" + Integer.parseInt(chars) + " in sorting list");
        }
        return chars;
    }
    
    @Override
    public String toString() {
        return "GROUPS";
    }
}
