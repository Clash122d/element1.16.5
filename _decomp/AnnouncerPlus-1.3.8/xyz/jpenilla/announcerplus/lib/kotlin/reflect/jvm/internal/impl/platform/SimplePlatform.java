// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.platform;

import org.jetbrains.annotations.NotNull;

public abstract class SimplePlatform
{
    @NotNull
    private final String platformName;
    @NotNull
    private final TargetPlatformVersion targetPlatformVersion;
    
    @NotNull
    @Override
    public String toString() {
        final String targetName = this.getTargetName();
        return (targetName.length() > 0) ? (this.platformName + " (" + targetName + ')') : this.platformName;
    }
    
    @NotNull
    public String getTargetName() {
        return this.getTargetPlatformVersion().getDescription();
    }
    
    @NotNull
    public TargetPlatformVersion getTargetPlatformVersion() {
        return this.targetPlatformVersion;
    }
}
