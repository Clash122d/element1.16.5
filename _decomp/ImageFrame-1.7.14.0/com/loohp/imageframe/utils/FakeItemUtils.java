// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import org.bukkit.map.MapView;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import com.loohp.imageframe.nms.NMS;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Player;

public class FakeItemUtils
{
    public static void sendFakeItemChange(final Player player, final List<ItemFrameUpdateData> updateData) {
        final List<Object> packets = new ArrayList<Object>(updateData.size());
        for (final ItemFrameUpdateData itemFrameUpdateData : updateData) {
            packets.add(NMS.getInstance().createItemFrameItemChangePacket(itemFrameUpdateData.getEntityId(), itemFrameUpdateData.getItemStack()));
        }
        if (player.isOnline()) {
            for (final Object packet : packets) {
                NMS.getInstance().sendPacket(player, packet);
            }
        }
    }
    
    public static void sendFakeItemChange(final Player player, final int entityId, final ItemStack itemStack) {
        final Object packet = NMS.getInstance().createItemFrameItemChangePacket(entityId, itemStack);
        if (player.isOnline()) {
            NMS.getInstance().sendPacket(player, packet);
        }
    }
    
    public static class ItemFrameUpdateData
    {
        private final int entityId;
        private final ItemStack itemStack;
        private final int realMapId;
        private final MapView mapView;
        private final int currentPosition;
        
        public ItemFrameUpdateData(final int entityId, final ItemStack itemStack, final int realMapId, final MapView mapView, final int currentPosition) {
            this.entityId = entityId;
            this.itemStack = itemStack;
            this.realMapId = realMapId;
            this.mapView = mapView;
            this.currentPosition = currentPosition;
        }
        
        public int getEntityId() {
            return this.entityId;
        }
        
        public ItemStack getItemStack() {
            return this.itemStack;
        }
        
        public int getRealMapId() {
            return this.realMapId;
        }
        
        public MapView getMapView() {
            return this.mapView;
        }
        
        public int getCurrentPosition() {
            return this.currentPosition;
        }
    }
}
