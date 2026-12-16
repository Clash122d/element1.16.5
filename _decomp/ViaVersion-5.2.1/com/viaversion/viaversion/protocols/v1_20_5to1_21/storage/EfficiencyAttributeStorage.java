// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_5to1_21.storage;

import java.util.Iterator;
import java.util.List;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.Protocol1_20_5To1_21;
import java.util.stream.Stream;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundPackets1_21;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.connection.StorableObject;

public final class EfficiencyAttributeStorage implements StorableObject
{
    private static final EnchantAttributeModifier EFFICIENCY;
    private static final EnchantAttributeModifier SOUL_SPEED;
    private static final EnchantAttributeModifier SWIFT_SNEAK;
    private static final EnchantAttributeModifier AQUA_AFFINITY;
    private static final EnchantAttributeModifier DEPTH_STRIDER;
    private static final ActiveEnchants DEFAULT;
    private final Object lock;
    private volatile boolean attributesSent;
    private volatile boolean loginSent;
    private ActiveEnchants activeEnchants;
    
    public EfficiencyAttributeStorage() {
        this.lock = new Object();
        this.attributesSent = true;
        this.activeEnchants = EfficiencyAttributeStorage.DEFAULT;
    }
    
    public void setEnchants(final int entityId, final UserConnection connection, final ActiveEnchants enchants) {
        if (this.activeEnchants == enchants) {
            return;
        }
        synchronized (this.lock) {
            this.activeEnchants = ((entityId == -1) ? enchants : enchants.withEntityId(entityId));
            this.attributesSent = false;
        }
        this.sendAttributesPacket(connection, false);
    }
    
    public ActiveEnchants activeEnchants() {
        return this.activeEnchants;
    }
    
    public void onLoginSent(final int entityId, final UserConnection connection) {
        synchronized (this.lock) {
            this.activeEnchants = this.activeEnchants.withEntityId(entityId);
        }
        this.loginSent = true;
        this.sendAttributesPacket(connection, false);
    }
    
    public void onRespawn(final UserConnection connection) {
        this.sendAttributesPacket(connection, true);
    }
    
    private void sendAttributesPacket(final UserConnection connection, final boolean forceSendAll) {
        final ActiveEnchants enchants;
        synchronized (this.lock) {
            if (!forceSendAll && (!this.loginSent || this.attributesSent)) {
                return;
            }
            enchants = this.activeEnchants;
            this.attributesSent = true;
        }
        final PacketWrapper attributesPacket = PacketWrapper.create(ClientboundPackets1_21.UPDATE_ATTRIBUTES, connection);
        attributesPacket.write(Types.VAR_INT, enchants.entityId());
        ActiveEnchant enchant = null;
        final List<ActiveEnchant> list = Stream.of(new ActiveEnchant[] { enchants.efficiency(), enchants.soulSpeed(), enchants.swiftSneak(), enchants.aquaAffinity(), enchants.depthStrider() }).filter(enchant -> forceSendAll || enchant.previousLevel != enchant.level).toList();
        attributesPacket.write(Types.VAR_INT, list.size());
        final Iterator<ActiveEnchant> iterator = list.iterator();
        while (iterator.hasNext()) {
            enchant = iterator.next();
            final EnchantAttributeModifier modifier = enchant.modifier;
            attributesPacket.write(Types.VAR_INT, modifier.attributeId);
            attributesPacket.write(Types.DOUBLE, modifier.baseValue);
            if (enchant.level > 0) {
                attributesPacket.write(Types.VAR_INT, 1);
                attributesPacket.write(Types.STRING, modifier.key);
                attributesPacket.write(Types.DOUBLE, enchant.modifier.modifierFunction.get(enchant.level));
                attributesPacket.write(Types.BYTE, modifier.operation);
            }
            else {
                attributesPacket.write(Types.VAR_INT, 0);
            }
        }
        attributesPacket.scheduleSend(Protocol1_20_5To1_21.class);
    }
    
