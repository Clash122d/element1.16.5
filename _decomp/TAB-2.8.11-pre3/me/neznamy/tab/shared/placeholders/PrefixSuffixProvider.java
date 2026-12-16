// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.placeholders;

import me.neznamy.tab.api.TabPlayer;

public interface PrefixSuffixProvider
{
    String getPrefix(final TabPlayer p0);
    
    String getSuffix(final TabPlayer p0);
}
