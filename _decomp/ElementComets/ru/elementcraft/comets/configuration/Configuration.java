// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.configuration;

import org.jetbrains.annotations.Nullable;
import java.util.LinkedHashMap;
import net.kyori.adventure.text.TextComponent;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.Material;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.Pair;
import ru.elementcraft.comets.comet.Comet;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import ru.elementcraft.commons.universal.util.IntRange;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import java.time.Duration;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000D
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u001e
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020
                                                   0	\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120	¢\u0006\u0004\b\u0013\u0010\u0014J	\u0010$\u001a\u00020\u0003H\u00c6\u0003J	\u0010%\u001a\u00020\u0005H\u00c6\u0003J	\u0010&\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020
                                                   0	H\u00c6\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020
                                                   0	H\u00c6\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020
                                                   0	H\u00c6\u0003J	\u0010*\u001a\u00020\u000eH\u00c6\u0003J	\u0010+\u001a\u00020\u0010H\u00c6\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120	H\u00c6\u0003J{\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020
                                                   0	2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120	H\u00c6\u0001J\u0013\u0010.\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u00100\u001a\u000201H\u00d6\u0001J	\u00102\u001a\u00020
                                                   H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020
                                                   0	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b
                                                   \u0000\u001a\u0004\b!\u0010"R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120	¢\u0006\b
                                                   \u0000\u001a\u0004\b#\u0010\u001c¨\u00063""" }, d2 = { "Lru/elementcraft/comets/configuration/Configuration;", "", "perfomance", "Lru/elementcraft/comets/configuration/PerformanceConfiguration;", "cometNotificationInterval", "Ljava/time/Duration;", "debug", "", "blockedAbilities", "", "", "blockedCommands", "damageDupeIgnoringAbilities", "messages", "Lru/elementcraft/comets/configuration/MessagesConfiguration;", "spawn", "Lru/elementcraft/comets/configuration/SpawnConfiguration;", "comets", "Lru/elementcraft/comets/configuration/CometConfiguration;", "<init>", "(Lru/elementcraft/comets/configuration/PerformanceConfiguration;Ljava/time/Duration;ZLjava/util/Set;Ljava/util/Set;Ljava/util/Set;Lru/elementcraft/comets/configuration/MessagesConfiguration;Lru/elementcraft/comets/configuration/SpawnConfiguration;Ljava/util/Set;)V", "getPerfomance", "()Lru/elementcraft/comets/configuration/PerformanceConfiguration;", "getCometNotificationInterval", "()Ljava/time/Duration;", "getDebug", "()Z", "getBlockedAbilities", "()Ljava/util/Set;", "getBlockedCommands", "getDamageDupeIgnoringAbilities", "getMessages", "()Lru/elementcraft/comets/configuration/MessagesConfiguration;", "getSpawn", "()Lru/elementcraft/comets/configuration/SpawnConfiguration;", "getComets", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "element-comets" })
public final class Configuration
{
    @NotNull
    private final PerformanceConfiguration perfomance;
    @NotNull
    private final Duration cometNotificationInterval;
    private final boolean debug;
    @NotNull
    private final Set<String> blockedAbilities;
    @NotNull
    private final Set<String> blockedCommands;
    @NotNull
    private final Set<String> damageDupeIgnoringAbilities;
    @NotNull
    private final MessagesConfiguration messages;
    @NotNull
    private final SpawnConfiguration spawn;
    @NotNull
    private final Set<CometConfiguration> comets;
    
    public Configuration(@NotNull final PerformanceConfiguration perfomance, @NotNull final Duration cometNotificationInterval, final boolean debug, @NotNull final Set<String> blockedAbilities, @NotNull final Set<String> blockedCommands, @NotNull final Set<String> damageDupeIgnoringAbilities, @NotNull final MessagesConfiguration messages, @NotNull final SpawnConfiguration spawn, @NotNull final Set<CometConfiguration> comets) {
        Intrinsics.checkNotNullParameter((Object)perfomance, "perfomance");
        Intrinsics.checkNotNullParameter((Object)cometNotificationInterval, "cometNotificationInterval");
        Intrinsics.checkNotNullParameter((Object)blockedAbilities, "blockedAbilities");
        Intrinsics.checkNotNullParameter((Object)blockedCommands, "blockedCommands");
        Intrinsics.checkNotNullParameter((Object)damageDupeIgnoringAbilities, "damageDupeIgnoringAbilities");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)spawn, "spawn");
        Intrinsics.checkNotNullParameter((Object)comets, "comets");
        this.perfomance = perfomance;
        this.cometNotificationInterval = cometNotificationInterval;
        this.debug = debug;
        this.blockedAbilities = blockedAbilities;
        this.blockedCommands = blockedCommands;
        this.damageDupeIgnoringAbilities = damageDupeIgnoringAbilities;
        this.messages = messages;
        this.spawn = spawn;
        this.comets = comets;
    }
    
    @NotNull
    public final PerformanceConfiguration getPerfomance() {
        return this.perfomance;
    }
    
    @NotNull
    public final Duration getCometNotificationInterval() {
        return this.cometNotificationInterval;
    }
    
    public final boolean getDebug() {
        return this.debug;
    }
    
    @NotNull
    public final Set<String> getBlockedAbilities() {
        return this.blockedAbilities;
    }
    
    @NotNull
    public final Set<String> getBlockedCommands() {
        return this.blockedCommands;
    }
    
    @NotNull
    public final Set<String> getDamageDupeIgnoringAbilities() {
        return this.damageDupeIgnoringAbilities;
    }
    
    @NotNull
    public final MessagesConfiguration getMessages() {
        return this.messages;
    }
    
    @NotNull
    public final SpawnConfiguration getSpawn() {
        return this.spawn;
    }
    
    @NotNull
    public final Set<CometConfiguration> getComets() {
        return this.comets;
    }
    
    @NotNull
    public final PerformanceConfiguration component1() {
        return this.perfomance;
    }
    
    @NotNull
    public final Duration component2() {
        return this.cometNotificationInterval;
    }
    
    public final boolean component3() {
        return this.debug;
    }
    
    @NotNull
    public final Set<String> component4() {
        return this.blockedAbilities;
    }
    
    @NotNull
    public final Set<String> component5() {
        return this.blockedCommands;
    }
    
    @NotNull
    public final Set<String> component6() {
        return this.damageDupeIgnoringAbilities;
    }
    
    @NotNull
    public final MessagesConfiguration component7() {
        return this.messages;
    }
    
    @NotNull
    public final SpawnConfiguration component8() {
        return this.spawn;
    }
    
    @NotNull
    public final Set<CometConfiguration> component9() {
        return this.comets;
    }
    
    @NotNull
    public final Configuration copy(@NotNull final PerformanceConfiguration perfomance, @NotNull final Duration cometNotificationInterval, final boolean debug, @NotNull final Set<String> blockedAbilities, @NotNull final Set<String> blockedCommands, @NotNull final Set<String> damageDupeIgnoringAbilities, @NotNull final MessagesConfiguration messages, @NotNull final SpawnConfiguration spawn, @NotNull final Set<CometConfiguration> comets) {
        Intrinsics.checkNotNullParameter((Object)perfomance, "perfomance");
        Intrinsics.checkNotNullParameter((Object)cometNotificationInterval, "cometNotificationInterval");
        Intrinsics.checkNotNullParameter((Object)blockedAbilities, "blockedAbilities");
        Intrinsics.checkNotNullParameter((Object)blockedCommands, "blockedCommands");
        Intrinsics.checkNotNullParameter((Object)damageDupeIgnoringAbilities, "damageDupeIgnoringAbilities");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)spawn, "spawn");
        Intrinsics.checkNotNullParameter((Object)comets, "comets");
        return new Configuration(perfomance, cometNotificationInterval, debug, blockedAbilities, blockedCommands, damageDupeIgnoringAbilities, messages, spawn, comets);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(perfomance=" + this.perfomance + ", cometNotificationInterval=" + this.cometNotificationInterval + ", debug=" + this.debug + ", blockedAbilities=" + this.blockedAbilities + ", blockedCommands=" + this.blockedCommands + ", damageDupeIgnoringAbilities=" + this.damageDupeIgnoringAbilities + ", messages=" + this.messages + ", spawn=" + this.spawn + ", comets=" + this.comets;
    }
    
    @Override
    public int hashCode() {
        int result = this.perfomance.hashCode();
        result = result * 31 + this.cometNotificationInterval.hashCode();
        result = result * 31 + Boolean.hashCode(this.debug);
        result = result * 31 + this.blockedAbilities.hashCode();
        result = result * 31 + this.blockedCommands.hashCode();
        result = result * 31 + this.damageDupeIgnoringAbilities.hashCode();
        result = result * 31 + this.messages.hashCode();
        result = result * 31 + this.spawn.hashCode();
        result = result * 31 + this.comets.hashCode();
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
        return Intrinsics.areEqual((Object)this.perfomance, (Object)configuration.perfomance) && Intrinsics.areEqual((Object)this.cometNotificationInterval, (Object)configuration.cometNotificationInterval) && this.debug == configuration.debug && Intrinsics.areEqual((Object)this.blockedAbilities, (Object)configuration.blockedAbilities) && Intrinsics.areEqual((Object)this.blockedCommands, (Object)configuration.blockedCommands) && Intrinsics.areEqual((Object)this.damageDupeIgnoringAbilities, (Object)configuration.damageDupeIgnoringAbilities) && Intrinsics.areEqual((Object)this.messages, (Object)configuration.messages) && Intrinsics.areEqual((Object)this.spawn, (Object)configuration.spawn) && Intrinsics.areEqual((Object)this.comets, (Object)configuration.comets);
    }
    
    public Configuration() {
        this(null, null, false, null, null, null, null, null, null, 511, null);
    }
}
