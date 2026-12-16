// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.configuration.totems;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000,
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0006
                                                   \u0002\b\u001f
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010	\u001a\u00020\u0005\u0012\u0006\u0010
                                                   \u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ	\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001f\u001a\u00020\u0005H\u00c6\u0003J	\u0010 \u001a\u00020\u0005H\u00c6\u0003J	\u0010!\u001a\u00020\u0005H\u00c6\u0003J	\u0010"\u001a\u00020\u0005H\u00c6\u0003Jc\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010	\u001a\u00020\u00052\b\b\u0002\u0010
                                                   \u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010'\u001a\u00020(H\u00d6\u0001J	\u0010)\u001a\u00020*H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010	\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010
                                                   \u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006+""" }, d2 = { "Lru/elementcraft/shopgiver/configuration/totems/TotemConfig;", "", "item", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "maxHearts", "", "movementSpeed", "attackSpeed", "armor", "abilityDamage", "ignoreArmorPercent", "damage", "abilityCooldown", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;DDDDDDDD)V", "getItem", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "getMaxHearts", "()D", "getMovementSpeed", "getAttackSpeed", "getArmor", "getAbilityDamage", "getIgnoreArmorPercent", "getDamage", "getAbilityCooldown", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-shop-giver" })
public final class TotemConfig
{
    @NotNull
    private final ItemConfiguration item;
    private final double maxHearts;
    private final double movementSpeed;
    private final double attackSpeed;
    private final double armor;
    private final double abilityDamage;
    private final double ignoreArmorPercent;
    private final double damage;
    private final double abilityCooldown;
    
    public TotemConfig(@NotNull final ItemConfiguration item, final double maxHearts, final double movementSpeed, final double attackSpeed, final double armor, final double abilityDamage, final double ignoreArmorPercent, final double damage, final double abilityCooldown) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        this.item = item;
        this.maxHearts = maxHearts;
        this.movementSpeed = movementSpeed;
        this.attackSpeed = attackSpeed;
        this.armor = armor;
        this.abilityDamage = abilityDamage;
        this.ignoreArmorPercent = ignoreArmorPercent;
        this.damage = damage;
        this.abilityCooldown = abilityCooldown;
    }
    
    @NotNull
    public final ItemConfiguration getItem() {
        return this.item;
    }
    
    public final double getMaxHearts() {
        return this.maxHearts;
    }
    
    public final double getMovementSpeed() {
        return this.movementSpeed;
    }
    
    public final double getAttackSpeed() {
        return this.attackSpeed;
    }
    
    public final double getArmor() {
        return this.armor;
    }
    
    public final double getAbilityDamage() {
        return this.abilityDamage;
    }
    
    public final double getIgnoreArmorPercent() {
        return this.ignoreArmorPercent;
    }
    
    public final double getDamage() {
        return this.damage;
    }
    
    public final double getAbilityCooldown() {
        return this.abilityCooldown;
    }
    
    @NotNull
    public final ItemConfiguration component1() {
        return this.item;
    }
    
    public final double component2() {
        return this.maxHearts;
    }
    
    public final double component3() {
        return this.movementSpeed;
    }
    
    public final double component4() {
        return this.attackSpeed;
    }
    
    public final double component5() {
        return this.armor;
    }
    
    public final double component6() {
        return this.abilityDamage;
    }
    
    public final double component7() {
        return this.ignoreArmorPercent;
    }
    
    public final double component8() {
        return this.damage;
    }
    
    public final double component9() {
        return this.abilityCooldown;
    }
    
    @NotNull
    public final TotemConfig copy(@NotNull final ItemConfiguration item, final double maxHearts, final double movementSpeed, final double attackSpeed, final double armor, final double abilityDamage, final double ignoreArmorPercent, final double damage, final double abilityCooldown) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        return new TotemConfig(item, maxHearts, movementSpeed, attackSpeed, armor, abilityDamage, ignoreArmorPercent, damage, abilityCooldown);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "TotemConfig(item=" + this.item + ", maxHearts=" + this.maxHearts + ", movementSpeed=" + this.movementSpeed + ", attackSpeed=" + this.attackSpeed + ", armor=" + this.armor + ", abilityDamage=" + this.abilityDamage + ", ignoreArmorPercent=" + this.ignoreArmorPercent + ", damage=" + this.damage + ", abilityCooldown=" + this.abilityCooldown;
    }
    
    @Override
    public int hashCode() {
        int result = this.item.hashCode();
        result = result * 31 + Double.hashCode(this.maxHearts);
        result = result * 31 + Double.hashCode(this.movementSpeed);
        result = result * 31 + Double.hashCode(this.attackSpeed);
        result = result * 31 + Double.hashCode(this.armor);
        result = result * 31 + Double.hashCode(this.abilityDamage);
        result = result * 31 + Double.hashCode(this.ignoreArmorPercent);
        result = result * 31 + Double.hashCode(this.damage);
        result = result * 31 + Double.hashCode(this.abilityCooldown);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TotemConfig)) {
            return false;
        }
        final TotemConfig totemConfig = (TotemConfig)other;
        return Intrinsics.areEqual((Object)this.item, (Object)totemConfig.item) && Double.compare(this.maxHearts, totemConfig.maxHearts) == 0 && Double.compare(this.movementSpeed, totemConfig.movementSpeed) == 0 && Double.compare(this.attackSpeed, totemConfig.attackSpeed) == 0 && Double.compare(this.armor, totemConfig.armor) == 0 && Double.compare(this.abilityDamage, totemConfig.abilityDamage) == 0 && Double.compare(this.ignoreArmorPercent, totemConfig.ignoreArmorPercent) == 0 && Double.compare(this.damage, totemConfig.damage) == 0 && Double.compare(this.abilityCooldown, totemConfig.abilityCooldown) == 0;
    }
}
