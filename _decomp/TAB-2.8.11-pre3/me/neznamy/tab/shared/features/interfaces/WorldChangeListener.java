// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.interfaces;

import me.neznamy.tab.api.TabPlayer;

public interface WorldChangeListener extends Feature
{
    void onWorldChange(final TabPlayer p0, final String p1, final String p2);
}
