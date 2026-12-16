// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.sorting;

import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.ArrayList;
import me.neznamy.tab.shared.features.sorting.types.PlaceholderHighToLow;
import me.neznamy.tab.shared.features.sorting.types.PlaceholderLowToHigh;
import me.neznamy.tab.shared.features.sorting.types.PlaceholderZtoA;
import me.neznamy.tab.shared.features.sorting.types.PlaceholderAtoZ;
import me.neznamy.tab.shared.features.sorting.types.GroupPermission;
import me.neznamy.tab.shared.features.sorting.types.Groups;
import java.util.HashMap;
import java.util.List;
import me.neznamy.tab.shared.features.sorting.types.SortingType;
import java.util.Map;
import me.neznamy.tab.shared.TAB;

public class Sorting
{
    private TAB tab;
    private Map<String, SortingType> types;
    public String sortingPlaceholder;
    private boolean caseSensitiveSorting;
    public List<SortingType> sorting;
    
    public Sorting(final TAB tab) {
        this.types = new HashMap<String, SortingType>();
        this.caseSensitiveSorting = true;
        this.tab = tab;
        this.types.put("GROUPS", new Groups(this.sortingPlaceholder));
        this.types.put("GROUP_PERMISSIONS", new GroupPermission(this.sortingPlaceholder));
        if (tab.getConfiguration().premiumconfig != null) {
            this.sortingPlaceholder = tab.getConfiguration().premiumconfig.getString("sorting-placeholder", "%some_level_maybe?%");
            this.caseSensitiveSorting = tab.getConfiguration().premiumconfig.getBoolean("case-sentitive-sorting", true);
            this.types.put("PLACEHOLDER_A_TO_Z", new PlaceholderAtoZ(this.sortingPlaceholder));
            this.types.put("PLACEHOLDER_Z_TO_A", new PlaceholderZtoA(this.sortingPlaceholder));
            this.types.put("PLACEHOLDER_LOW_TO_HIGH", new PlaceholderLowToHigh(this.sortingPlaceholder));
            this.types.put("PLACEHOLDER_HIGH_TO_LOW", new PlaceholderHighToLow(this.sortingPlaceholder));
            this.sorting = this.compile(tab.getConfiguration().premiumconfig.getString("sorting-type", "GROUPS"));
        }
        else {
            this.sorting = new ArrayList<SortingType>();
            if (tab.getConfiguration().config.getBoolean("sort-players-by-permissions", false)) {
                this.sorting.add(this.types.get("GROUP_PERMISSIONS"));
            }
            else {
                this.sorting.add(this.types.get("GROUPS"));
            }
        }
        tab.getCPUManager().startRepeatingMeasuredTask(1000, "refreshing team names", TabFeature.NAMETAGS, UsageType.REFRESHING_TEAM_NAME, new Runnable() {
            @Override
            public void run() {
                for (final TabPlayer p : tab.getPlayers()) {
                    if (!p.isLoaded()) {
                        continue;
                    }
                    final String newName = Sorting.this.getTeamName(p);
                    if (p.getTeamName().equals(newName)) {
                        continue;
                    }
                    p.unregisterTeam();
                    p.setTeamName(newName);
                    p.registerTeam();
                }
            }
        });
    }
    
    private List<SortingType> compile(final String string) {
        final List<SortingType> list = new ArrayList<SortingType>();
        for (final String element : string.split("_THEN_")) {
            final SortingType type = this.types.get(element.toUpperCase());
            if (type == null) {
                this.tab.getErrorManager().startupWarn("\"&e" + type + "&c\" is not a valid sorting type element. Valid options are: &e" + this.types.keySet() + ". &bUsing GROUPS");
            }
            else {
                list.add(type);
            }
        }
        if (list.isEmpty()) {
            list.add(this.types.get("GROUPS"));
        }
        return list;
    }
    
    public String getTeamName(final TabPlayer p) {
        String teamName = "";
        for (final SortingType type : this.sorting) {
            teamName += type.getChars(p);
        }
        if (teamName.length() > 12) {
            teamName = teamName.substring(0, 12);
        }
        teamName += p.getName();
        if (teamName.length() > 15) {
            teamName = teamName.substring(0, 15);
        }
        return this.checkTeamName(p, teamName, 65);
    }
    
    private String checkTeamName(final TabPlayer p, final String currentName, final int id) {
        String potentialTeamName = currentName;
        if (!this.caseSensitiveSorting) {
            potentialTeamName = potentialTeamName.toLowerCase();
        }
        potentialTeamName += (char)id;
        for (final TabPlayer all : this.tab.getPlayers()) {
            if (all == p) {
                continue;
            }
            if (all.getTeamName() != null && all.getTeamName().equals(potentialTeamName)) {
                return this.checkTeamName(p, currentName, id + 1);
            }
        }
        return potentialTeamName;
    }
    
    public String typesToString() {
        final String[] elements = new String[this.sorting.size()];
        for (int i = 0; i < this.sorting.size(); ++i) {
            elements[i] = this.sorting.get(i).toString();
        }
        return String.join(" then ", (CharSequence[])elements);
    }
}
