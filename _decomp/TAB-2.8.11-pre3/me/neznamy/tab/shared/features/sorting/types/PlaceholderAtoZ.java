// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.sorting.types;

import me.neznamy.tab.api.TabPlayer;

public class PlaceholderAtoZ extends SortingType
{
    public PlaceholderAtoZ(final String sortingPlaceholder) {
        super(sortingPlaceholder);
    }
    
    @Override
    public String getChars(final TabPlayer p) {
        return this.setPlaceholders(this.sortingPlaceholder, p);
    }
    
    @Override
    public String toString() {
        return "PLACEHOLDER_A_TO_Z";
    }
}
