// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.sorting.types;

import java.util.Iterator;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;
import java.util.LinkedHashMap;

public class GroupPermission extends SortingType
{
    private LinkedHashMap<String, String> sortedGroups;
    
    public GroupPermission(final String sortingPlaceholder) {
        super(sortingPlaceholder);
        this.sortedGroups = this.loadSortingList();
    }
    
    @Override
    public String getChars(final TabPlayer p) {
        String chars = null;
        for (final String localgroup : this.sortedGroups.keySet()) {
            if (p.hasPermission("tab.sort." + localgroup)) {
                chars = this.sortedGroups.get(localgroup.toLowerCase());
                p.setTeamNameNote("Highest sorting permission: &etab.sort." + localgroup + " &a(#" + Integer.parseInt(chars) + " in sorting list)");
                if (p.hasPermission("random.permission")) {
                    p.setTeamNameNote(p.getTeamNameNote() + ". &cThis user appears to have all permissions. Is he OP?");
                    break;
                }
                break;
            }
        }
        if (chars == null) {
            chars = "9";
            TAB.getInstance().getErrorManager().oneTimeConsoleError("Sorting by permissions is enabled but player " + p.getName() + " does not have any sorting permission. Configure sorting permissions or disable sorting by permissions like it is by default.");
            p.setTeamNameNote("&cPlayer does not have sorting permission for any group in sorting list");
        }
        return chars;
    }
    
    @Override
    public String toString() {
        return "GROUP_PERMISSIONS";
    }
}
