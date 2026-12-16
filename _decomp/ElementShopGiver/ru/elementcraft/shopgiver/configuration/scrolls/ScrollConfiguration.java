// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.configuration.scrolls;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import kotlin.collections.MapsKt;
import kotlin.Pair;
import org.bukkit.enchantments.Enchantment;
import kotlin.collections.SetsKt;
import org.bukkit.inventory.ItemFlag;
import kotlin.collections.CollectionsKt;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u0006
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b=
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u00c5\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010	\u001a\u00020
                                                   \u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ	\u00104\u001a\u00020\u0003H\u00c6\u0003J	\u00105\u001a\u00020\u0005H\u00c6\u0003J	\u00106\u001a\u00020\u0003H\u00c6\u0003J	\u00107\u001a\u00020\u0003H\u00c6\u0003J	\u00108\u001a\u00020\u0003H\u00c6\u0003J	\u00109\u001a\u00020
                                                   H\u00c6\u0003J	\u0010:\u001a\u00020\fH\u00c6\u0003J	\u0010;\u001a\u00020\u000eH\u00c6\u0003J	\u0010<\u001a\u00020\u000eH\u00c6\u0003J	\u0010=\u001a\u00020\u000eH\u00c6\u0003J	\u0010>\u001a\u00020\u000eH\u00c6\u0003J	\u0010?\u001a\u00020\u000eH\u00c6\u0003J	\u0010@\u001a\u00020\u000eH\u00c6\u0003J	\u0010A\u001a\u00020\u000eH\u00c6\u0003J	\u0010B\u001a\u00020\u000eH\u00c6\u0003J	\u0010C\u001a\u00020\u000eH\u00c6\u0003J	\u0010D\u001a\u00020\u000eH\u00c6\u0003J	\u0010E\u001a\u00020\u000eH\u00c6\u0003J	\u0010F\u001a\u00020\u000eH\u00c6\u0003J\u00c7\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010	\u001a\u00020
                                                   2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0019\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010H\u001a\u00020\f2\b\u0010I\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010J\u001a\u00020\u0005H\u00d6\u0001J	\u0010K\u001a\u00020LH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b"\u0010\u001dR\u0011\u0010	\u001a\u00020
                                                   ¢\u0006\b
                                                   \u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b
                                                   \u0000\u001a\u0004\b%\u0010&R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b)\u0010(R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b*\u0010(R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b+\u0010(R\u0011\u0010\u0012\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b,\u0010(R\u0011\u0010\u0013\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b-\u0010(R\u0011\u0010\u0014\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b.\u0010(R\u0011\u0010\u0015\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b/\u0010(R\u0011\u0010\u0016\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b0\u0010(R\u0011\u0010\u0017\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b1\u0010(R\u0011\u0010\u0018\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b2\u0010(R\u0011\u0010\u0019\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b3\u0010(¨\u0006M""" }, d2 = { "Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfiguration;", "", "concurrentCooldownMessage", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "maxConcurrentCooldowns", "", "suyukiApplyMessage", "bumiApplyMessage", "spiritSovolikiApplyMessage", "tailiModifier", "", "saveOnDeath", "", "korra", "Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;", "azula", "roku", "appa", "suyuki", "taili", "gau", "spiritSovoliki", "bumi", "aang", "crystalPrison", "bendEnchant", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;DZLru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;)V", "getConcurrentCooldownMessage", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getMaxConcurrentCooldowns", "()I", "getSuyukiApplyMessage", "getBumiApplyMessage", "getSpiritSovolikiApplyMessage", "getTailiModifier", "()D", "getSaveOnDeath", "()Z", "getKorra", "()Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;", "getAzula", "getRoku", "getAppa", "getSuyuki", "getTaili", "getGau", "getSpiritSovoliki", "getBumi", "getAang", "getCrystalPrison", "getBendEnchant", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "other", "hashCode", "toString", "", "element-shop-giver" })
public final class ScrollConfiguration
{
    @NotNull
    private final ComponentWrapper concurrentCooldownMessage;
    private final int maxConcurrentCooldowns;
    @NotNull
    private final ComponentWrapper suyukiApplyMessage;
    @NotNull
    private final ComponentWrapper bumiApplyMessage;
    @NotNull
    private final ComponentWrapper spiritSovolikiApplyMessage;
    private final double tailiModifier;
    private final boolean saveOnDeath;
    @NotNull
    private final ScrollConfig korra;
    @NotNull
    private final ScrollConfig azula;
    @NotNull
    private final ScrollConfig roku;
    @NotNull
    private final ScrollConfig appa;
    @NotNull
    private final ScrollConfig suyuki;
    @NotNull
    private final ScrollConfig taili;
    @NotNull
    private final ScrollConfig gau;
    @NotNull
    private final ScrollConfig spiritSovoliki;
    @NotNull
    private final ScrollConfig bumi;
    @NotNull
    private final ScrollConfig aang;
    @NotNull
    private final ScrollConfig crystalPrison;
    @NotNull
    private final ScrollConfig bendEnchant;
    
    public ScrollConfiguration(@NotNull final ComponentWrapper concurrentCooldownMessage, final int maxConcurrentCooldowns, @NotNull final ComponentWrapper suyukiApplyMessage, @NotNull final ComponentWrapper bumiApplyMessage, @NotNull final ComponentWrapper spiritSovolikiApplyMessage, final double tailiModifier, final boolean saveOnDeath, @NotNull final ScrollConfig korra, @NotNull final ScrollConfig azula, @NotNull final ScrollConfig roku, @NotNull final ScrollConfig appa, @NotNull final ScrollConfig suyuki, @NotNull final ScrollConfig taili, @NotNull final ScrollConfig gau, @NotNull final ScrollConfig spiritSovoliki, @NotNull final ScrollConfig bumi, @NotNull final ScrollConfig aang, @NotNull final ScrollConfig crystalPrison, @NotNull final ScrollConfig bendEnchant) {
        Intrinsics.checkNotNullParameter((Object)concurrentCooldownMessage, "concurrentCooldownMessage");
        Intrinsics.checkNotNullParameter((Object)suyukiApplyMessage, "suyukiApplyMessage");
        Intrinsics.checkNotNullParameter((Object)bumiApplyMessage, "bumiApplyMessage");
        Intrinsics.checkNotNullParameter((Object)spiritSovolikiApplyMessage, "spiritSovolikiApplyMessage");
        Intrinsics.checkNotNullParameter((Object)korra, "korra");
        Intrinsics.checkNotNullParameter((Object)azula, "azula");
        Intrinsics.checkNotNullParameter((Object)roku, "roku");
        Intrinsics.checkNotNullParameter((Object)appa, "appa");
        Intrinsics.checkNotNullParameter((Object)suyuki, "suyuki");
        Intrinsics.checkNotNullParameter((Object)taili, "taili");
        Intrinsics.checkNotNullParameter((Object)gau, "gau");
        Intrinsics.checkNotNullParameter((Object)spiritSovoliki, "spiritSovoliki");
        Intrinsics.checkNotNullParameter((Object)bumi, "bumi");
        Intrinsics.checkNotNullParameter((Object)aang, "aang");
        Intrinsics.checkNotNullParameter((Object)crystalPrison, "crystalPrison");
        Intrinsics.checkNotNullParameter((Object)bendEnchant, "bendEnchant");
        this.concurrentCooldownMessage = concurrentCooldownMessage;
        this.maxConcurrentCooldowns = maxConcurrentCooldowns;
        this.suyukiApplyMessage = suyukiApplyMessage;
        this.bumiApplyMessage = bumiApplyMessage;
        this.spiritSovolikiApplyMessage = spiritSovolikiApplyMessage;
        this.tailiModifier = tailiModifier;
        this.saveOnDeath = saveOnDeath;
        this.korra = korra;
        this.azula = azula;
        this.roku = roku;
        this.appa = appa;
        this.suyuki = suyuki;
        this.taili = taili;
        this.gau = gau;
        this.spiritSovoliki = spiritSovoliki;
        this.bumi = bumi;
        this.aang = aang;
        this.crystalPrison = crystalPrison;
        this.bendEnchant = bendEnchant;
    }
    
    @NotNull
    public final ComponentWrapper getConcurrentCooldownMessage() {
        return this.concurrentCooldownMessage;
    }
    
    public final int getMaxConcurrentCooldowns() {
        return this.maxConcurrentCooldowns;
    }
    
    @NotNull
    public final ComponentWrapper getSuyukiApplyMessage() {
        return this.suyukiApplyMessage;
    }
    
    @NotNull
    public final ComponentWrapper getBumiApplyMessage() {
        return this.bumiApplyMessage;
    }
    
    @NotNull
    public final ComponentWrapper getSpiritSovolikiApplyMessage() {
        return this.spiritSovolikiApplyMessage;
    }
    
    public final double getTailiModifier() {
        return this.tailiModifier;
    }
    
    public final boolean getSaveOnDeath() {
        return this.saveOnDeath;
    }
    
    @NotNull
    public final ScrollConfig getKorra() {
        return this.korra;
    }
    
    @NotNull
    public final ScrollConfig getAzula() {
        return this.azula;
    }
    
    @NotNull
    public final ScrollConfig getRoku() {
        return this.roku;
    }
    
    @NotNull
    public final ScrollConfig getAppa() {
        return this.appa;
    }
    
    @NotNull
    public final ScrollConfig getSuyuki() {
        return this.suyuki;
    }
    
    @NotNull
    public final ScrollConfig getTaili() {
        return this.taili;
    }
    
    @NotNull
    public final ScrollConfig getGau() {
        return this.gau;
    }
    
    @NotNull
    public final ScrollConfig getSpiritSovoliki() {
        return this.spiritSovoliki;
    }
    
    @NotNull
    public final ScrollConfig getBumi() {
        return this.bumi;
    }
    
    @NotNull
    public final ScrollConfig getAang() {
        return this.aang;
    }
    
    @NotNull
    public final ScrollConfig getCrystalPrison() {
        return this.crystalPrison;
    }
    
    @NotNull
    public final ScrollConfig getBendEnchant() {
        return this.bendEnchant;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.concurrentCooldownMessage;
    }
    
    public final int component2() {
        return this.maxConcurrentCooldowns;
    }
    
    @NotNull
    public final ComponentWrapper component3() {
        return this.suyukiApplyMessage;
    }
    
    @NotNull
    public final ComponentWrapper component4() {
        return this.bumiApplyMessage;
    }
    
    @NotNull
    public final ComponentWrapper component5() {
        return this.spiritSovolikiApplyMessage;
    }
    
    public final double component6() {
        return this.tailiModifier;
    }
    
    public final boolean component7() {
        return this.saveOnDeath;
    }
    
    @NotNull
    public final ScrollConfig component8() {
        return this.korra;
    }
    
    @NotNull
    public final ScrollConfig component9() {
        return this.azula;
    }
    
    @NotNull
    public final ScrollConfig component10() {
        return this.roku;
    }
    
    @NotNull
    public final ScrollConfig component11() {
        return this.appa;
    }
    
    @NotNull
    public final ScrollConfig component12() {
        return this.suyuki;
    }
    
    @NotNull
    public final ScrollConfig component13() {
        return this.taili;
    }
    
    @NotNull
    public final ScrollConfig component14() {
        return this.gau;
    }
    
    @NotNull
    public final ScrollConfig component15() {
        return this.spiritSovoliki;
    }
    
    @NotNull
    public final ScrollConfig component16() {
        return this.bumi;
    }
    
    @NotNull
    public final ScrollConfig component17() {
        return this.aang;
    }
    
    @NotNull
    public final ScrollConfig component18() {
        return this.crystalPrison;
    }
    
    @NotNull
    public final ScrollConfig component19() {
        return this.bendEnchant;
    }
    
    @NotNull
    public final ScrollConfiguration copy(@NotNull final ComponentWrapper concurrentCooldownMessage, final int maxConcurrentCooldowns, @NotNull final ComponentWrapper suyukiApplyMessage, @NotNull final ComponentWrapper bumiApplyMessage, @NotNull final ComponentWrapper spiritSovolikiApplyMessage, final double tailiModifier, final boolean saveOnDeath, @NotNull final ScrollConfig korra, @NotNull final ScrollConfig azula, @NotNull final ScrollConfig roku, @NotNull final ScrollConfig appa, @NotNull final ScrollConfig suyuki, @NotNull final ScrollConfig taili, @NotNull final ScrollConfig gau, @NotNull final ScrollConfig spiritSovoliki, @NotNull final ScrollConfig bumi, @NotNull final ScrollConfig aang, @NotNull final ScrollConfig crystalPrison, @NotNull final ScrollConfig bendEnchant) {
        Intrinsics.checkNotNullParameter((Object)concurrentCooldownMessage, "concurrentCooldownMessage");
        Intrinsics.checkNotNullParameter((Object)suyukiApplyMessage, "suyukiApplyMessage");
        Intrinsics.checkNotNullParameter((Object)bumiApplyMessage, "bumiApplyMessage");
        Intrinsics.checkNotNullParameter((Object)spiritSovolikiApplyMessage, "spiritSovolikiApplyMessage");
        Intrinsics.checkNotNullParameter((Object)korra, "korra");
        Intrinsics.checkNotNullParameter((Object)azula, "azula");
        Intrinsics.checkNotNullParameter((Object)roku, "roku");
        Intrinsics.checkNotNullParameter((Object)appa, "appa");
        Intrinsics.checkNotNullParameter((Object)suyuki, "suyuki");
        Intrinsics.checkNotNullParameter((Object)taili, "taili");
        Intrinsics.checkNotNullParameter((Object)gau, "gau");
        Intrinsics.checkNotNullParameter((Object)spiritSovoliki, "spiritSovoliki");
        Intrinsics.checkNotNullParameter((Object)bumi, "bumi");
        Intrinsics.checkNotNullParameter((Object)aang, "aang");
        Intrinsics.checkNotNullParameter((Object)crystalPrison, "crystalPrison");
        Intrinsics.checkNotNullParameter((Object)bendEnchant, "bendEnchant");
        return new ScrollConfiguration(concurrentCooldownMessage, maxConcurrentCooldowns, suyukiApplyMessage, bumiApplyMessage, spiritSovolikiApplyMessage, tailiModifier, saveOnDeath, korra, azula, roku, appa, suyuki, taili, gau, spiritSovoliki, bumi, aang, crystalPrison, bendEnchant);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ScrollConfiguration(concurrentCooldownMessage=" + this.concurrentCooldownMessage + ", maxConcurrentCooldowns=" + this.maxConcurrentCooldowns + ", suyukiApplyMessage=" + this.suyukiApplyMessage + ", bumiApplyMessage=" + this.bumiApplyMessage + ", spiritSovolikiApplyMessage=" + this.spiritSovolikiApplyMessage + ", tailiModifier=" + this.tailiModifier + ", saveOnDeath=" + this.saveOnDeath + ", korra=" + this.korra + ", azula=" + this.azula + ", roku=" + this.roku + ", appa=" + this.appa + ", suyuki=" + this.suyuki + ", taili=" + this.taili + ", gau=" + this.gau + ", spiritSovoliki=" + this.spiritSovoliki + ", bumi=" + this.bumi + ", aang=" + this.aang + ", crystalPrison=" + this.crystalPrison + ", bendEnchant=" + this.bendEnchant;
    }
    
    @Override
    public int hashCode() {
        int result = this.concurrentCooldownMessage.hashCode();
        result = result * 31 + Integer.hashCode(this.maxConcurrentCooldowns);
        result = result * 31 + this.suyukiApplyMessage.hashCode();
        result = result * 31 + this.bumiApplyMessage.hashCode();
        result = result * 31 + this.spiritSovolikiApplyMessage.hashCode();
        result = result * 31 + Double.hashCode(this.tailiModifier);
        result = result * 31 + Boolean.hashCode(this.saveOnDeath);
        result = result * 31 + this.korra.hashCode();
        result = result * 31 + this.azula.hashCode();
        result = result * 31 + this.roku.hashCode();
        result = result * 31 + this.appa.hashCode();
        result = result * 31 + this.suyuki.hashCode();
        result = result * 31 + this.taili.hashCode();
        result = result * 31 + this.gau.hashCode();
        result = result * 31 + this.spiritSovoliki.hashCode();
        result = result * 31 + this.bumi.hashCode();
        result = result * 31 + this.aang.hashCode();
        result = result * 31 + this.crystalPrison.hashCode();
        result = result * 31 + this.bendEnchant.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScrollConfiguration)) {
            return false;
        }
        final ScrollConfiguration scrollConfiguration = (ScrollConfiguration)other;
        return Intrinsics.areEqual((Object)this.concurrentCooldownMessage, (Object)scrollConfiguration.concurrentCooldownMessage) && this.maxConcurrentCooldowns == scrollConfiguration.maxConcurrentCooldowns && Intrinsics.areEqual((Object)this.suyukiApplyMessage, (Object)scrollConfiguration.suyukiApplyMessage) && Intrinsics.areEqual((Object)this.bumiApplyMessage, (Object)scrollConfiguration.bumiApplyMessage) && Intrinsics.areEqual((Object)this.spiritSovolikiApplyMessage, (Object)scrollConfiguration.spiritSovolikiApplyMessage) && Double.compare(this.tailiModifier, scrollConfiguration.tailiModifier) == 0 && this.saveOnDeath == scrollConfiguration.saveOnDeath && Intrinsics.areEqual((Object)this.korra, (Object)scrollConfiguration.korra) && Intrinsics.areEqual((Object)this.azula, (Object)scrollConfiguration.azula) && Intrinsics.areEqual((Object)this.roku, (Object)scrollConfiguration.roku) && Intrinsics.areEqual((Object)this.appa, (Object)scrollConfiguration.appa) && Intrinsics.areEqual((Object)this.suyuki, (Object)scrollConfiguration.suyuki) && Intrinsics.areEqual((Object)this.taili, (Object)scrollConfiguration.taili) && Intrinsics.areEqual((Object)this.gau, (Object)scrollConfiguration.gau) && Intrinsics.areEqual((Object)this.spiritSovoliki, (Object)scrollConfiguration.spiritSovoliki) && Intrinsics.areEqual((Object)this.bumi, (Object)scrollConfiguration.bumi) && Intrinsics.areEqual((Object)this.aang, (Object)scrollConfiguration.aang) && Intrinsics.areEqual((Object)this.crystalPrison, (Object)scrollConfiguration.crystalPrison) && Intrinsics.areEqual((Object)this.bendEnchant, (Object)scrollConfiguration.bendEnchant);
    }
    
    public ScrollConfiguration() {
        this(null, 0, null, null, null, 0.0, false, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
    }
}
