// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.interfaces;

import java.util.List;
import me.neznamy.tab.api.TabPlayer;

public interface Refreshable extends Feature
{
    void refresh(final TabPlayer p0, final boolean p1);
    
    List<String> getUsedPlaceholders();
    
    void refreshUsedPlaceholders();
}
