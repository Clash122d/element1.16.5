// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.interfaces;

import me.neznamy.tab.api.TabPlayer;

public interface RawPacketFeature extends Feature
{
    Object onPacketReceive(final TabPlayer p0, final Object p1) throws Throwable;
    
    void onPacketSend(final TabPlayer p0, final Object p1) throws Throwable;
}
