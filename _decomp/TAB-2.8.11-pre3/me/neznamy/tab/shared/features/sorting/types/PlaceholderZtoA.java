// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.sorting.types;

import me.neznamy.tab.api.TabPlayer;

public class PlaceholderZtoA extends SortingType
{
    public PlaceholderZtoA(final String sortingPlaceholder) {
        super(sortingPlaceholder);
    }
    
    @Override
    public String getChars(final TabPlayer p) {
        final char[] chars = this.setPlaceholders(this.sortingPlaceholder, p).toCharArray();
        for (int i = 0; i < chars.length; ++i) {
            final char c = chars[i];
            if (c >= 'A' && c <= 'Z') {
                chars[i] = (char)('\u009b' - c);
            }
            if (c >= 'a' && c <= 'z') {
                chars[i] = (char)('\u00db' - c);
            }
        }
        return new String(chars);
    }
    
    @Override
    public String toString() {
        return "PLACEHOLDER_Z_TO_A";
    }
}
