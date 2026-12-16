// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant.configuration;

import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.TextComponent;
import java.time.Duration;
import kotlin.collections.SetsKt;
import com.projectkorra.projectkorra.Element;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import kotlin.collections.MapsKt;
import kotlin.TuplesKt;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.item.ItemDataColor;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0010\f
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   \b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007¢\u0006\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/grant/configuration/DonateGiveGuiConfiguration;", "", "template", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "listFormat", "", "donates", "", "", "Lru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Ljava/lang/String;Ljava/util/Map;)V", "getTemplate", "()Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "getListFormat", "()Ljava/lang/String;", "getDonates", "()Ljava/util/Map;", "Donate", "element-grant" })
public final class DonateGiveGuiConfiguration
{
    @NotNull
    private final MenuTemplate template;
    @NotNull
    private final String listFormat;
    @NotNull
    private final Map<Character, Donate> donates;
    
    public DonateGiveGuiConfiguration(@NotNull final MenuTemplate template, @NotNull final String listFormat, @NotNull final Map<Character, Donate> donates) {
        Intrinsics.checkNotNullParameter((Object)template, "template");
        Intrinsics.checkNotNullParameter((Object)listFormat, "listFormat");
        Intrinsics.checkNotNullParameter((Object)donates, "donates");
        this.template = template;
        this.listFormat = listFormat;
        this.donates = donates;
    }
    
    @NotNull
    public final MenuTemplate getTemplate() {
        return this.template;
    }
    
    @NotNull
    public final String getListFormat() {
        return this.listFormat;
    }
    
    @NotNull
    public final Map<Character, Donate> getDonates() {
        return this.donates;
    }
    
    public DonateGiveGuiConfiguration() {
        this(null, null, null, 7, null);
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000:
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010"
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0013
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050	\u0012\u0006\u0010
                                                       \u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ	\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001a\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050	H\u00c6\u0003J	\u0010\u001c\u001a\u00020\u000bH\u00c6\u0003JA\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050	2\b\b\u0002\u0010
                                                       \u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010!\u001a\u00020"H\u00d6\u0001J	\u0010#\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050	¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010
                                                       \u001a\u00020\u000b¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$""" }, d2 = { "Lru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate;", "", "icon", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "group", "", "groupName", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "elements", "", "duration", "Ljava/time/Duration;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Ljava/lang/String;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/Set;Ljava/time/Duration;)V", "getIcon", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "getGroup", "()Ljava/lang/String;", "getGroupName", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getElements", "()Ljava/util/Set;", "getDuration", "()Ljava/time/Duration;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "element-grant" })
    public static final class Donate
    {
        @NotNull
        private final ItemConfiguration icon;
        @NotNull
        private final String group;
        @NotNull
        private final ComponentWrapper groupName;
        @NotNull
        private final Set<String> elements;
        @NotNull
        private final Duration duration;
        
        public Donate(@NotNull final ItemConfiguration icon, @NotNull final String group, @NotNull final ComponentWrapper groupName, @NotNull final Set<String> elements, @NotNull final Duration duration) {
            Intrinsics.checkNotNullParameter((Object)icon, "icon");
            Intrinsics.checkNotNullParameter((Object)group, "group");
            Intrinsics.checkNotNullParameter((Object)groupName, "groupName");
            Intrinsics.checkNotNullParameter((Object)elements, "elements");
            Intrinsics.checkNotNullParameter((Object)duration, "duration");
            this.icon = icon;
            this.group = group;
            this.groupName = groupName;
            this.elements = elements;
            this.duration = duration;
        }
        
        @NotNull
        public final ItemConfiguration getIcon() {
            return this.icon;
        }
        
        @NotNull
        public final String getGroup() {
            return this.group;
        }
        
        @NotNull
        public final ComponentWrapper getGroupName() {
            return this.groupName;
        }
        
        @NotNull
        public final Set<String> getElements() {
            return this.elements;
        }
        
        @NotNull
        public final Duration getDuration() {
            return this.duration;
        }
        
        @NotNull
        public final ItemConfiguration component1() {
            return this.icon;
        }
        
        @NotNull
        public final String component2() {
            return this.group;
        }
        
        @NotNull
        public final ComponentWrapper component3() {
            return this.groupName;
        }
        
        @NotNull
        public final Set<String> component4() {
            return this.elements;
        }
        
        @NotNull
        public final Duration component5() {
            return this.duration;
        }
        
        @NotNull
        public final Donate copy(@NotNull final ItemConfiguration icon, @NotNull final String group, @NotNull final ComponentWrapper groupName, @NotNull final Set<String> elements, @NotNull final Duration duration) {
            Intrinsics.checkNotNullParameter((Object)icon, "icon");
            Intrinsics.checkNotNullParameter((Object)group, "group");
            Intrinsics.checkNotNullParameter((Object)groupName, "groupName");
            Intrinsics.checkNotNullParameter((Object)elements, "elements");
            Intrinsics.checkNotNullParameter((Object)duration, "duration");
            return new Donate(icon, group, groupName, elements, duration);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Donate(icon=" + this.icon + ", group=" + this.group + ", groupName=" + this.groupName + ", elements=" + this.elements + ", duration=" + this.duration;
        }
        
        @Override
        public int hashCode() {
            int result = this.icon.hashCode();
            result = result * 31 + this.group.hashCode();
            result = result * 31 + this.groupName.hashCode();
            result = result * 31 + this.elements.hashCode();
            result = result * 31 + this.duration.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Donate)) {
                return false;
            }
            final Donate donate = (Donate)other;
            return Intrinsics.areEqual((Object)this.icon, (Object)donate.icon) && Intrinsics.areEqual((Object)this.group, (Object)donate.group) && Intrinsics.areEqual((Object)this.groupName, (Object)donate.groupName) && Intrinsics.areEqual((Object)this.elements, (Object)donate.elements) && Intrinsics.areEqual((Object)this.duration, (Object)donate.duration);
        }
    }
}
