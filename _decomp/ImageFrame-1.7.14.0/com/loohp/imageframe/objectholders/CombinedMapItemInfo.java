// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.UUID;

public class CombinedMapItemInfo
{
    public static final String KEY = "CombinedImageMap";
    public static final String PLACEMENT_YAW_KEY = "CombinedImageMapPlacementYaw";
    public static final String PLACEMENT_UUID_KEY = "CombinedImageMapPlacementUUID";
    private final int imageMapIndex;
    private final PlacementInfo placementInfo;
    
    public CombinedMapItemInfo(final int imageMapIndex, final PlacementInfo placementInfo) {
        this.imageMapIndex = imageMapIndex;
        this.placementInfo = placementInfo;
    }
    
    public CombinedMapItemInfo(final int imageMapIndex) {
        this(imageMapIndex, null);
    }
    
    public int getImageMapIndex() {
        return this.imageMapIndex;
    }
    
    public boolean hasPlacement() {
        return this.placementInfo != null;
    }
    
    public PlacementInfo getPlacement() {
        return this.placementInfo;
    }
    
    public static class PlacementInfo
    {
        private final float yaw;
        private final UUID uuid;
        
        public PlacementInfo(final float yaw, final UUID uuid) {
            this.yaw = yaw;
            this.uuid = uuid;
        }
        
        public float getYaw() {
            return this.yaw;
        }
        
        public UUID getUniqueId() {
            return this.uuid;
        }
    }
}