    static {
        EFFICIENCY = new EnchantAttributeModifier("minecraft:enchantment.efficiency/mainhand", 19, 0.0, level -> level * level + 1);
        SOUL_SPEED = new EnchantAttributeModifier("minecraft:enchantment.soul_speed", 21, 0.1, level -> 0.04 + (level - 1) * 0.01);
        SWIFT_SNEAK = new EnchantAttributeModifier("minecraft:enchantment.swift_sneak", 25, 0.3, level -> level * 0.15);
        AQUA_AFFINITY = new EnchantAttributeModifier("minecraft:enchantment.aqua_affinity", 28, 0.2, level -> level * 4, (byte)2);
        DEPTH_STRIDER = new EnchantAttributeModifier("minecraft:enchantment.depth_strider", 30, 0.0, level -> level / 3.0);
        DEFAULT = new ActiveEnchants(-1, new ActiveEnchant(EfficiencyAttributeStorage.EFFICIENCY, 0, 0), new ActiveEnchant(EfficiencyAttributeStorage.SOUL_SPEED, 0, 0), new ActiveEnchant(EfficiencyAttributeStorage.SWIFT_SNEAK, 0, 0), new ActiveEnchant(EfficiencyAttributeStorage.AQUA_AFFINITY, 0, 0), new ActiveEnchant(EfficiencyAttributeStorage.DEPTH_STRIDER, 0, 0));
    }
    
    record ActiveEnchants(int entityId, ActiveEnchant efficiency, ActiveEnchant soulSpeed, ActiveEnchant swiftSneak, ActiveEnchant aquaAffinity, ActiveEnchant depthStrider) {
        private ActiveEnchants withEntityId(final int entityId) {
            return (this.entityId == entityId) ? this : new ActiveEnchants(entityId, this.efficiency, this.soulSpeed, this.swiftSneak, this.aquaAffinity, this.depthStrider);
        }
        
        public ActiveEnchants efficiency(final int level) {
            return (this.efficiency.level == level) ? this : new ActiveEnchants(this.entityId, new ActiveEnchant(this.efficiency, level), this.soulSpeed, this.swiftSneak, this.aquaAffinity, this.depthStrider);
        }
        
        public ActiveEnchants soulSpeed(final int level) {
            return (this.soulSpeed.level == level) ? this : new ActiveEnchants(this.entityId, this.efficiency, new ActiveEnchant(this.soulSpeed, level), this.swiftSneak, this.aquaAffinity, this.depthStrider);
        }
        
        public ActiveEnchants swiftSneak(final int level) {
            return (this.swiftSneak.level == level) ? this : new ActiveEnchants(this.entityId, this.efficiency, this.soulSpeed, new ActiveEnchant(this.swiftSneak, level), this.aquaAffinity, this.depthStrider);
        }
        
        public ActiveEnchants aquaAffinity(final int level) {
            return (this.aquaAffinity.level == level) ? this : new ActiveEnchants(this.entityId, this.efficiency, this.soulSpeed, this.swiftSneak, new ActiveEnchant(this.aquaAffinity, level), this.depthStrider);
        }
        
        public ActiveEnchants depthStrider(final int level) {
            return (this.depthStrider.level == level) ? this : new ActiveEnchants(this.entityId, this.efficiency, this.soulSpeed, this.swiftSneak, this.aquaAffinity, new ActiveEnchant(this.depthStrider, level));
        }
    }
    
    record ActiveEnchant(EnchantAttributeModifier modifier, int previousLevel, int level) {
        public ActiveEnchant(final ActiveEnchant from, final int level) {
            this(from.modifier, from.level, level);
        }
    }
    
    record EnchantAttributeModifier(String key, int attributeId, double baseValue, LevelToModifier modifierFunction, byte operation) {
        private EnchantAttributeModifier(final String key, final int attributeId, final double baseValue, final LevelToModifier modifierFunction) {
            this(key, attributeId, baseValue, modifierFunction, (byte)0);
        }
    }
    
    @FunctionalInterface
    private interface LevelToModifier
    {
        double get(final int p0);
    }
}
