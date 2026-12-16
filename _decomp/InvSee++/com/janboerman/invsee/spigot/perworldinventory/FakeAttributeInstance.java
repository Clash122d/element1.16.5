// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.perworldinventory;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.Comparator;
import org.bukkit.attribute.AttributeModifier;
import java.util.Collection;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;

public class FakeAttributeInstance implements AttributeInstance
{
    private final Attribute attribute;
    private double baseValue;
    private final Collection<AttributeModifier> modifiers;
    
    public FakeAttributeInstance(final Attribute attribute) {
        this.modifiers = new TreeSet<AttributeModifier>(Comparator.comparing((Function<? super Object, ? extends Comparable>)AttributeModifier::getOperation).thenComparing((Function<? super Object, ? extends Comparable>)AttributeModifier::getUniqueId));
        this.attribute = attribute;
        this.baseValue = this.getDefaultValue();
    }
    
    @NotNull
    public Attribute getAttribute() {
        return this.attribute;
    }
    
    public double getBaseValue() {
        return this.baseValue;
    }
    
    public void setBaseValue(final double v) {
        this.baseValue = v;
    }
    
    @NotNull
    public Collection<AttributeModifier> getModifiers() {
        return this.modifiers;
    }
    
    public void addModifier(@NotNull final AttributeModifier attributeModifier) {
        this.modifiers.add(attributeModifier);
    }
    
    public void removeModifier(@NotNull final AttributeModifier attributeModifier) {
        this.modifiers.remove(attributeModifier);
    }
    
    public double getValue() {
        double x = this.getBaseValue();
        double y = -1.0;
        AttributeModifier.Operation lastOperation = null;
        for (final AttributeModifier modifier : this.getModifiers()) {
            final AttributeModifier.Operation operation = modifier.getOperation();
            if (lastOperation == AttributeModifier.Operation.ADD_NUMBER && operation == AttributeModifier.Operation.ADD_SCALAR) {
                y = x;
            }
            final double byAmount = modifier.getAmount();
            switch (operation) {
                case ADD_NUMBER: {
                    x += byAmount;
                    break;
                }
                case ADD_SCALAR: {
                    y += x * byAmount;
                    break;
                }
                case MULTIPLY_SCALAR_1: {
                    y *= 1.0 + byAmount;
                    break;
                }
            }
            lastOperation = operation;
        }
        switch (this.getAttribute()) {
            case GENERIC_ATTACK_KNOCKBACK: {
                y = between(0.0, y, 8.0);
            }
            case GENERIC_ARMOR: {
                y = between(0.0, y, 30.0);
                break;
            }
            case GENERIC_ARMOR_TOUGHNESS: {
                y = between(0.0, y, 20.0);
                break;
            }
            case GENERIC_ATTACK_DAMAGE: {
                y = between(0.0, y, 2048.0);
                break;
            }
            case GENERIC_ATTACK_SPEED: {
                y = between(0.0, y, 1024.0);
                break;
            }
            case GENERIC_FLYING_SPEED: {
                y = between(0.0, y, 1024.0);
                break;
            }
            case GENERIC_FOLLOW_RANGE: {
                y = between(0.0, y, 2048.0);
                break;
            }
            case GENERIC_KNOCKBACK_RESISTANCE: {
                y = between(0.0, y, 1.0);
                break;
            }
            case GENERIC_LUCK: {
                y = between(-1024.0, y, 1024.0);
                break;
            }
            case GENERIC_MAX_HEALTH: {
                y = between(0.0, y, 1024.0);
                break;
            }
            case GENERIC_MOVEMENT_SPEED: {
                y = between(0.0, y, 1024.0);
                break;
            }
            case HORSE_JUMP_STRENGTH: {
                y = between(0.0, y, 2.0);
                break;
            }
            case ZOMBIE_SPAWN_REINFORCEMENTS: {
                y = between(0.0, y, 1.0);
                break;
            }
            default: {
                y = between(Double.MIN_NORMAL, y, Double.MAX_VALUE);
                break;
            }
        }
        return y;
    }
    
    public double getDefaultValue() {
        switch (this.getAttribute()) {
            case GENERIC_MAX_HEALTH: {
                return 20.0;
            }
            case GENERIC_FOLLOW_RANGE: {
                return 32.0;
            }
            case GENERIC_KNOCKBACK_RESISTANCE: {
                return 0.0;
            }
            case GENERIC_MOVEMENT_SPEED: {
                return 0.7;
            }
            case GENERIC_ATTACK_DAMAGE: {
                return 1.0;
            }
            case GENERIC_ARMOR: {
                return 0.0;
            }
            case GENERIC_ARMOR_TOUGHNESS: {
                return 0.0;
            }
            case GENERIC_ATTACK_SPEED: {
                return 4.0;
            }
            case GENERIC_LUCK: {
                return 0.0;
            }
            case HORSE_JUMP_STRENGTH: {
                return 0.7;
            }
            case GENERIC_FLYING_SPEED: {
                return 0.4;
            }
            case ZOMBIE_SPAWN_REINFORCEMENTS: {
                return 0.0;
            }
            case GENERIC_ATTACK_KNOCKBACK: {
                return 0.0;
            }
            default: {
                return 0.0;
            }
        }
    }
    
    private static double between(final double min, final double value, final double max) {
        return Math.min(Math.max(min, value), max);
    }
}
