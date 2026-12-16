// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration.configurate.type;

import net.kyori.adventure.util.Ticks;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.time.Duration;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000.
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0013
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001fB3\u0012
                                                   \b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012
                                                   \b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b	\u0010
                                                   J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u00c6\u0003J>\u0010\u0017\u001a\u00020\u00002
                                                   \b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032
                                                   \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052
                                                   \b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052
                                                   \b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J	\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006
                                                   
                                                   \u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 """ }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration;", "", "enabled", "", "title", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "subtitle", "times", "Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration$Times;", "<init>", "(Ljava/lang/Boolean;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration$Times;)V", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTitle", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getSubtitle", "getTimes", "()Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration$Times;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration$Times;)Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration;", "equals", "other", "hashCode", "", "toString", "", "Times", "paper" })
public final class LegacyTitleConfiguration
{
    @Nullable
    private final Boolean enabled;
    @Nullable
    private final ComponentWrapper title;
    @Nullable
    private final ComponentWrapper subtitle;
    @Nullable
    private final Times times;
    
    public LegacyTitleConfiguration(@Nullable final Boolean enabled, @Nullable final ComponentWrapper title, @Nullable final ComponentWrapper subtitle, @Nullable final Times times) {
        this.enabled = enabled;
        this.title = title;
        this.subtitle = subtitle;
        this.times = times;
    }
    
    @Nullable
    public final Boolean getEnabled() {
        return this.enabled;
    }
    
    @Nullable
    public final ComponentWrapper getTitle() {
        return this.title;
    }
    
    @Nullable
    public final ComponentWrapper getSubtitle() {
        return this.subtitle;
    }
    
    @Nullable
    public final Times getTimes() {
        return this.times;
    }
    
    @Nullable
    public final Boolean component1() {
        return this.enabled;
    }
    
    @Nullable
    public final ComponentWrapper component2() {
        return this.title;
    }
    
    @Nullable
    public final ComponentWrapper component3() {
        return this.subtitle;
    }
    
    @Nullable
    public final Times component4() {
        return this.times;
    }
    
    @NotNull
    public final LegacyTitleConfiguration copy(@Nullable final Boolean enabled, @Nullable final ComponentWrapper title, @Nullable final ComponentWrapper subtitle, @Nullable final Times times) {
        return new LegacyTitleConfiguration(enabled, title, subtitle, times);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "LegacyTitleConfiguration(enabled=" + this.enabled + ", title=" + this.title + ", subtitle=" + this.subtitle + ", times=" + this.times;
    }
    
    @Override
    public int hashCode() {
        int result = (this.enabled == null) ? 0 : this.enabled.hashCode();
        result = result * 31 + ((this.title == null) ? 0 : this.title.hashCode());
        result = result * 31 + ((this.subtitle == null) ? 0 : this.subtitle.hashCode());
        result = result * 31 + ((this.times == null) ? 0 : this.times.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegacyTitleConfiguration)) {
            return false;
        }
        final LegacyTitleConfiguration legacyTitleConfiguration = (LegacyTitleConfiguration)other;
        return Intrinsics.areEqual(this.enabled, legacyTitleConfiguration.enabled) && Intrinsics.areEqual(this.title, legacyTitleConfiguration.title) && Intrinsics.areEqual(this.subtitle, legacyTitleConfiguration.subtitle) && Intrinsics.areEqual(this.times, legacyTitleConfiguration.times);
    }
    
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
                                                       \u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012
                                                       \b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012
                                                       \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012
                                                       \b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u000f\u001a\u00020\u00002
                                                       \b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032
                                                       \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032
                                                       \b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\b\u0010	R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010	R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010	¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration$Times;", "", "fadeIn", "Ljava/time/Duration;", "stay", "fadeOut", "<init>", "(Ljava/time/Duration;Ljava/time/Duration;Ljava/time/Duration;)V", "getFadeIn", "()Ljava/time/Duration;", "getStay", "getFadeOut", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "paper" })
    public static final class Times
    {
        @Nullable
        private final Duration fadeIn;
        @Nullable
        private final Duration stay;
        @Nullable
        private final Duration fadeOut;
        
        public Times(@Nullable final Duration fadeIn, @Nullable final Duration stay, @Nullable final Duration fadeOut) {
            this.fadeIn = fadeIn;
            this.stay = stay;
            this.fadeOut = fadeOut;
        }
        
        @Nullable
        public final Duration getFadeIn() {
            return this.fadeIn;
        }
        
        @Nullable
        public final Duration getStay() {
            return this.stay;
        }
        
        @Nullable
        public final Duration getFadeOut() {
            return this.fadeOut;
        }
        
        @Nullable
        public final Duration component1() {
            return this.fadeIn;
        }
        
        @Nullable
        public final Duration component2() {
            return this.stay;
        }
        
        @Nullable
        public final Duration component3() {
            return this.fadeOut;
        }
        
        @NotNull
        public final Times copy(@Nullable final Duration fadeIn, @Nullable final Duration stay, @Nullable final Duration fadeOut) {
            return new Times(fadeIn, stay, fadeOut);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Times(fadeIn=" + this.fadeIn + ", stay=" + this.stay + ", fadeOut=" + this.fadeOut;
        }
        
        @Override
        public int hashCode() {
            int result = (this.fadeIn == null) ? 0 : this.fadeIn.hashCode();
            result = result * 31 + ((this.stay == null) ? 0 : this.stay.hashCode());
            result = result * 31 + ((this.fadeOut == null) ? 0 : this.fadeOut.hashCode());
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Times)) {
                return false;
            }
            final Times times = (Times)other;
            return Intrinsics.areEqual(this.fadeIn, times.fadeIn) && Intrinsics.areEqual(this.stay, times.stay) && Intrinsics.areEqual(this.fadeOut, times.fadeOut);
        }
        
        public Times() {
            this(null, null, null, 7, null);
        }
    }
}
