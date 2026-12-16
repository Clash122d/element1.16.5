// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration.configurate.type;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import java.util.Arrays;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import net.kyori.adventure.bossbar.BossBar;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000P
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\u0007
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u000e
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0011
                                                   \u0002\u0018\u0002
                                                   \u0002\b	
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001-B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012
                                                   \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0010\b\u0002\u0010
                                                   \u001a
                                                   \u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u001e0\u001d"\u00020\u001e¢\u0006\u0002\u0010\u001fJ	\u0010 \u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003¢\u0006\u0002\u0010\u0012J	\u0010"\u001a\u00020\u0007H\u00c6\u0003J	\u0010#\u001a\u00020	H\u00c6\u0003J\u0011\u0010$\u001a
                                                   \u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u00c6\u0003JJ\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032
                                                   \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020	2\u0010\b\u0002\u0010
                                                   \u001a
                                                   \u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u00c6\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010*\u001a\u00020+H\u00d6\u0001J	\u0010,\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006
                                                   
                                                   \u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010
                                                   \u001a
                                                   \u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006.""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration;", "", "content", "", "progress", "", "color", "Lnet/kyori/adventure/bossbar/BossBar$Color;", "overlay", "Lnet/kyori/adventure/bossbar/BossBar$Overlay;", "flags", "", "Lnet/kyori/adventure/bossbar/BossBar$Flag;", "<init>", "(Ljava/lang/String;Ljava/lang/Float;Lnet/kyori/adventure/bossbar/BossBar$Color;Lnet/kyori/adventure/bossbar/BossBar$Overlay;Ljava/util/Set;)V", "getContent", "()Ljava/lang/String;", "getProgress", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getColor", "()Lnet/kyori/adventure/bossbar/BossBar$Color;", "getOverlay", "()Lnet/kyori/adventure/bossbar/BossBar$Overlay;", "getFlags", "()Ljava/util/Set;", "createBossBar", "Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration$BossBarReference;", "tagResolvers", "", "Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;", "([Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration$BossBarReference;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Float;Lnet/kyori/adventure/bossbar/BossBar$Color;Lnet/kyori/adventure/bossbar/BossBar$Overlay;Ljava/util/Set;)Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration;", "equals", "", "other", "hashCode", "", "toString", "BossBarReference", "paper" })
public final class BossBarConfiguration
{
    @NotNull
    private final String content;
    @Nullable
    private final Float progress;
    @NotNull
    private final BossBar.Color color;
    @NotNull
    private final BossBar.Overlay overlay;
    @Nullable
    private final Set<BossBar.Flag> flags;
    
