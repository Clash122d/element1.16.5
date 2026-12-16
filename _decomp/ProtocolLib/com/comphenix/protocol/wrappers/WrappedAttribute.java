// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import java.util.HashSet;
import com.google.common.collect.Sets;
import java.util.Collections;
import com.comphenix.protocol.wrappers.collection.CachedSet;
import com.comphenix.protocol.wrappers.collection.ConvertedSet;
import java.util.Collection;
import java.util.Iterator;
import com.google.common.base.Objects;
import java.util.UUID;
import javax.annotation.Nullable;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.utility.MinecraftVersion;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.reflect.EquivalentConverter;
import com.google.common.base.Preconditions;
import com.comphenix.protocol.utility.MinecraftReflection;
import javax.annotation.Nonnull;
import java.util.Set;
import java.lang.reflect.Constructor;
import com.comphenix.protocol.reflect.StructureModifier;

public final class WrappedAttribute extends AbstractWrapper
{
    static final boolean KEY_WRAPPED;
    static final boolean IS_STATIC;
    static final boolean IS_IN_HOLDER;
    static StructureModifier<Object> ATTRIBUTE_MODIFIER;
    static Constructor<?> ATTRIBUTE_CONSTRUCTOR;
    StructureModifier<Object> modifier;
    private double computedValue;
    private Set<WrappedAttributeModifier> attributeModifiers;
    private static final Class<?> ATTRIBUTE_BASE_CLASS;
    private static final AutoWrapper<WrappedAttributeBase> ATTRIBUTE_BASE;
    
    static String remap(final String string) {
        switch (string) {
            case "generic.maxHealth": {
                return "generic.max_health";
            }
            case "generic.followRange": {
                return "generic.follow_range";
            }
            case "generic.knockbackResistance": {
                return "generic.knockback_resistance";
            }
            case "generic.movementSpeed": {
                return "generic.movement_speed";
            }
            case "generic.attackDamage": {
                return "generic.attack_damage";
            }
            case "generic.attackSpeed": {
                return "generic.attack_speed";
            }
            case "generic.armorToughness": {
                return "generic.armor_toughness";
            }
            case "generic.attackKnockback": {
                return "generic.attack_knockback";
            }
            case "horse.jumpStrength": {
                return "horse.jump_strength";
            }
            case "zombie.spawnReinforcements": {
                return "zombie.spawn_reinforcements";
            }
            default: {
                return string;
            }
        }
    }
    
    WrappedAttribute(@Nonnull final Object handle) {
        super(MinecraftReflection.getAttributeSnapshotClass());
        this.computedValue = Double.NaN;
        this.setHandle(handle);
        if (WrappedAttribute.ATTRIBUTE_MODIFIER == null) {
            WrappedAttribute.ATTRIBUTE_MODIFIER = new StructureModifier<Object>(MinecraftReflection.getAttributeSnapshotClass());
        }
        this.modifier = WrappedAttribute.ATTRIBUTE_MODIFIER.withTarget(handle);
    }
    
    public static WrappedAttribute fromHandle(@Nonnull final Object handle) {
        return new WrappedAttribute(handle);
    }
    
    public static Builder newBuilder() {
        return new Builder(null);
    }
    
    public static Builder newBuilder(@Nonnull final WrappedAttribute template) {
        return new Builder((WrappedAttribute)Preconditions.checkNotNull((Object)template, (Object)"template cannot be NULL."));
    }
    
    public String getAttributeKey() {
        if (WrappedAttribute.KEY_WRAPPED) {
            final StructureModifier<WrappedAttributeBase> typedModifier = WrappedAttribute.IS_IN_HOLDER ? this.modifier.withParamType(MinecraftReflection.getHolderClass(), Converters.holder(WrappedAttribute.ATTRIBUTE_BASE, WrappedRegistry.getAttributeRegistry()), WrappedAttribute.ATTRIBUTE_BASE_CLASS) : this.modifier.withType(WrappedAttribute.ATTRIBUTE_BASE_CLASS, WrappedAttribute.ATTRIBUTE_BASE);
            final WrappedAttributeBase base = typedModifier.read(0);
            return base.key.replace("attribute.name.", "");
        }
        return this.modifier.withType(String.class).read(0);
    }
    
    public WrappedAttributeBase getBase() {
        return this.modifier.withType(WrappedAttributeBase.class, WrappedAttribute.ATTRIBUTE_BASE).readSafely(0);
    }
    
    public double getBaseValue() {
        return this.modifier.withType(Double.TYPE).read(0);
    }
    
    public double getFinalValue() {
        if (Double.isNaN(this.computedValue)) {
            this.computedValue = this.computeValue();
        }
        return this.computedValue;
    }
    
