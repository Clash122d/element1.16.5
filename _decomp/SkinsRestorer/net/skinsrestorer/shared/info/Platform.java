// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.info;

import net.skinsrestorer.shared.utils.SRHelpers;

public enum Platform
{
    BUKKIT(PlatformType.SERVER), 
    BUNGEE_CORD(PlatformType.PROXY), 
    VELOCITY(PlatformType.PROXY);
    
    private final PlatformType platformType;
    
    public String getPlatformDescription() {
        return String.format("%s %s", SRHelpers.lowerCaseCapitalize(this.name()), SRHelpers.lowerCaseCapitalize(this.platformType.name()));
    }
    
    public PlatformType getPlatformType() {
        return this.platformType;
    }
    
    private Platform(final PlatformType platformType) {
        this.platformType = platformType;
    }
}
