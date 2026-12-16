// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import kotlin.collections.SetsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import ru.elementcraft.commons.universal.util.IntRange;
import java.util.Map;
import java.util.List;
import ru.elementcraft.comets.comet.Comet;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000L
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0003
                                                   \u0002\u0010 
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u001d
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010	\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016J	\u0010'\u001a\u00020\u0003H\u00c6\u0003J	\u0010(\u001a\u00020\u0005H\u00c6\u0003J	\u0010)\u001a\u00020\u0007H\u00c6\u0003J	\u0010*\u001a\u00020\u0003H\u00c6\u0003J	\u0010+\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u00c6\u0003J\u0015\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u00c6\u0003J	\u0010.\u001a\u00020\u0011H\u00c6\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u00c6\u0003J{\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010	\u001a\u00020\u00032\u000e\b\u0002\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u00c6\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u00104\u001a\u00020\u0007H\u00d6\u0001J	\u00105\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010	\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001e\u0010\u0018R\u0017\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001f\u0010 R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\b
                                                   \u0000\u001a\u0004\b!\u0010"R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b
                                                   \u0000\u001a\u0004\b#\u0010$R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b
                                                   \u0000\u001a\u0004\b%\u0010&¨\u00066""" }, d2 = { "Lru/elementcraft/comets/configuration/CometConfiguration;", "", "name", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "element", "Lru/elementcraft/comets/comet/Comet$Element;", "health", "", "bossbarContents", "farBossbarContents", "hologramContents", "", "schematics", "", "Lru/elementcraft/commons/universal/util/IntRange;", "", "crater", "Lru/elementcraft/comets/configuration/CometCraterConfiguration;", "loot", "", "Lru/elementcraft/comets/configuration/LootConfiguration;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/comets/comet/Comet$Element;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Map;Lru/elementcraft/comets/configuration/CometCraterConfiguration;Ljava/util/Set;)V", "getName", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getElement", "()Lru/elementcraft/comets/comet/Comet$Element;", "getHealth", "()I", "getBossbarContents", "getFarBossbarContents", "getHologramContents", "()Ljava/util/List;", "getSchematics", "()Ljava/util/Map;", "getCrater", "()Lru/elementcraft/comets/configuration/CometCraterConfiguration;", "getLoot", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "element-comets" })
public final class CometConfiguration
{
    @NotNull
    private final ComponentWrapper name;
    @NotNull
    private final Comet.Element element;
    private final int health;
    @NotNull
    private final ComponentWrapper bossbarContents;
    @NotNull
    private final ComponentWrapper farBossbarContents;
    @NotNull
    private final List<ComponentWrapper> hologramContents;
    @NotNull
    private final Map<IntRange, String> schematics;
    @NotNull
    private final CometCraterConfiguration crater;
    @NotNull
    private final Set<LootConfiguration> loot;
    
    public CometConfiguration(@NotNull final ComponentWrapper name, @NotNull final Comet.Element element, final int health, @NotNull final ComponentWrapper bossbarContents, @NotNull final ComponentWrapper farBossbarContents, @NotNull final List<ComponentWrapper> hologramContents, @NotNull final Map<IntRange, String> schematics, @NotNull final CometCraterConfiguration crater, @NotNull final Set<LootConfiguration> loot) {
        Intrinsics.checkNotNullParameter((Object)name, "name");
        Intrinsics.checkNotNullParameter((Object)element, "element");
        Intrinsics.checkNotNullParameter((Object)bossbarContents, "bossbarContents");
        Intrinsics.checkNotNullParameter((Object)farBossbarContents, "farBossbarContents");
        Intrinsics.checkNotNullParameter((Object)hologramContents, "hologramContents");
        Intrinsics.checkNotNullParameter((Object)schematics, "schematics");
        Intrinsics.checkNotNullParameter((Object)crater, "crater");
        Intrinsics.checkNotNullParameter((Object)loot, "loot");
        this.name = name;
        this.element = element;
        this.health = health;
        this.bossbarContents = bossbarContents;
        this.farBossbarContents = farBossbarContents;
        this.hologramContents = hologramContents;
        this.schematics = schematics;
        this.crater = crater;
        this.loot = loot;
    }
    
    @NotNull
    public final ComponentWrapper getName() {
        return this.name;
    }
    
    @NotNull
    public final Comet.Element getElement() {
        return this.element;
    }
    
    public final int getHealth() {
        return this.health;
    }
    
    @NotNull
    public final ComponentWrapper getBossbarContents() {
        return this.bossbarContents;
    }
    
    @NotNull
    public final ComponentWrapper getFarBossbarContents() {
        return this.farBossbarContents;
    }
    
    @NotNull
    public final List<ComponentWrapper> getHologramContents() {
        return this.hologramContents;
    }
    
    @NotNull
    public final Map<IntRange, String> getSchematics() {
        return this.schematics;
    }
    
    @NotNull
    public final CometCraterConfiguration getCrater() {
        return this.crater;
    }
    
    @NotNull
    public final Set<LootConfiguration> getLoot() {
        return this.loot;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.name;
    }
    
    @NotNull
    public final Comet.Element component2() {
        return this.element;
    }
    
    public final int component3() {
        return this.health;
    }
    
    @NotNull
    public final ComponentWrapper component4() {
        return this.bossbarContents;
    }
    
    @NotNull
    public final ComponentWrapper component5() {
        return this.farBossbarContents;
    }
    
    @NotNull
    public final List<ComponentWrapper> component6() {
        return this.hologramContents;
    }
    
    @NotNull
    public final Map<IntRange, String> component7() {
        return this.schematics;
    }
    
    @NotNull
    public final CometCraterConfiguration component8() {
        return this.crater;
    }
    
    @NotNull
    public final Set<LootConfiguration> component9() {
        return this.loot;
    }
    
    @NotNull
    public final CometConfiguration copy(@NotNull final ComponentWrapper name, @NotNull final Comet.Element element, final int health, @NotNull final ComponentWrapper bossbarContents, @NotNull final ComponentWrapper farBossbarContents, @NotNull final List<ComponentWrapper> hologramContents, @NotNull final Map<IntRange, String> schematics, @NotNull final CometCraterConfiguration crater, @NotNull final Set<LootConfiguration> loot) {
        Intrinsics.checkNotNullParameter((Object)name, "name");
        Intrinsics.checkNotNullParameter((Object)element, "element");
        Intrinsics.checkNotNullParameter((Object)bossbarContents, "bossbarContents");
        Intrinsics.checkNotNullParameter((Object)farBossbarContents, "farBossbarContents");
        Intrinsics.checkNotNullParameter((Object)hologramContents, "hologramContents");
        Intrinsics.checkNotNullParameter((Object)schematics, "schematics");
        Intrinsics.checkNotNullParameter((Object)crater, "crater");
        Intrinsics.checkNotNullParameter((Object)loot, "loot");
        return new CometConfiguration(name, element, health, bossbarContents, farBossbarContents, hologramContents, schematics, crater, loot);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "CometConfiguration(name=" + this.name + ", element=" + this.element + ", health=" + this.health + ", bossbarContents=" + this.bossbarContents + ", farBossbarContents=" + this.farBossbarContents + ", hologramContents=" + this.hologramContents + ", schematics=" + this.schematics + ", crater=" + this.crater + ", loot=" + this.loot;
    }
    
    @Override
    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + this.element.hashCode();
        result = result * 31 + Integer.hashCode(this.health);
        result = result * 31 + this.bossbarContents.hashCode();
        result = result * 31 + this.farBossbarContents.hashCode();
        result = result * 31 + this.hologramContents.hashCode();
        result = result * 31 + this.schematics.hashCode();
        result = result * 31 + this.crater.hashCode();
        result = result * 31 + this.loot.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CometConfiguration)) {
            return false;
        }
        final CometConfiguration cometConfiguration = (CometConfiguration)other;
        return Intrinsics.areEqual((Object)this.name, (Object)cometConfiguration.name) && this.element == cometConfiguration.element && this.health == cometConfiguration.health && Intrinsics.areEqual((Object)this.bossbarContents, (Object)cometConfiguration.bossbarContents) && Intrinsics.areEqual((Object)this.farBossbarContents, (Object)cometConfiguration.farBossbarContents) && Intrinsics.areEqual((Object)this.hologramContents, (Object)cometConfiguration.hologramContents) && Intrinsics.areEqual((Object)this.schematics, (Object)cometConfiguration.schematics) && Intrinsics.areEqual((Object)this.crater, (Object)cometConfiguration.crater) && Intrinsics.areEqual((Object)this.loot, (Object)cometConfiguration.loot);
    }
}
