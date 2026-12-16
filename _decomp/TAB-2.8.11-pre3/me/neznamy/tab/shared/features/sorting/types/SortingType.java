// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.sorting.types;

import java.util.Arrays;
import java.util.LinkedHashMap;
import me.neznamy.tab.shared.placeholders.Placeholder;
import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import java.util.List;

public abstract class SortingType
{
    protected final int DEFAULT_NUMBER = 500000000;
    protected String sortingPlaceholder;
    private List<String> usedPlaceholders;
    
    public SortingType(final String sortingPlaceholder) {
        this.sortingPlaceholder = sortingPlaceholder;
        this.usedPlaceholders = TAB.getInstance().getPlaceholderManager().getUsedPlaceholderIdentifiersRecursive(sortingPlaceholder);
    }
    
    protected String setPlaceholders(final String string, final TabPlayer player) {
        String replaced = string;
        if (string.contains("%")) {
            for (final String identifier : this.usedPlaceholders) {
                final Placeholder pl = TAB.getInstance().getPlaceholderManager().getPlaceholder(identifier);
                if (pl != null && replaced.contains(pl.getIdentifier())) {
                    replaced = pl.set(replaced, player);
                }
            }
        }
        return replaced;
    }
    
    protected LinkedHashMap<String, String> loadSortingList() {
        final LinkedHashMap<String, String> sortedGroups = new LinkedHashMap<String, String>();
        int index = 1;
        final List<String> configList = TAB.getInstance().getConfiguration().config.getStringList("group-sorting-priority-list", Arrays.asList("Owner", "Admin", "Mod", "Helper", "Builder", "Premium", "Player", "default"));
        final int charCount = String.valueOf(configList.size()).length();
        for (final Object group : configList) {
            String sort;
            for (sort = index + ""; sort.length() < charCount; sort = "0" + sort) {}
            for (final String group2 : String.valueOf(group).toLowerCase().split(" ")) {
                sortedGroups.put(group2, sort);
            }
            ++index;
        }
        return sortedGroups;
    }
    
    public abstract String getChars(final TabPlayer p0);
}
