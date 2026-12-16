// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.interfaces;

import java.util.Iterator;
import java.util.List;
import me.neznamy.tab.shared.cpu.TabFeature;

public interface Feature
{
    TabFeature getFeatureType();
    
    default boolean isDisabledWorld(final List<String> disabledWorlds, final String world) {
        if (disabledWorlds == null) {
            return false;
        }
        if (disabledWorlds.contains("WHITELIST")) {
            for (final String enabled : disabledWorlds) {
                if (enabled != null && enabled.equalsIgnoreCase(world)) {
                    return false;
                }
            }
            return true;
        }
        for (final String disabled : disabledWorlds) {
            if (disabled != null && disabled.equalsIgnoreCase(world)) {
                return true;
            }
        }
        return false;
    }
}