    @Nullable
    @Deprecated
    public PacketContainer getParentPacket() {
        if (MinecraftVersion.CAVES_CLIFFS_1.atOrAbove()) {
            return null;
        }
        return new PacketContainer(PacketType.Play.Server.UPDATE_ATTRIBUTES, this.modifier.withType(MinecraftReflection.getPacketClass()).read(0));
    }
    
    public boolean hasModifier(final UUID id) {
        return this.getModifierByUUID(id) != null;
    }
    
    @Nullable
    public WrappedAttributeModifier getModifierByUUID(final UUID id) {
        for (final WrappedAttributeModifier modifier : this.getModifiers()) {
            if (Objects.equal((Object)modifier.getUUID(), (Object)id)) {
                return modifier;
            }
        }
        return null;
    }
    
    public Set<WrappedAttributeModifier> getModifiers() {
        if (this.attributeModifiers == null) {
            final Collection<Object> collection = this.modifier.withType(Collection.class).read(0);
            final ConvertedSet<Object, WrappedAttributeModifier> converted = new ConvertedSet<Object, WrappedAttributeModifier>(getSetSafely(collection)) {
                @Override
                protected Object toInner(final WrappedAttributeModifier outer) {
                    return outer.getHandle();
                }
                
                @Override
                protected WrappedAttributeModifier toOuter(final Object inner) {
                    return WrappedAttributeModifier.fromHandle(inner);
                }
            };
            this.attributeModifiers = new CachedSet<WrappedAttributeModifier>(converted);
        }
        return Collections.unmodifiableSet((Set<? extends WrappedAttributeModifier>)this.attributeModifiers);
    }
    
    public WrappedAttribute withModifiers(final Collection<WrappedAttributeModifier> modifiers) {
        return newBuilder(this).modifiers(modifiers).build();
    }
    
    public WrappedAttribute shallowClone() {
        return newBuilder(this).build();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WrappedAttribute) {
            final WrappedAttribute other = (WrappedAttribute)obj;
            if (this.getBaseValue() == other.getBaseValue() && Objects.equal((Object)this.getAttributeKey(), (Object)other.getAttributeKey())) {
                return other.getModifiers().containsAll(this.getModifiers());
            }
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        if (this.attributeModifiers == null) {
            this.getModifiers();
        }
        return Objects.hashCode(new Object[] { this.getAttributeKey(), this.getBaseValue(), this.attributeModifiers.hashCode() });
    }
    
    private double computeValue() {
        final Collection<WrappedAttributeModifier> modifiers = this.getModifiers();
        double x = this.getBaseValue();
        double y = 0.0;
        for (int phase = 0; phase < 3; ++phase) {
            for (final WrappedAttributeModifier modifier : modifiers) {
                if (modifier.getOperation().getId() == phase) {
                    switch (phase) {
                        case 0: {
                            x += modifier.getAmount();
                            continue;
                        }
                        case 1: {
                            y += x * modifier.getAmount();
                            continue;
                        }
                        case 2: {
                            y *= 1.0 + modifier.getAmount();
                            continue;
                        }
                        default: {
                            throw new IllegalStateException("Unknown phase: " + phase);
                        }
                    }
                }
            }
            if (phase == 0) {
                y = x;
            }
        }
        return y;
    }
    
    @Override
    public String toString() {
        return "WrappedAttribute[key=" + this.getAttributeKey() + ", base=" + this.getBaseValue() + ", final=" + this.getFinalValue() + ", modifiers=" + this.getModifiers() + "]";
    }
    
    private static <U> Set<U> getSetSafely(final Collection<U> collection) {
        return (collection instanceof Set) ? ((Set)collection) : Sets.newHashSet((Iterable)collection);
    }
    
    static double checkDouble(final double value) {
        if (Double.isInfinite(value)) {
            throw new IllegalArgumentException("value cannot be infinite.");
        }
        if (Double.isNaN(value)) {
            throw new IllegalArgumentException("value cannot be NaN.");
        }
        return value;
    }
    
    static {
        KEY_WRAPPED = MinecraftVersion.NETHER_UPDATE.atOrAbove();
        IS_STATIC = MinecraftVersion.CAVES_CLIFFS_1.atOrAbove();
        IS_IN_HOLDER = MinecraftVersion.v1_20_5.atOrAbove();
        ATTRIBUTE_BASE_CLASS = MinecraftReflection.getNullableNMS("world.entity.ai.attributes.AttributeBase", "world.entity.ai.attributes.Attribute", "AttributeBase");
        ATTRIBUTE_BASE = AutoWrapper.wrap(WrappedAttributeBase.class, WrappedAttribute.ATTRIBUTE_BASE_CLASS);
    }
    
