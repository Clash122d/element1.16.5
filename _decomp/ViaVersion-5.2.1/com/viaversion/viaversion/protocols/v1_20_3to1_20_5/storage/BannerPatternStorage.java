// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.storage;

import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.BannerPatterns1_20_5;
import com.viaversion.viaversion.util.KeyMappings;
import com.viaversion.viaversion.api.connection.StorableObject;

public final class BannerPatternStorage implements StorableObject
{
    private KeyMappings bannerPatterns;
    
    public BannerPatternStorage() {
        this.bannerPatterns = BannerPatterns1_20_5.PATTERNS;
    }
    
    public KeyMappings bannerPatterns() {
        return this.bannerPatterns;
    }
    
    public void setBannerPatterns(final KeyMappings bannerPatterns) {
        this.bannerPatterns = bannerPatterns;
    }
    
    public String pattern(final int id) {
        return this.bannerPatterns.idToKey(id);
    }
    
    @Override
    public boolean clearOnServerSwitch() {
        return false;
    }
}
