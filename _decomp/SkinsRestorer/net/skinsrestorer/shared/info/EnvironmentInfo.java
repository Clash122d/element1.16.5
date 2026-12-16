// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.info;

import java.util.Objects;
import net.skinsrestorer.shared.plugin.SRPlatformAdapter;

public final class EnvironmentInfo
{
    private final boolean hybrid;
    private final Platform platform;
    private final PlatformType platformType;
    private final ClassInfo classInfo;
    
    public EnvironmentInfo(final boolean hybrid, final Platform platform, final PlatformType platformType, final ClassInfo classInfo) {
        this.hybrid = hybrid;
        this.platform = platform;
        this.platformType = platformType;
        this.classInfo = classInfo;
    }
    
    public static EnvironmentInfo determineEnvironment(final SRPlatformAdapter<?, ?> adapter) {
        final ClassInfo info = ClassInfo.get();
        final Platform platform = adapter.getPlatform();
        final boolean hybrid = (platform == Platform.BUNGEE_CORD && info.isVelocity()) || (platform == Platform.VELOCITY && info.isBungeecord());
        return new EnvironmentInfo(hybrid, platform, platform.getPlatformType(), info);
    }
    
    public boolean hybrid() {
        return this.hybrid;
    }
    
    public Platform platform() {
        return this.platform;
    }
    
    public PlatformType platformType() {
        return this.platformType;
    }
    
    public ClassInfo classInfo() {
        return this.classInfo;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EnvironmentInfo)) {
            return false;
        }
        final EnvironmentInfo environmentInfo = (EnvironmentInfo)o;
        return this.hybrid == environmentInfo.hybrid && Objects.equals(this.platform, environmentInfo.platform) && Objects.equals(this.platformType, environmentInfo.platformType) && Objects.equals(this.classInfo, environmentInfo.classInfo);
    }
    
    @Override
    public int hashCode() {
        return (((0 * 31 + Boolean.hashCode(this.hybrid)) * 31 + Objects.hashCode(this.platform)) * 31 + Objects.hashCode(this.platformType)) * 31 + Objects.hashCode(this.classInfo);
    }
    
    @Override
    public String toString() {
        return String.format("%s[hybrid=%s, platform=%s, platformType=%s, classInfo=%s]", this.getClass().getSimpleName(), Boolean.toString(this.hybrid), Objects.toString(this.platform), Objects.toString(this.platformType), Objects.toString(this.classInfo));
    }
}
