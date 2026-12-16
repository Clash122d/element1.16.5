// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp.configuration;

import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.paper.configuration.configurate.type.LegacyTitleConfiguration;
import org.bukkit.Sound;
import kotlin.collections.SetsKt;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000H
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0019
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010	\u001a\u00020
                                                   \u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J	\u0010!\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010"\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J	\u0010#\u001a\u00020\bH\u00c6\u0003J	\u0010$\u001a\u00020
                                                   H\u00c6\u0003J	\u0010%\u001a\u00020\fH\u00c6\u0003J	\u0010&\u001a\u00020\u000eH\u00c6\u0003J	\u0010'\u001a\u00020\u0010H\u00c6\u0003JU\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010	\u001a\u00020
                                                   2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u00c6\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010,\u001a\u00020\u0010H\u00d6\u0001J	\u0010-\u001a\u00020.H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010	\u001a\u00020
                                                   ¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001f\u0010 ¨\u0006/""" }, d2 = { "Lru/elementcraft/rtp/configuration/Configuration;", "", "messages", "Lru/elementcraft/rtp/configuration/Messages;", "blockBlacklist", "", "Lorg/bukkit/Material;", "sounds", "Lru/elementcraft/rtp/configuration/Sounds;", "titles", "Lru/elementcraft/rtp/configuration/Titles;", "particles", "Lru/elementcraft/rtp/configuration/Particles;", "rtps", "Lru/elementcraft/rtp/configuration/RTPs;", "triesPerTick", "", "<init>", "(Lru/elementcraft/rtp/configuration/Messages;Ljava/util/Set;Lru/elementcraft/rtp/configuration/Sounds;Lru/elementcraft/rtp/configuration/Titles;Lru/elementcraft/rtp/configuration/Particles;Lru/elementcraft/rtp/configuration/RTPs;I)V", "getMessages", "()Lru/elementcraft/rtp/configuration/Messages;", "getBlockBlacklist", "()Ljava/util/Set;", "getSounds", "()Lru/elementcraft/rtp/configuration/Sounds;", "getTitles", "()Lru/elementcraft/rtp/configuration/Titles;", "getParticles", "()Lru/elementcraft/rtp/configuration/Particles;", "getRtps", "()Lru/elementcraft/rtp/configuration/RTPs;", "getTriesPerTick", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "element-rtp" })
public final class Configuration
{
    @NotNull
    private final Messages messages;
    @NotNull
    private final Set<Material> blockBlacklist;
    @NotNull
    private final Sounds sounds;
    @NotNull
    private final Titles titles;
    @NotNull
    private final Particles particles;
    @NotNull
    private final RTPs rtps;
    private final int triesPerTick;
    
    public Configuration(@NotNull final Messages messages, @NotNull final Set<? extends Material> blockBlacklist, @NotNull final Sounds sounds, @NotNull final Titles titles, @NotNull final Particles particles, @NotNull final RTPs rtps, final int triesPerTick) {
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)blockBlacklist, "blockBlacklist");
        Intrinsics.checkNotNullParameter((Object)sounds, "sounds");
        Intrinsics.checkNotNullParameter((Object)titles, "titles");
        Intrinsics.checkNotNullParameter((Object)particles, "particles");
        Intrinsics.checkNotNullParameter((Object)rtps, "rtps");
        this.messages = messages;
        this.blockBlacklist = (Set<Material>)blockBlacklist;
        this.sounds = sounds;
        this.titles = titles;
        this.particles = particles;
        this.rtps = rtps;
        this.triesPerTick = triesPerTick;
    }
    
    @NotNull
    public final Messages getMessages() {
        return this.messages;
    }
    
    @NotNull
    public final Set<Material> getBlockBlacklist() {
        return this.blockBlacklist;
    }
    
    @NotNull
    public final Sounds getSounds() {
        return this.sounds;
    }
    
    @NotNull
    public final Titles getTitles() {
        return this.titles;
    }
    
    @NotNull
    public final Particles getParticles() {
        return this.particles;
    }
    
    @NotNull
    public final RTPs getRtps() {
        return this.rtps;
    }
    
    public final int getTriesPerTick() {
        return this.triesPerTick;
    }
    
    @NotNull
    public final Messages component1() {
        return this.messages;
    }
    
    @NotNull
    public final Set<Material> component2() {
        return this.blockBlacklist;
    }
    
    @NotNull
    public final Sounds component3() {
        return this.sounds;
    }
    
    @NotNull
    public final Titles component4() {
        return this.titles;
    }
    
    @NotNull
    public final Particles component5() {
        return this.particles;
    }
    
    @NotNull
    public final RTPs component6() {
        return this.rtps;
    }
    
    public final int component7() {
        return this.triesPerTick;
    }
    
    @NotNull
    public final Configuration copy(@NotNull final Messages messages, @NotNull final Set<? extends Material> blockBlacklist, @NotNull final Sounds sounds, @NotNull final Titles titles, @NotNull final Particles particles, @NotNull final RTPs rtps, final int triesPerTick) {
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)blockBlacklist, "blockBlacklist");
        Intrinsics.checkNotNullParameter((Object)sounds, "sounds");
        Intrinsics.checkNotNullParameter((Object)titles, "titles");
        Intrinsics.checkNotNullParameter((Object)particles, "particles");
        Intrinsics.checkNotNullParameter((Object)rtps, "rtps");
        return new Configuration(messages, blockBlacklist, sounds, titles, particles, rtps, triesPerTick);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(messages=" + this.messages + ", blockBlacklist=" + this.blockBlacklist + ", sounds=" + this.sounds + ", titles=" + this.titles + ", particles=" + this.particles + ", rtps=" + this.rtps + ", triesPerTick=" + this.triesPerTick;
    }
    
    @Override
    public int hashCode() {
        int result = this.messages.hashCode();
        result = result * 31 + this.blockBlacklist.hashCode();
        result = result * 31 + this.sounds.hashCode();
        result = result * 31 + this.titles.hashCode();
        result = result * 31 + this.particles.hashCode();
        result = result * 31 + this.rtps.hashCode();
        result = result * 31 + Integer.hashCode(this.triesPerTick);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Configuration)) {
            return false;
        }
        final Configuration configuration = (Configuration)other;
        return Intrinsics.areEqual((Object)this.messages, (Object)configuration.messages) && Intrinsics.areEqual((Object)this.blockBlacklist, (Object)configuration.blockBlacklist) && Intrinsics.areEqual((Object)this.sounds, (Object)configuration.sounds) && Intrinsics.areEqual((Object)this.titles, (Object)configuration.titles) && Intrinsics.areEqual((Object)this.particles, (Object)configuration.particles) && Intrinsics.areEqual((Object)this.rtps, (Object)configuration.rtps) && this.triesPerTick == configuration.triesPerTick;
    }
    
    public Configuration() {
        this(null, null, null, null, null, null, 0, 127, null);
    }
}
