// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.nms;

import com.loohp.imageframe.objectholders.CombinedMapItemInfo;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import org.bukkit.entity.Entity;
import java.util.ArrayList;
import com.loohp.imageframe.objectholders.MutablePair;
import org.bukkit.World;
import org.bukkit.map.MapCursor;
import org.bukkit.entity.Player;
import java.util.Set;
import org.bukkit.map.MapView;

public abstract class NMSWrapper
{
    public static final int COLOR_ARRAY_LENGTH = 16384;
    public static final byte[] EMPTY_BYTE_ARRAY;
    
    public abstract void setColors(final MapView p0, final byte[] p1);
    
    public abstract Set<Player> getViewers(final MapView p0);
    
    public abstract Object toNMSMapIcon(final MapCursor p0);
    
    public abstract Object toNMSMapIconType(final MapCursor.Type p0);
    
    public abstract boolean isRenderOnFrame(final MapCursor.Type p0);
    
    public abstract int getNextAvailableMapId(final World p0);
    
    public abstract MapView getMapOrCreateMissing(final World p0, final int p1);
    
    public abstract MutablePair<byte[], ArrayList<MapCursor>> bukkitRenderMap(final MapView p0, final Player p1);
    
    public abstract Set<Player> getEntityTrackers(final Entity p0);
    
    public abstract Object createMapPacket(final int p0, final byte[] p1, final Collection<MapCursor> p2);
    
    public abstract Object createItemFrameItemChangePacket(final int p0, final ItemStack p1);
    
    public abstract void sendPacket(final Player p0, final Object p1);
    
    public abstract CombinedMapItemInfo getCombinedMapItemInfo(final ItemStack p0);
    
    public abstract ItemStack withCombinedMapItemInfo(final ItemStack p0, final CombinedMapItemInfo p1);
    
    static {
        EMPTY_BYTE_ARRAY = new byte[0];
    }
}
