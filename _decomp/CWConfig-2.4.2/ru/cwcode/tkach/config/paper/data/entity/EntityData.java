// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.data.entity;

import org.bukkit.attribute.AttributeInstance;
import org.bukkit.inventory.EntityEquipment;
import java.util.function.BiConsumer;
import java.util.Objects;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.event.entity.CreatureSpawnEvent;
import ru.cwcode.tkach.config.annotation.Fancy;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.attribute.Attribute;
import java.util.Map;
import org.bukkit.entity.EntityType;
import ru.cwcode.tkach.locale.Message;

public class EntityData
{
    protected Message name;
    protected EntityType entityType;
    protected Map<Attribute, Double> attributes;
    @Fancy
    protected Map<EquipmentSlot, ItemStack> equipment;
    protected CreatureSpawnEvent.SpawnReason spawnReason;
    protected Map<String, Object> properties;
    
    public EntityData() {
        this.name = new Message("Custom name");
        this.entityType = EntityType.ZOMBIE;
        this.attributes = Map.of(Attribute.GENERIC_MAX_HEALTH, 20.0);
        this.equipment = Map.of(EquipmentSlot.HAND, new ItemStack(Material.STICK));
        this.spawnReason = CreatureSpawnEvent.SpawnReason.CUSTOM;
        this.properties = Map.of();
    }
    
    public LivingEntity spawn(final Location location) {
        return (LivingEntity)location.getWorld().spawnEntity(location, this.entityType, this.spawnReason, entity -> {
            if (this.name != null) {
                entity.customName(this.name.get());
            }
            if (entity instanceof final LivingEntity livingEntity) {
                this.attributes.forEach((attribute, value) -> {
                    final AttributeInstance attributeInstance = livingEntity.getAttribute(attribute);
                    if (attributeInstance == null) {
                        return;
                    }
                    else {
                        attributeInstance.setBaseValue((double)value);
                        if (attribute == Attribute.GENERIC_MAX_HEALTH) {
                            livingEntity.setHealth(attributeInstance.getValue());
                        }
                        return;
                    }
                });
                final EntityEquipment eq = livingEntity.getEquipment();
                if (eq != null) {
                    final Map<EquipmentSlot, ItemStack> equipment = this.equipment;
                    final EntityEquipment obj = eq;
                    Objects.requireNonNull(obj);
                    equipment.forEach(obj::setItem);
                }
                LivingEntityProperty.apply(livingEntity, this.properties);
            }
        });
    }
    
    public Message getName() {
        return this.name;
    }
    
    public void setName(final Message name) {
        this.name = name;
    }
    
    public EntityType getEntityType() {
        return this.entityType;
    }
    
    public void setEntityType(final EntityType entityType) {
        this.entityType = entityType;
    }
    
    public Map<Attribute, Double> getAttributes() {
        return this.attributes;
    }
    
    public void setAttributes(final Map<Attribute, Double> attributes) {
        this.attributes = attributes;
    }
    
    public Map<EquipmentSlot, ItemStack> getEquipment() {
        return this.equipment;
    }
    
    public void setEquipment(final Map<EquipmentSlot, ItemStack> equipment) {
        this.equipment = equipment;
    }
    
    public CreatureSpawnEvent.SpawnReason getSpawnReason() {
        return this.spawnReason;
    }
    
    public void setSpawnReason(final CreatureSpawnEvent.SpawnReason spawnReason) {
        this.spawnReason = spawnReason;
    }
    
    public Map<String, Object> getProperties() {
        return this.properties;
    }
    
    public void setProperties(final Map<String, Object> properties) {
        this.properties = properties;
    }
}