    public static class WrappedAttributeBase
    {
        public double defaultValue;
        public boolean unknown;
        public String key;
    }
    
    public static class Builder
    {
        private double baseValue;
        private String attributeKey;
        private PacketContainer packet;
        private Set<WrappedAttributeModifier> modifiers;
        
        Builder(final WrappedAttribute template) {
            this.baseValue = Double.NaN;
            this.modifiers = new HashSet<WrappedAttributeModifier>();
            if (template != null) {
                this.baseValue = template.getBaseValue();
                this.attributeKey = template.getAttributeKey();
                this.packet = template.getParentPacket();
                this.modifiers = template.getModifiers();
            }
        }
        
        public Builder baseValue(final double baseValue) {
            this.baseValue = WrappedAttribute.checkDouble(baseValue);
            return this;
        }
        
        public Builder attributeKey(final String attributeKey) {
            this.attributeKey = (String)Preconditions.checkNotNull((Object)attributeKey, (Object)"attributeKey cannot be NULL.");
            return this;
        }
        
        public Builder modifiers(final Collection<WrappedAttributeModifier> modifiers) {
            Preconditions.checkNotNull((Object)modifiers, (Object)"modifiers cannot be NULL - use an empty list instead.");
            this.modifiers.addAll(modifiers);
            return this;
        }
        
        public Builder addModifier(final WrappedAttributeModifier modifier) {
            Preconditions.checkNotNull((Object)modifier, (Object)"modifier cannot be NULL.");
            this.modifiers.add(modifier);
            return this;
        }
        
        @Deprecated
        public Builder packet(final PacketContainer packet) {
            if (((PacketContainer)Preconditions.checkNotNull((Object)packet, (Object)"packet cannot be NULL")).getType() != PacketType.Play.Server.UPDATE_ATTRIBUTES) {
                throw new IllegalArgumentException("Packet must be UPDATE_ATTRIBUTES (44)");
            }
            this.packet = packet;
            return this;
        }
        
        private Set<Object> getUnwrappedModifiers() {
            final Set<Object> output = new HashSet<Object>();
            for (final WrappedAttributeModifier modifier : this.modifiers) {
                output.add(modifier.getHandle());
            }
            return output;
        }
        
        public WrappedAttribute build() {
            Preconditions.checkNotNull((Object)this.attributeKey, (Object)"attributeKey cannot be NULL.");
            if (Double.isNaN(this.baseValue)) {
                throw new IllegalStateException("Base value has not been set.");
            }
            if (WrappedAttribute.ATTRIBUTE_CONSTRUCTOR == null) {
                final FuzzyReflection ref = FuzzyReflection.fromClass(MinecraftReflection.getAttributeSnapshotClass(), true);
                final FuzzyMethodContract.Builder contract = FuzzyMethodContract.newBuilder().parameterCount(WrappedAttribute.IS_STATIC ? 3 : 4);
                if (!WrappedAttribute.IS_STATIC) {
                    contract.parameterDerivedOf(MinecraftReflection.getPacketClass(), 0);
                }
                contract.parameterExactType(Double.TYPE).parameterDerivedOf(Collection.class);
                (WrappedAttribute.ATTRIBUTE_CONSTRUCTOR = ref.getConstructor(contract.build())).setAccessible(true);
            }
            Object attributeKey;
            if (WrappedAttribute.KEY_WRAPPED) {
                final WrappedRegistry registry = WrappedRegistry.getAttributeRegistry();
                final String strKey = WrappedAttribute.remap(this.attributeKey);
                attributeKey = registry.get(strKey);
                if (attributeKey == null) {
                    throw new IllegalArgumentException("Invalid attribute name: " + this.attributeKey);
                }
                if (WrappedAttribute.IS_IN_HOLDER) {
                    attributeKey = registry.getHolder(attributeKey);
                }
            }
            else {
                attributeKey = this.attributeKey;
            }
            try {
                Object handle;
                if (WrappedAttribute.IS_STATIC) {
                    handle = WrappedAttribute.ATTRIBUTE_CONSTRUCTOR.newInstance(attributeKey, this.baseValue, this.getUnwrappedModifiers());
                }
                else {
                    handle = WrappedAttribute.ATTRIBUTE_CONSTRUCTOR.newInstance(this.packet.getHandle(), attributeKey, this.baseValue, this.getUnwrappedModifiers());
                }
                return new WrappedAttribute(handle);
            }
            catch (final Exception e) {
                throw new RuntimeException("Cannot construct AttributeSnapshot.", e);
            }
        }
    }
}
