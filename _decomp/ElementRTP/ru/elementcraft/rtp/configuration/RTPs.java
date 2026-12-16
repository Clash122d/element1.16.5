// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import java.util.Set;
import java.time.Duration;
import kotlin.collections.SetsKt;
import ru.elementcraft.commons.universal.util.IntRange;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0011
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020	¢\u0006\u0004\b
                                                   \u0010\u000bJ	\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J	\u0010\u0018\u001a\u00020	H\u00c6\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020	H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J	\u0010\u001f\u001a\u00020 H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!""" }, d2 = { "Lru/elementcraft/rtp/configuration/RTPs;", "", "def", "Lru/elementcraft/rtp/configuration/DefaultRTP;", "portal", "far", "near", "Lru/elementcraft/rtp/configuration/NearRTP;", "world", "Lru/elementcraft/rtp/configuration/WorldRTP;", "<init>", "(Lru/elementcraft/rtp/configuration/DefaultRTP;Lru/elementcraft/rtp/configuration/DefaultRTP;Lru/elementcraft/rtp/configuration/DefaultRTP;Lru/elementcraft/rtp/configuration/NearRTP;Lru/elementcraft/rtp/configuration/WorldRTP;)V", "getDef", "()Lru/elementcraft/rtp/configuration/DefaultRTP;", "getPortal", "getFar", "getNear", "()Lru/elementcraft/rtp/configuration/NearRTP;", "getWorld", "()Lru/elementcraft/rtp/configuration/WorldRTP;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-rtp" })
public final class RTPs
{
    @NotNull
    private final DefaultRTP def;
    @NotNull
    private final DefaultRTP portal;
    @NotNull
    private final DefaultRTP far;
    @NotNull
    private final NearRTP near;
    @NotNull
    private final WorldRTP world;
    
    public RTPs(@NotNull final DefaultRTP def, @NotNull final DefaultRTP portal, @NotNull final DefaultRTP far, @NotNull final NearRTP near, @NotNull final WorldRTP world) {
        Intrinsics.checkNotNullParameter((Object)def, "def");
        Intrinsics.checkNotNullParameter((Object)portal, "portal");
        Intrinsics.checkNotNullParameter((Object)far, "far");
        Intrinsics.checkNotNullParameter((Object)near, "near");
        Intrinsics.checkNotNullParameter((Object)world, "world");
        this.def = def;
        this.portal = portal;
        this.far = far;
        this.near = near;
        this.world = world;
    }
    
    @NotNull
    public final DefaultRTP getDef() {
        return this.def;
    }
    
    @NotNull
    public final DefaultRTP getPortal() {
        return this.portal;
    }
    
    @NotNull
    public final DefaultRTP getFar() {
        return this.far;
    }
    
    @NotNull
    public final NearRTP getNear() {
        return this.near;
    }
    
    @NotNull
    public final WorldRTP getWorld() {
        return this.world;
    }
    
    @NotNull
    public final DefaultRTP component1() {
        return this.def;
    }
    
    @NotNull
    public final DefaultRTP component2() {
        return this.portal;
    }
    
    @NotNull
    public final DefaultRTP component3() {
        return this.far;
    }
    
    @NotNull
    public final NearRTP component4() {
        return this.near;
    }
    
    @NotNull
    public final WorldRTP component5() {
        return this.world;
    }
    
    @NotNull
    public final RTPs copy(@NotNull final DefaultRTP def, @NotNull final DefaultRTP portal, @NotNull final DefaultRTP far, @NotNull final NearRTP near, @NotNull final WorldRTP world) {
        Intrinsics.checkNotNullParameter((Object)def, "def");
        Intrinsics.checkNotNullParameter((Object)portal, "portal");
        Intrinsics.checkNotNullParameter((Object)far, "far");
        Intrinsics.checkNotNullParameter((Object)near, "near");
        Intrinsics.checkNotNullParameter((Object)world, "world");
        return new RTPs(def, portal, far, near, world);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "RTPs(def=" + this.def + ", portal=" + this.portal + ", far=" + this.far + ", near=" + this.near + ", world=" + this.world;
    }
    
    @Override
    public int hashCode() {
        int result = this.def.hashCode();
        result = result * 31 + this.portal.hashCode();
        result = result * 31 + this.far.hashCode();
        result = result * 31 + this.near.hashCode();
        result = result * 31 + this.world.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RTPs)) {
            return false;
        }
        final RTPs rtPs = (RTPs)other;
        return Intrinsics.areEqual((Object)this.def, (Object)rtPs.def) && Intrinsics.areEqual((Object)this.portal, (Object)rtPs.portal) && Intrinsics.areEqual((Object)this.far, (Object)rtPs.far) && Intrinsics.areEqual((Object)this.near, (Object)rtPs.near) && Intrinsics.areEqual((Object)this.world, (Object)rtPs.world);
    }
    
    public RTPs() {
        this(null, null, null, null, null, 31, null);
    }
}
