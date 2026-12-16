// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import org.bukkit.entity.ItemFrame;

public class ImageMapHitTargetResult
{
    private final ItemFrame itemFrame;
    private final ImageMap imageMap;
    private final IntPosition localTargetPixel;
    private final IntPosition targetPixel;
    
    public ImageMapHitTargetResult(final ItemFrame itemFrame, final ImageMap imageMap, final IntPosition localTargetPixel, final IntPosition targetPixel) {
        this.itemFrame = itemFrame;
        this.imageMap = imageMap;
        this.localTargetPixel = localTargetPixel;
        this.targetPixel = targetPixel;
    }
    
    public ItemFrame getItemFrame() {
        return this.itemFrame;
    }
    
    public ImageMap getImageMap() {
        return this.imageMap;
    }
    
    public IntPosition getLocalTargetPixel() {
        return this.localTargetPixel;
    }
    
    public IntPosition getTargetPixel() {
        return this.targetPixel;
    }
}
