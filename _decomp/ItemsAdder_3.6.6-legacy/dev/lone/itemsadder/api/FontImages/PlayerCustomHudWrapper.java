// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.FontImages;

import java.util.List;
import ia.m.aV;

public class PlayerCustomHudWrapper extends PlayerQuantityHudWrapper
{
    private final aV internalCustomHud;
    
    public PlayerCustomHudWrapper(final PlayerHudsHolderWrapper playerHudsHolderWrapper, final String s) {
        super(playerHudsHolderWrapper, s);
        this.internalCustomHud = (aV)this.internal;
    }
    
    public void clearFontImagesAndRefresh() {
        this.internalCustomHud.kK.clear();
        this.playerHUDsHolderWrapper.getInternal().recalculateOffsets();
    }
    
    public void setFontImages(final List<FontImageWrapper> list) {
        this.clearFontImagesAndRefresh();
        for (int i = 0; i < list.size(); ++i) {
            this.internalCustomHud.kK.add(((FontImageWrapper)list.get(i)).getInternal());
        }
    }
    
    public void removeFontImageByIndex(final int n) {
        this.internalCustomHud.kK.remove(n);
    }
    
    public void addFontImageToIndex(final FontImageWrapper fontImageWrapper, final int n) {
        if (fontImageWrapper.getInternal() != null) {
            this.internalCustomHud.kK.add(n, fontImageWrapper.getInternal());
        }
    }
    
    public void addFontImage(final FontImageWrapper fontImageWrapper) {
        if (fontImageWrapper.getInternal() != null) {
            this.internalCustomHud.kK.add(fontImageWrapper.getInternal());
        }
    }
    
    public int getFontImagesCount() {
        return this.internalCustomHud.kK.size();
    }
}
