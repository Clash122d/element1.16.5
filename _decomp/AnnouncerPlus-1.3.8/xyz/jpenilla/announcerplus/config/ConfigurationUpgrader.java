// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.config;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.transformation.ConfigurationTransformation;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\fJ%\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\b\b\u0000\u0010\b*\u00020\t2\u0006\u0010\n\u001a\u0002H\bH\u0016¢\u0006\u0002\u0010\u000bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/config/ConfigurationUpgrader;", "", "upgrader", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/transformation/ConfigurationTransformation$Versioned;", "getUpgrader", "()Lorg/spongepowered/configurate/transformation/ConfigurationTransformation$Versioned;", "upgrade", "Lxyz/jpenilla/announcerplus/config/ConfigurationUpgrader$UpgradeResult;", "N", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;", "node", "(Lorg/spongepowered/configurate/ConfigurationNode;)Lxyz/jpenilla/announcerplus/config/ConfigurationUpgrader$UpgradeResult;", "UpgradeResult", "AnnouncerPlus" })
public interface ConfigurationUpgrader
{
    @NotNull
    ConfigurationTransformation.Versioned getUpgrader();
    
    @NotNull
     <N extends ConfigurationNode> UpgradeResult<N> upgrade(@NotNull final N p0);
    
    @Metadata(mv = { 2, 0, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
        @NotNull
        public static <N extends ConfigurationNode> UpgradeResult<N> upgrade(@NotNull final ConfigurationUpgrader $this, @NotNull final N node) {
            Intrinsics.checkNotNullParameter(node, "node");
            final int original = $this.getUpgrader().version(node);
            $this.getUpgrader().apply(node);
            final int new1 = $this.getUpgrader().version(node);
            return new UpgradeResult<N>(original, new1, node, false, 8, null);
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B)\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\u000e\u0010\u0016\u001a\u00028\u0000H\u00c6\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u0017\u001a\u00020\tH\u00c6\u0003J<\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00028\u00002\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f" }, d2 = { "Lxyz/jpenilla/announcerplus/config/ConfigurationUpgrader$UpgradeResult;", "N", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;", "", "originalVersion", "", "newVersion", "node", "didUpgrade", "", "<init>", "(IILorg/spongepowered/configurate/ConfigurationNode;Z)V", "getOriginalVersion", "()I", "getNewVersion", "getNode", "()Lorg/spongepowered/configurate/ConfigurationNode;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;", "getDidUpgrade", "()Z", "component1", "component2", "component3", "component4", "copy", "(IILorg/spongepowered/configurate/ConfigurationNode;Z)Lxyz/jpenilla/announcerplus/config/ConfigurationUpgrader$UpgradeResult;", "equals", "other", "hashCode", "toString", "", "AnnouncerPlus" })
    public static final class UpgradeResult<N extends ConfigurationNode>
    {
        private final int originalVersion;
        private final int newVersion;
        @NotNull
        private final N node;
        private final boolean didUpgrade;
        
        public UpgradeResult(final int originalVersion, final int newVersion, @NotNull final N node, final boolean didUpgrade) {
            Intrinsics.checkNotNullParameter(node, "node");
            this.originalVersion = originalVersion;
            this.newVersion = newVersion;
            this.node = node;
            this.didUpgrade = didUpgrade;
        }
        
        public final int getOriginalVersion() {
            return this.originalVersion;
        }
        
        public final int getNewVersion() {
            return this.newVersion;
        }
        
        @NotNull
        public final N getNode() {
            return this.node;
        }
        
        public final boolean getDidUpgrade() {
            return this.didUpgrade;
        }
        
        public final int component1() {
            return this.originalVersion;
        }
        
        public final int component2() {
            return this.newVersion;
        }
        
        @NotNull
        public final N component3() {
            return this.node;
        }
        
        public final boolean component4() {
            return this.didUpgrade;
        }
        
        @NotNull
        public final UpgradeResult<N> copy(final int originalVersion, final int newVersion, @NotNull final N node, final boolean didUpgrade) {
            Intrinsics.checkNotNullParameter(node, "node");
            return new UpgradeResult<N>(originalVersion, newVersion, node, didUpgrade);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "UpgradeResult(originalVersion=" + this.originalVersion + ", newVersion=" + this.newVersion + ", node=" + this.node + ", didUpgrade=" + this.didUpgrade + ')';
        }
        
        @Override
        public int hashCode() {
            int result = Integer.hashCode(this.originalVersion);
            result = result * 31 + Integer.hashCode(this.newVersion);
            result = result * 31 + this.node.hashCode();
            result = result * 31 + Boolean.hashCode(this.didUpgrade);
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpgradeResult)) {
                return false;
            }
            final UpgradeResult upgradeResult = (UpgradeResult)other;
            return this.originalVersion == upgradeResult.originalVersion && this.newVersion == upgradeResult.newVersion && Intrinsics.areEqual(this.node, upgradeResult.node) && this.didUpgrade == upgradeResult.didUpgrade;
        }
    }
}
