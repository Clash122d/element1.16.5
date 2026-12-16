// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.sorting.types;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;

public class PlaceholderLowToHigh extends SortingType
{
    public PlaceholderLowToHigh(final String sortingPlaceholder) {
        super(sortingPlaceholder);
    }
    
    @Override
    public String getChars(final TabPlayer p) {
        final int intValue = TAB.getInstance().getErrorManager().parseInteger(this.setPlaceholders(this.sortingPlaceholder, p), 0, "numeric sorting placeholder");
        return String.valueOf(500000000 + intValue);
    }
    
    @Override
    public String toString() {
        return "PLACEHOLDER_LOW_TO_HIGH";
    }
}
