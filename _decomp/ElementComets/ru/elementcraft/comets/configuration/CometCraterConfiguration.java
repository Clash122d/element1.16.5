// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000 
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0010
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010	J	\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001J	\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010¨\u0006\u001a""" }, d2 = { "Lru/elementcraft/comets/configuration/CometCraterConfiguration;", "", "schematic", "", "regenerationLength", "", "regenerationWidth", "regenerationHeight", "<init>", "(Ljava/lang/String;III)V", "getSchematic", "()Ljava/lang/String;", "getRegenerationLength", "()I", "getRegenerationWidth", "getRegenerationHeight", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "element-comets" })
public final class CometCraterConfiguration
{
    @NotNull
    private final String schematic;
    private final int regenerationLength;
    private final int regenerationWidth;
    private final int regenerationHeight;
    
    public CometCraterConfiguration(@NotNull final String schematic, final int regenerationLength, final int regenerationWidth, final int regenerationHeight) {
        Intrinsics.checkNotNullParameter((Object)schematic, "schematic");
        this.schematic = schematic;
        this.regenerationLength = regenerationLength;
        this.regenerationWidth = regenerationWidth;
        this.regenerationHeight = regenerationHeight;
    }
    
    @NotNull
    public final String getSchematic() {
        return this.schematic;
    }
    
    public final int getRegenerationLength() {
        return this.regenerationLength;
    }
    
    public final int getRegenerationWidth() {
        return this.regenerationWidth;
    }
    
    public final int getRegenerationHeight() {
        return this.regenerationHeight;
    }
    
    @NotNull
    public final String component1() {
        return this.schematic;
    }
    
    public final int component2() {
        return this.regenerationLength;
    }
    
    public final int component3() {
        return this.regenerationWidth;
    }
    
    public final int component4() {
        return this.regenerationHeight;
    }
    
    @NotNull
    public final CometCraterConfiguration copy(@NotNull final String schematic, final int regenerationLength, final int regenerationWidth, final int regenerationHeight) {
        Intrinsics.checkNotNullParameter((Object)schematic, "schematic");
        return new CometCraterConfiguration(schematic, regenerationLength, regenerationWidth, regenerationHeight);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "CometCraterConfiguration(schematic=" + this.schematic + ", regenerationLength=" + this.regenerationLength + ", regenerationWidth=" + this.regenerationWidth + ", regenerationHeight=" + this.regenerationHeight;
    }
    
    @Override
    public int hashCode() {
        int result = this.schematic.hashCode();
        result = result * 31 + Integer.hashCode(this.regenerationLength);
        result = result * 31 + Integer.hashCode(this.regenerationWidth);
        result = result * 31 + Integer.hashCode(this.regenerationHeight);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CometCraterConfiguration)) {
            return false;
        }
        final CometCraterConfiguration cometCraterConfiguration = (CometCraterConfiguration)other;
        return Intrinsics.areEqual((Object)this.schematic, (Object)cometCraterConfiguration.schematic) && this.regenerationLength == cometCraterConfiguration.regenerationLength && this.regenerationWidth == cometCraterConfiguration.regenerationWidth && this.regenerationHeight == cometCraterConfiguration.regenerationHeight;
    }
    
    public CometCraterConfiguration() {
        this(null, 0, 0, 0, 15, null);
    }
}
