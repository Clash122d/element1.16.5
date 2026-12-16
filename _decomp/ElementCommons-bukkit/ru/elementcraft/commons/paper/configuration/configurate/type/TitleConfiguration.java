// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration.configurate.type;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import java.util.Arrays;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.util.Ticks;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.time.Duration;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000<
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\f
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0011
                                                   \u0002\u0018\u0002
                                                   \u0002\b\b
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b	\u0010
                                                   J\u001f\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00160\u0015"\u00020\u0016¢\u0006\u0002\u0010\u0017J	\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001a\u001a\u00020\u0006H\u00c6\u0003J	\u0010\u001b\u001a\u00020\u0006H\u00c6\u0003J	\u0010\u001c\u001a\u00020\u0006H\u00c6\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010!\u001a\u00020"H\u00d6\u0001J	\u0010#\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006$""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration;", "", "title", "", "subtitle", "durationFadeIn", "Ljava/time/Duration;", "durationStay", "durationFadeOut", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/Duration;Ljava/time/Duration;Ljava/time/Duration;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getDurationFadeIn", "()Ljava/time/Duration;", "getDurationStay", "getDurationFadeOut", "createTitle", "Lnet/kyori/adventure/title/Title;", "tagResolvers", "", "Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;", "([Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)Lnet/kyori/adventure/title/Title;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "paper" })
public final class TitleConfiguration
{
    @NotNull
    private final String title;
    @NotNull
    private final String subtitle;
    @NotNull
    private final Duration durationFadeIn;
    @NotNull
    private final Duration durationStay;
    @NotNull
    private final Duration durationFadeOut;
    
    public TitleConfiguration(@NotNull final String title, @NotNull final String subtitle, @NotNull final Duration durationFadeIn, @NotNull final Duration durationStay, @NotNull final Duration durationFadeOut) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(durationFadeIn, "durationFadeIn");
        Intrinsics.checkNotNullParameter(durationStay, "durationStay");
        Intrinsics.checkNotNullParameter(durationFadeOut, "durationFadeOut");
        this.title = title;
        this.subtitle = subtitle;
        this.durationFadeIn = durationFadeIn;
        this.durationStay = durationStay;
        this.durationFadeOut = durationFadeOut;
    }
    
    @NotNull
    public final String getTitle() {
        return this.title;
    }
    
    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }
    
    @NotNull
    public final Duration getDurationFadeIn() {
        return this.durationFadeIn;
    }
    
    @NotNull
    public final Duration getDurationStay() {
        return this.durationStay;
    }
    
    @NotNull
    public final Duration getDurationFadeOut() {
        return this.durationFadeOut;
    }
    
    @NotNull
    public final Title createTitle(@NotNull final TagResolver... tagResolvers) {
        Intrinsics.checkNotNullParameter(tagResolvers, "tagResolvers");
        final Title title = Title.title(ExtensionsKt.parseMiniMessage$default(this.title, Arrays.copyOf(tagResolvers, tagResolvers.length), null, 2, null), ExtensionsKt.parseMiniMessage$default(this.subtitle, Arrays.copyOf(tagResolvers, tagResolvers.length), null, 2, null), Title.Times.times(this.durationFadeIn, this.durationStay, this.durationFadeOut));
        Intrinsics.checkNotNullExpressionValue(title, "title(...)");
        return title;
    }
    
    @NotNull
    public final String component1() {
        return this.title;
    }
    
    @NotNull
    public final String component2() {
        return this.subtitle;
    }
    
    @NotNull
    public final Duration component3() {
        return this.durationFadeIn;
    }
    
    @NotNull
    public final Duration component4() {
        return this.durationStay;
    }
    
    @NotNull
    public final Duration component5() {
        return this.durationFadeOut;
    }
    
    @NotNull
    public final TitleConfiguration copy(@NotNull final String title, @NotNull final String subtitle, @NotNull final Duration durationFadeIn, @NotNull final Duration durationStay, @NotNull final Duration durationFadeOut) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(durationFadeIn, "durationFadeIn");
        Intrinsics.checkNotNullParameter(durationStay, "durationStay");
        Intrinsics.checkNotNullParameter(durationFadeOut, "durationFadeOut");
        return new TitleConfiguration(title, subtitle, durationFadeIn, durationStay, durationFadeOut);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "TitleConfiguration(title=" + this.title + ", subtitle=" + this.subtitle + ", durationFadeIn=" + this.durationFadeIn + ", durationStay=" + this.durationStay + ", durationFadeOut=" + this.durationFadeOut;
    }
    
    @Override
    public int hashCode() {
        int result = this.title.hashCode();
        result = result * 31 + this.subtitle.hashCode();
        result = result * 31 + this.durationFadeIn.hashCode();
        result = result * 31 + this.durationStay.hashCode();
        result = result * 31 + this.durationFadeOut.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitleConfiguration)) {
            return false;
        }
        final TitleConfiguration titleConfiguration = (TitleConfiguration)other;
        return Intrinsics.areEqual(this.title, titleConfiguration.title) && Intrinsics.areEqual(this.subtitle, titleConfiguration.subtitle) && Intrinsics.areEqual(this.durationFadeIn, titleConfiguration.durationFadeIn) && Intrinsics.areEqual(this.durationStay, titleConfiguration.durationStay) && Intrinsics.areEqual(this.durationFadeOut, titleConfiguration.durationFadeOut);
    }
}
