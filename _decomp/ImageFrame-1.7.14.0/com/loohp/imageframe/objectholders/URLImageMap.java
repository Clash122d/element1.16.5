// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.UUID;
import org.bukkit.map.MapCursor;
import java.util.Map;
import org.bukkit.map.MapView;
import java.util.List;

public abstract class URLImageMap extends ImageMap
{
    protected String url;
    
    public URLImageMap(final ImageMapManager manager, final int imageIndex, final String name, final String url, final List<MapView> mapViews, final List<Integer> mapIds, final List<Map<String, MapCursor>> mapMarkers, final int width, final int height, final DitheringType ditheringType, final UUID creator, final Map<UUID, ImageMapAccessPermissionType> hasAccess, final long creationTime) {
        super(manager, imageIndex, name, mapViews, mapIds, mapMarkers, width, height, ditheringType, creator, hasAccess, creationTime);
        this.url = url;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public void setUrl(final String url) {
        this.url = url;
    }
}
