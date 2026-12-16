// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.interfaces;

import me.neznamy.tab.api.TabPlayer;

public interface CommandListener extends Feature
{
    boolean onCommand(final TabPlayer p0, final String p1);
}
