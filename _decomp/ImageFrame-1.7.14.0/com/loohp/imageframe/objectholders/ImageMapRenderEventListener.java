// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import org.bukkit.map.MapCursor;
import java.util.Collection;
import org.bukkit.entity.Player;
import org.bukkit.map.MapView;

@FunctionalInterface
public interface ImageMapRenderEventListener
{
    void accept(final ImageMapManager p0, final ImageMap p1, final MapView p2, final Player p3, final MutablePair<byte[], Collection<MapCursor>> p4);
}
