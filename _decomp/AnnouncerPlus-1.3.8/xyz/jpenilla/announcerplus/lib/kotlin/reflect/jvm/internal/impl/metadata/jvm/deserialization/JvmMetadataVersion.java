// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

public final class JvmMetadataVersion extends BinaryVersion
{
    @NotNull
    public static final Companion Companion;
    private final boolean isStrictSemantics;
    @JvmField
    @NotNull
    public static final JvmMetadataVersion INSTANCE;
    @JvmField
    @NotNull
    public static final JvmMetadataVersion INSTANCE_NEXT;
    @JvmField
    @NotNull
    public static final JvmMetadataVersion INVALID_VERSION;
    
    public JvmMetadataVersion(@NotNull final int[] versionArray, final boolean isStrictSemantics) {
        Intrinsics.checkNotNullParameter(versionArray, "versionArray");
        super(Arrays.copyOf(versionArray, versionArray.length));
        this.isStrictSemantics = isStrictSemantics;
    }
    
    public final boolean isStrictSemantics() {
        return this.isStrictSemantics;
    }
    
    public JvmMetadataVersion(@NotNull final int... numbers) {
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        this(numbers, false);
    }
    
    @NotNull
    public final JvmMetadataVersion lastSupportedVersionWithThisLanguageVersion(final boolean isStrictSemantics) {
        final JvmMetadataVersion forwardCompatibility = isStrictSemantics ? JvmMetadataVersion.INSTANCE : JvmMetadataVersion.INSTANCE_NEXT;
        return forwardCompatibility.newerThan(this) ? forwardCompatibility : this;
    }
    
    public final boolean isCompatible(@NotNull final JvmMetadataVersion metadataVersionFromLanguageVersion) {
        Intrinsics.checkNotNullParameter(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        if (this.getMajor() == 2 && this.getMinor() == 0 && JvmMetadataVersion.INSTANCE.getMajor() == 1 && JvmMetadataVersion.INSTANCE.getMinor() == 8) {
            return true;
        }
        final JvmMetadataVersion limitVersion = metadataVersionFromLanguageVersion.lastSupportedVersionWithThisLanguageVersion(this.isStrictSemantics);
        return this.isCompatibleInternal(limitVersion);
    }
    
    private final boolean isCompatibleInternal(final JvmMetadataVersion limitVersion) {
        return (this.getMajor() != 1 || this.getMinor() != 0) && this.getMajor() != 0 && !this.newerThan(limitVersion);
    }
    
    @NotNull
    public final JvmMetadataVersion next() {
        return (this.getMajor() == 1 && this.getMinor() == 9) ? new JvmMetadataVersion(new int[] { 2, 0, 0 }) : new JvmMetadataVersion(new int[] { this.getMajor(), this.getMinor() + 1, 0 });
    }
    
    private final boolean newerThan(final JvmMetadataVersion other) {
        return this.getMajor() > other.getMajor() || (this.getMajor() >= other.getMajor() && this.getMinor() > other.getMinor());
    }
    
    static {
        Companion = new Companion(null);
        INSTANCE = new JvmMetadataVersion(new int[] { 2, 0, 0 });
        INSTANCE_NEXT = JvmMetadataVersion.INSTANCE.next();
        INVALID_VERSION = new JvmMetadataVersion(new int[0]);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
