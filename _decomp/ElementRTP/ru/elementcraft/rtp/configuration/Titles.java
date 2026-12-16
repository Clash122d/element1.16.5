// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp.configuration;

import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.TextComponent;
import java.time.Duration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.LegacyTitleConfiguration;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\r
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J	\u0010\f\u001a\u00020\u0003H\u00c6\u0003J	\u0010\r\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010	R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010	¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/rtp/configuration/Titles;", "", "before", "Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration;", "after", "error", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration;)V", "getBefore", "()Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration;", "getAfter", "getError", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-rtp" })
public final class Titles
{
    @NotNull
    private final LegacyTitleConfiguration before;
    @NotNull
    private final LegacyTitleConfiguration after;
    @NotNull
    private final LegacyTitleConfiguration error;
    
    public Titles(@NotNull final LegacyTitleConfiguration before, @NotNull final LegacyTitleConfiguration after, @NotNull final LegacyTitleConfiguration error) {
        Intrinsics.checkNotNullParameter((Object)before, "before");
        Intrinsics.checkNotNullParameter((Object)after, "after");
        Intrinsics.checkNotNullParameter((Object)error, "error");
        this.before = before;
        this.after = after;
        this.error = error;
    }
    
    @NotNull
    public final LegacyTitleConfiguration getBefore() {
        return this.before;
    }
    
    @NotNull
    public final LegacyTitleConfiguration getAfter() {
        return this.after;
    }
    
    @NotNull
    public final LegacyTitleConfiguration getError() {
        return this.error;
    }
    
    @NotNull
    public final LegacyTitleConfiguration component1() {
        return this.before;
    }
    
    @NotNull
    public final LegacyTitleConfiguration component2() {
        return this.after;
    }
    
    @NotNull
    public final LegacyTitleConfiguration component3() {
        return this.error;
    }
    
    @NotNull
    public final Titles copy(@NotNull final LegacyTitleConfiguration before, @NotNull final LegacyTitleConfiguration after, @NotNull final LegacyTitleConfiguration error) {
        Intrinsics.checkNotNullParameter((Object)before, "before");
        Intrinsics.checkNotNullParameter((Object)after, "after");
        Intrinsics.checkNotNullParameter((Object)error, "error");
        return new Titles(before, after, error);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Titles(before=" + this.before + ", after=" + this.after + ", error=" + this.error;
    }
    
    @Override
    public int hashCode() {
        int result = this.before.hashCode();
        result = result * 31 + this.after.hashCode();
        result = result * 31 + this.error.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Titles)) {
            return false;
        }
        final Titles titles = (Titles)other;
        return Intrinsics.areEqual((Object)this.before, (Object)titles.before) && Intrinsics.areEqual((Object)this.after, (Object)titles.after) && Intrinsics.areEqual((Object)this.error, (Object)titles.error);
    }
    
    public Titles() {
        this(null, null, null, 7, null);
    }
}
