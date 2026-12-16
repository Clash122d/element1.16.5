// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.entities;

import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.util.EntityTypeUtil;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.util.Key;
import java.util.Locale;

public enum EntityTypes1_20_3 implements EntityType
{
    ENTITY((EntityType)null, (String)null), 
    AREA_EFFECT_CLOUD((EntityType)EntityTypes1_20_3.ENTITY), 
    END_CRYSTAL((EntityType)EntityTypes1_20_3.ENTITY), 
    EVOKER_FANGS((EntityType)EntityTypes1_20_3.ENTITY), 
    EXPERIENCE_ORB((EntityType)EntityTypes1_20_3.ENTITY), 
    EYE_OF_ENDER((EntityType)EntityTypes1_20_3.ENTITY), 
    FALLING_BLOCK((EntityType)EntityTypes1_20_3.ENTITY), 
    ITEM((EntityType)EntityTypes1_20_3.ENTITY), 
    TNT((EntityType)EntityTypes1_20_3.ENTITY), 
    MARKER((EntityType)EntityTypes1_20_3.ENTITY), 
    LIGHTNING_BOLT((EntityType)EntityTypes1_20_3.ENTITY), 
    INTERACTION((EntityType)EntityTypes1_20_3.ENTITY), 
    DISPLAY((EntityType)EntityTypes1_20_3.ENTITY, (String)null), 
    BLOCK_DISPLAY((EntityType)EntityTypes1_20_3.DISPLAY), 
    ITEM_DISPLAY((EntityType)EntityTypes1_20_3.DISPLAY), 
    TEXT_DISPLAY((EntityType)EntityTypes1_20_3.DISPLAY), 
    HANGING_ENTITY((EntityType)EntityTypes1_20_3.ENTITY, (String)null), 
    LEASH_KNOT((EntityType)EntityTypes1_20_3.HANGING_ENTITY), 
    PAINTING((EntityType)EntityTypes1_20_3.HANGING_ENTITY), 
    ITEM_FRAME((EntityType)EntityTypes1_20_3.HANGING_ENTITY), 
    GLOW_ITEM_FRAME((EntityType)EntityTypes1_20_3.ITEM_FRAME), 
    PROJECTILE((EntityType)EntityTypes1_20_3.ENTITY, (String)null), 
    ITEM_PROJECTILE((EntityType)EntityTypes1_20_3.PROJECTILE, (String)null), 
    SNOWBALL((EntityType)EntityTypes1_20_3.ITEM_PROJECTILE), 
    ENDER_PEARL((EntityType)EntityTypes1_20_3.ITEM_PROJECTILE), 
    EGG((EntityType)EntityTypes1_20_3.ITEM_PROJECTILE), 
    POTION((EntityType)EntityTypes1_20_3.ITEM_PROJECTILE), 
    EXPERIENCE_BOTTLE((EntityType)EntityTypes1_20_3.ITEM_PROJECTILE), 
    FIREWORK_ROCKET((EntityType)EntityTypes1_20_3.PROJECTILE), 
    LLAMA_SPIT((EntityType)EntityTypes1_20_3.PROJECTILE), 
    SHULKER_BULLET((EntityType)EntityTypes1_20_3.PROJECTILE), 
    FISHING_BOBBER((EntityType)EntityTypes1_20_3.PROJECTILE), 
    WITHER_SKULL((EntityType)EntityTypes1_20_3.PROJECTILE), 
    DRAGON_FIREBALL((EntityType)EntityTypes1_20_3.PROJECTILE), 
    WIND_CHARGE((EntityType)EntityTypes1_20_3.PROJECTILE), 
    ABSTRACT_ARROW((EntityType)EntityTypes1_20_3.PROJECTILE, (String)null), 
    ARROW((EntityType)EntityTypes1_20_3.ABSTRACT_ARROW), 
    SPECTRAL_ARROW((EntityType)EntityTypes1_20_3.ABSTRACT_ARROW), 
    TRIDENT((EntityType)EntityTypes1_20_3.ABSTRACT_ARROW), 
    ABSTRACT_FIREBALL((EntityType)EntityTypes1_20_3.ENTITY, (String)null), 
    FIREBALL((EntityType)EntityTypes1_20_3.ABSTRACT_FIREBALL), 
    SMALL_FIREBALL((EntityType)EntityTypes1_20_3.ABSTRACT_FIREBALL), 
    VEHICLE((EntityType)EntityTypes1_20_3.ENTITY, (String)null), 
    BOAT((EntityType)EntityTypes1_20_3.VEHICLE), 
    ABSTRACT_MINECART((EntityType)EntityTypes1_20_3.VEHICLE, (String)null), 
    MINECART((EntityType)EntityTypes1_20_3.ABSTRACT_MINECART), 
    FURNACE_MINECART((EntityType)EntityTypes1_20_3.ABSTRACT_MINECART), 
    COMMAND_BLOCK_MINECART((EntityType)EntityTypes1_20_3.ABSTRACT_MINECART), 
    TNT_MINECART((EntityType)EntityTypes1_20_3.ABSTRACT_MINECART), 
    SPAWNER_MINECART((EntityType)EntityTypes1_20_3.ABSTRACT_MINECART), 
    CHEST_BOAT((EntityType)EntityTypes1_20_3.BOAT), 
    ABSTRACT_MINECART_CONTAINER((EntityType)EntityTypes1_20_3.ABSTRACT_MINECART, (String)null), 
    CHEST_MINECART((EntityType)EntityTypes1_20_3.ABSTRACT_MINECART_CONTAINER), 
    HOPPER_MINECART((EntityType)EntityTypes1_20_3.ABSTRACT_MINECART_CONTAINER), 
    LIVING_ENTITY((EntityType)EntityTypes1_20_3.ENTITY, (String)null), 
    ARMOR_STAND((EntityType)EntityTypes1_20_3.LIVING_ENTITY), 
    PLAYER((EntityType)EntityTypes1_20_3.LIVING_ENTITY), 
    MOB((EntityType)EntityTypes1_20_3.LIVING_ENTITY, (String)null), 
    ENDER_DRAGON((EntityType)EntityTypes1_20_3.MOB), 
    SLIME((EntityType)EntityTypes1_20_3.MOB), 
    MAGMA_CUBE((EntityType)EntityTypes1_20_3.SLIME), 
    AMBIENT_CREATURE((EntityType)EntityTypes1_20_3.MOB, (String)null), 
    BAT((EntityType)EntityTypes1_20_3.AMBIENT_CREATURE), 
    FLYING_MOB((EntityType)EntityTypes1_20_3.MOB, (String)null), 
    GHAST((EntityType)EntityTypes1_20_3.FLYING_MOB), 
    PHANTOM((EntityType)EntityTypes1_20_3.FLYING_MOB), 
    PATHFINDER_MOB((EntityType)EntityTypes1_20_3.MOB, (String)null), 
    ALLAY((EntityType)EntityTypes1_20_3.PATHFINDER_MOB), 
    ABSTRACT_GOLEM((EntityType)EntityTypes1_20_3.PATHFINDER_MOB, (String)null), 
    SNOW_GOLEM((EntityType)EntityTypes1_20_3.ABSTRACT_GOLEM), 
    IRON_GOLEM((EntityType)EntityTypes1_20_3.ABSTRACT_GOLEM), 
    SHULKER((EntityType)EntityTypes1_20_3.ABSTRACT_GOLEM), 
    WATER_ANIMAL((EntityType)EntityTypes1_20_3.PATHFINDER_MOB, (String)null), 
    DOLPHIN((EntityType)EntityTypes1_20_3.WATER_ANIMAL), 
    SQUID((EntityType)EntityTypes1_20_3.WATER_ANIMAL), 
    GLOW_SQUID((EntityType)EntityTypes1_20_3.SQUID), 
    ABSTRACT_FISH((EntityType)EntityTypes1_20_3.WATER_ANIMAL, (String)null), 
    PUFFERFISH((EntityType)EntityTypes1_20_3.ABSTRACT_FISH), 
    TADPOLE((EntityType)EntityTypes1_20_3.ABSTRACT_FISH), 
    ABSTRACT_SCHOOLING_FISH((EntityType)EntityTypes1_20_3.ABSTRACT_FISH, (String)null), 
    COD((EntityType)EntityTypes1_20_3.ABSTRACT_SCHOOLING_FISH), 
    SALMON((EntityType)EntityTypes1_20_3.ABSTRACT_SCHOOLING_FISH), 
    TROPICAL_FISH((EntityType)EntityTypes1_20_3.ABSTRACT_SCHOOLING_FISH), 
    ABSTRACT_AGEABLE((EntityType)EntityTypes1_20_3.PATHFINDER_MOB, (String)null), 
    ABSTRACT_VILLAGER((EntityType)EntityTypes1_20_3.ABSTRACT_AGEABLE, (String)null), 
    VILLAGER((EntityType)EntityTypes1_20_3.ABSTRACT_VILLAGER), 
    WANDERING_TRADER((EntityType)EntityTypes1_20_3.ABSTRACT_VILLAGER), 
    ABSTRACT_ANIMAL((EntityType)EntityTypes1_20_3.ABSTRACT_AGEABLE, (String)null), 
    AXOLOTL((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    CHICKEN((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    PANDA((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    PIG((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    POLAR_BEAR((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    RABBIT((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    SHEEP((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    BEE((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    TURTLE((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    FOX((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    FROG((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    GOAT((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    HOGLIN((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    STRIDER((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    SNIFFER((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    COW((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL), 
    MOOSHROOM((EntityType)EntityTypes1_20_3.COW), 
    TAMABLE_ANIMAL((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL, (String)null), 
    CAT((EntityType)EntityTypes1_20_3.TAMABLE_ANIMAL), 
    OCELOT((EntityType)EntityTypes1_20_3.TAMABLE_ANIMAL), 
    WOLF((EntityType)EntityTypes1_20_3.TAMABLE_ANIMAL), 
    PARROT((EntityType)EntityTypes1_20_3.TAMABLE_ANIMAL), 
    ABSTRACT_HORSE((EntityType)EntityTypes1_20_3.ABSTRACT_ANIMAL, (String)null), 
    HORSE((EntityType)EntityTypes1_20_3.ABSTRACT_HORSE), 
    SKELETON_HORSE((EntityType)EntityTypes1_20_3.ABSTRACT_HORSE), 
    ZOMBIE_HORSE((EntityType)EntityTypes1_20_3.ABSTRACT_HORSE), 
    CAMEL((EntityType)EntityTypes1_20_3.ABSTRACT_HORSE), 
    ABSTRACT_CHESTED_HORSE((EntityType)EntityTypes1_20_3.ABSTRACT_HORSE, (String)null), 
    DONKEY((EntityType)EntityTypes1_20_3.ABSTRACT_CHESTED_HORSE), 
    MULE((EntityType)EntityTypes1_20_3.ABSTRACT_CHESTED_HORSE), 
    LLAMA((EntityType)EntityTypes1_20_3.ABSTRACT_CHESTED_HORSE), 
    TRADER_LLAMA((EntityType)EntityTypes1_20_3.LLAMA), 
    ABSTRACT_MONSTER((EntityType)EntityTypes1_20_3.PATHFINDER_MOB, (String)null), 
    BLAZE((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    CREEPER((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    ENDERMITE((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    ENDERMAN((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    GIANT((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    SILVERFISH((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    VEX((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    WITHER((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    BREEZE((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    ZOGLIN((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    WARDEN((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    ABSTRACT_SKELETON((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER, (String)null), 
    SKELETON((EntityType)EntityTypes1_20_3.ABSTRACT_SKELETON), 
    STRAY((EntityType)EntityTypes1_20_3.ABSTRACT_SKELETON), 
    WITHER_SKELETON((EntityType)EntityTypes1_20_3.ABSTRACT_SKELETON), 
    ZOMBIE((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    DROWNED((EntityType)EntityTypes1_20_3.ZOMBIE), 
    HUSK((EntityType)EntityTypes1_20_3.ZOMBIE), 
    ZOMBIFIED_PIGLIN((EntityType)EntityTypes1_20_3.ZOMBIE), 
    ZOMBIE_VILLAGER((EntityType)EntityTypes1_20_3.ZOMBIE), 
    GUARDIAN((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    ELDER_GUARDIAN((EntityType)EntityTypes1_20_3.GUARDIAN), 
    SPIDER((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER), 
    CAVE_SPIDER((EntityType)EntityTypes1_20_3.SPIDER), 
    ABSTRACT_PIGLIN((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER, (String)null), 
    PIGLIN((EntityType)EntityTypes1_20_3.ABSTRACT_PIGLIN), 
    PIGLIN_BRUTE((EntityType)EntityTypes1_20_3.ABSTRACT_PIGLIN), 
    ABSTRACT_RAIDER((EntityType)EntityTypes1_20_3.ABSTRACT_MONSTER, (String)null), 
    WITCH((EntityType)EntityTypes1_20_3.ABSTRACT_RAIDER), 
    RAVAGER((EntityType)EntityTypes1_20_3.ABSTRACT_RAIDER), 
    ABSTRACT_ILLAGER((EntityType)EntityTypes1_20_3.ABSTRACT_RAIDER, (String)null), 
    SPELLCASTER_ILLAGER((EntityType)EntityTypes1_20_3.ABSTRACT_ILLAGER, (String)null), 
    VINDICATOR((EntityType)EntityTypes1_20_3.ABSTRACT_ILLAGER), 
    PILLAGER((EntityType)EntityTypes1_20_3.ABSTRACT_ILLAGER), 
    EVOKER((EntityType)EntityTypes1_20_3.SPELLCASTER_ILLAGER), 
    ILLUSIONER((EntityType)EntityTypes1_20_3.SPELLCASTER_ILLAGER);
    
    private static final EntityType[] TYPES;
    private final EntityType parent;
    private final String identifier;
    private int id;
    
    private EntityTypes1_20_3(final EntityType parent) {
        this.id = -1;
        this.parent = parent;
        this.identifier = Key.namespaced(this.name().toLowerCase(Locale.ROOT));
    }
    
    private EntityTypes1_20_3(final EntityType parent, final String identifier) {
        this.id = -1;
        this.parent = parent;
        this.identifier = identifier;
    }
    
    @Override
    public int getId() {
        if (this.id == -1) {
            throw new IllegalStateException("Ids have not been initialized yet (type " + this.name());
        }
        return this.id;
    }
    
    @Override
    public String identifier() {
        Preconditions.checkArgument(this.identifier != null, (Object)"Called identifier method on abstract type");
        return this.identifier;
    }
    
    @Override
    public EntityType getParent() {
        return this.parent;
    }
    
    @Override
    public boolean isAbstractType() {
        return this.identifier == null;
    }
    
    public static EntityType getTypeFromId(final int typeId) {
        return EntityTypeUtil.getTypeFromId(EntityTypes1_20_3.TYPES, typeId, EntityTypes1_20_3.PIG);
    }
    
    public static void initialize(final Protocol<?, ?, ?, ?> protocol) {
        EntityTypeUtil.initialize(values(), EntityTypes1_20_3.TYPES, protocol, (type, id) -> type.id = id);
    }
    
    static {
        TYPES = EntityTypeUtil.createSizedArray(values());
    }
}