    public BossBarConfiguration(@NotNull final String content, @Nullable final Float progress, @NotNull final BossBar.Color color, @NotNull final BossBar.Overlay overlay, @Nullable final Set<? extends BossBar.Flag> flags) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        this.content = content;
        this.progress = progress;
        this.color = color;
        this.overlay = overlay;
        this.flags = (Set<BossBar.Flag>)flags;
    }
    
    @NotNull
    public final String getContent() {
        return this.content;
    }
    
    @Nullable
    public final Float getProgress() {
        return this.progress;
    }
    
    @NotNull
    public final BossBar.Color getColor() {
        return this.color;
    }
    
    @NotNull
    public final BossBar.Overlay getOverlay() {
        return this.overlay;
    }
    
    @Nullable
    public final Set<BossBar.Flag> getFlags() {
        return this.flags;
    }
    
    @NotNull
    public final BossBarReference createBossBar(@NotNull final TagResolver... tagResolvers) {
        Intrinsics.checkNotNullParameter(tagResolvers, "tagResolvers");
        return new BossBarReference(this, tagResolvers);
    }
    
    @NotNull
    public final String component1() {
        return this.content;
    }
    
    @Nullable
    public final Float component2() {
        return this.progress;
    }
    
    @NotNull
    public final BossBar.Color component3() {
        return this.color;
    }
    
    @NotNull
    public final BossBar.Overlay component4() {
        return this.overlay;
    }
    
    @Nullable
    public final Set<BossBar.Flag> component5() {
        return this.flags;
    }
    
    @NotNull
    public final BossBarConfiguration copy(@NotNull final String content, @Nullable final Float progress, @NotNull final BossBar.Color color, @NotNull final BossBar.Overlay overlay, @Nullable final Set<? extends BossBar.Flag> flags) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        return new BossBarConfiguration(content, progress, color, overlay, flags);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "BossBarConfiguration(content=" + this.content + ", progress=" + this.progress + ", color=" + this.color + ", overlay=" + this.overlay + ", flags=" + this.flags;
    }
    
    @Override
    public int hashCode() {
        int result = this.content.hashCode();
        result = result * 31 + ((this.progress == null) ? 0 : this.progress.hashCode());
        result = result * 31 + this.color.hashCode();
        result = result * 31 + this.overlay.hashCode();
        result = result * 31 + ((this.flags == null) ? 0 : this.flags.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BossBarConfiguration)) {
            return false;
        }
        final BossBarConfiguration bossBarConfiguration = (BossBarConfiguration)other;
        return Intrinsics.areEqual(this.content, bossBarConfiguration.content) && Intrinsics.areEqual(this.progress, (Object)bossBarConfiguration.progress) && this.color == bossBarConfiguration.color && this.overlay == bossBarConfiguration.overlay && Intrinsics.areEqual(this.flags, bossBarConfiguration.flags);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00008
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u0011
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0004
                                                       \u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a
                                                       \u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0004\u001a
                                                       \u0012\u0006\b\u0001\u0012\u00020\u00060\u0005"\u00020\u0006¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b	\u0010
                                                       R\u0016\u0010\u000b\u001a\u00070\f¢\u0006\u0002\b\r¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration$BossBarReference;", "", "config", "Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration;", "tagResolvers", "", "Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)V", "getConfig", "()Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration;", "bar", "Lnet/kyori/adventure/bossbar/BossBar;", "Lorg/jetbrains/annotations/NotNull;", "getBar", "()Lnet/kyori/adventure/bossbar/BossBar;", "updateContent", "", "([Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)V", "updateProgressPercent", "current", "", "max", "paper" })
    public static final class BossBarReference
    {
        @NotNull
        private final BossBarConfiguration config;
        @NotNull
        private final BossBar bar;
        
        public BossBarReference(@NotNull final BossBarConfiguration config, @NotNull final TagResolver[] tagResolvers) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(tagResolvers, "tagResolvers");
            this.config = config;
            final Component miniMessage$default = ExtensionsKt.parseMiniMessage$default(this.config.getContent(), Arrays.copyOf(tagResolvers, tagResolvers.length), null, 2, null);
            final Float progress = this.config.getProgress();
            final float progress2 = (progress != null) ? progress : 0.0f;
            final BossBar.Color color = this.config.getColor();
            final BossBar.Overlay overlay = this.config.getOverlay();
            Set<BossBar.Flag> flags;
            if ((flags = this.config.getFlags()) == null) {
                flags = SetsKt__SetsKt.emptySet();
            }
            final BossBar bossBar = BossBar.bossBar(miniMessage$default, progress2, color, overlay, flags);
            Intrinsics.checkNotNullExpressionValue(bossBar, "bossBar(...)");
            this.bar = bossBar;
        }
        
        @NotNull
        public final BossBarConfiguration getConfig() {
            return this.config;
        }
        
        @NotNull
        public final BossBar getBar() {
            return this.bar;
        }
        
        public final void updateContent(@NotNull final TagResolver... tagResolvers) {
            Intrinsics.checkNotNullParameter(tagResolvers, "tagResolvers");
            this.bar.name(ExtensionsKt.parseMiniMessage$default(this.config.getContent(), Arrays.copyOf(tagResolvers, tagResolvers.length), null, 2, null));
        }
        
        public final void updateProgressPercent(@NotNull final Number current, @NotNull final Number max) {
            Intrinsics.checkNotNullParameter(current, "current");
            Intrinsics.checkNotNullParameter(max, "max");
            this.bar.progress(RangesKt___RangesKt.coerceIn(current.floatValue() / max.floatValue(), 0.0f, 1.0f));
        }
    }
}
