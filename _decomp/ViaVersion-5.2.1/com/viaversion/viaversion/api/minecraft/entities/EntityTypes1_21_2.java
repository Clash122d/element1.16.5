// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.entities;

import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.util.EntityTypeUtil;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.util.Key;
import java.util.Locale;

public enum EntityTypes1_21_2 implements EntityType
{
    ENTITY((EntityType)null, (String)null), 
    AREA_EFFECT_CLOUD((EntityType)EntityTypes1_21_2.ENTITY), 
    END_CRYSTAL((EntityType)EntityTypes1_21_2.ENTITY), 
    EVOKER_FANGS((EntityType)EntityTypes1_21_2.ENTITY), 
    EXPERIENCE_ORB((EntityType)EntityTypes1_21_2.ENTITY), 
    EYE_OF_ENDER((EntityType)EntityTypes1_21_2.ENTITY), 
    FALLING_BLOCK((EntityType)EntityTypes1_21_2.ENTITY), 
    ITEM((EntityType)EntityTypes1_21_2.ENTITY), 
    TNT((EntityType)EntityTypes1_21_2.ENTITY), 
    OMINOUS_ITEM_SPAWNER((EntityType)EntityTypes1_21_2.ENTITY), 
    MARKER((EntityType)EntityTypes1_21_2.ENTITY), 
    LIGHTNING_BOLT((EntityType)EntityTypes1_21_2.ENTITY), 
    INTERACTION((EntityType)EntityTypes1_21_2.ENTITY), 
    DISPLAY((EntityType)EntityTypes1_21_2.ENTITY, (String)null), 
    BLOCK_DISPLAY((EntityType)EntityTypes1_21_2.DISPLAY), 
    ITEM_DISPLAY((EntityType)EntityTypes1_21_2.DISPLAY), 
    TEXT_DISPLAY((EntityType)EntityTypes1_21_2.DISPLAY), 
    HANGING_ENTITY((EntityType)EntityTypes1_21_2.ENTITY, (String)null), 
    LEASH_KNOT((EntityType)EntityTypes1_21_2.HANGING_ENTITY), 
    PAINTING((EntityType)EntityTypes1_21_2.HANGING_ENTITY), 
    ITEM_FRAME((EntityType)EntityTypes1_21_2.HANGING_ENTITY), 
    GLOW_ITEM_FRAME((EntityType)EntityTypes1_21_2.ITEM_FRAME), 
    PROJECTILE((EntityType)EntityTypes1_21_2.ENTITY, (String)null), 
    ITEM_PROJECTILE((EntityType)EntityTypes1_21_2.PROJECTILE, (String)null), 
    SNOWBALL((EntityType)EntityTypes1_21_2.ITEM_PROJECTILE), 
    ENDER_PEARL((EntityType)EntityTypes1_21_2.ITEM_PROJECTILE), 
    EGG((EntityType)EntityTypes1_21_2.ITEM_PROJECTILE), 
    POTION((EntityType)EntityTypes1_21_2.ITEM_PROJECTILE), 
    EXPERIENCE_BOTTLE((EntityType)EntityTypes1_21_2.ITEM_PROJECTILE), 
    FIREWORK_ROCKET((EntityType)EntityTypes1_21_2.PROJECTILE), 
    LLAMA_SPIT((EntityType)EntityTypes1_21_2.PROJECTILE), 
    SHULKER_BULLET((EntityType)EntityTypes1_21_2.PROJECTILE), 
    FISHING_BOBBER((EntityType)EntityTypes1_21_2.PROJECTILE), 
    WITHER_SKULL((EntityType)EntityTypes1_21_2.PROJECTILE), 
    DRAGON_FIREBALL((EntityType)EntityTypes1_21_2.PROJECTILE), 
    ABSTRACT_ARROW((EntityType)EntityTypes1_21_2.PROJECTILE, (String)null), 
    ARROW((EntityType)EntityTypes1_21_2.ABSTRACT_ARROW), 
    SPECTRAL_ARROW((EntityType)EntityTypes1_21_2.ABSTRACT_ARROW), 
    TRIDENT((EntityType)EntityTypes1_21_2.ABSTRACT_ARROW), 
    ABSTRACT_FIREBALL((EntityType)EntityTypes1_21_2.ENTITY, (String)null), 
    FIREBALL((EntityType)EntityTypes1_21_2.ABSTRACT_FIREBALL), 
    SMALL_FIREBALL((EntityType)EntityTypes1_21_2.ABSTRACT_FIREBALL), 
    ABSTRACT_WIND_CHARGE((EntityType)EntityTypes1_21_2.PROJECTILE, (String)null), 
    WIND_CHARGE((EntityType)EntityTypes1_21_2.ABSTRACT_WIND_CHARGE), 
    BREEZE_WIND_CHARGE((EntityType)EntityTypes1_21_2.ABSTRACT_WIND_CHARGE), 
    VEHICLE((EntityType)EntityTypes1_21_2.ENTITY, (String)null), 
    ABSTRACT_MINECART((EntityType)EntityTypes1_21_2.VEHICLE, (String)null), 
    MINECART((EntityType)EntityTypes1_21_2.ABSTRACT_MINECART), 
    FURNACE_MINECART((EntityType)EntityTypes1_21_2.ABSTRACT_MINECART), 
    COMMAND_BLOCK_MINECART((EntityType)EntityTypes1_21_2.ABSTRACT_MINECART), 
    TNT_MINECART((EntityType)EntityTypes1_21_2.ABSTRACT_MINECART), 
    SPAWNER_MINECART((EntityType)EntityTypes1_21_2.ABSTRACT_MINECART), 
    ABSTRACT_MINECART_CONTAINER((EntityType)EntityTypes1_21_2.ABSTRACT_MINECART, (String)null), 
    CHEST_MINECART((EntityType)EntityTypes1_21_2.ABSTRACT_MINECART_CONTAINER), 
    HOPPER_MINECART((EntityType)EntityTypes1_21_2.ABSTRACT_MINECART_CONTAINER), 
    ABSTRACT_BOAT((EntityType)EntityTypes1_21_2.VEHICLE, (String)null), 
    ABSTRACT_CHEST_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_BOAT, (String)null), 
    ACACIA_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_BOAT), 
    ACACIA_CHEST_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_CHEST_BOAT), 
    BAMBOO_CHEST_RAFT((EntityType)EntityTypes1_21_2.ABSTRACT_CHEST_BOAT), 
    BAMBOO_RAFT((EntityType)EntityTypes1_21_2.ABSTRACT_BOAT), 
    BIRCH_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_BOAT), 
    BIRCH_CHEST_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_CHEST_BOAT), 
    CHERRY_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_BOAT), 
    CHERRY_CHEST_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_CHEST_BOAT), 
    DARK_OAK_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_BOAT), 
    DARK_OAK_CHEST_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_CHEST_BOAT), 
    JUNGLE_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_BOAT), 
    JUNGLE_CHEST_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_CHEST_BOAT), 
    MANGROVE_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_BOAT), 
    MANGROVE_CHEST_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_CHEST_BOAT), 
    OAK_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_BOAT), 
    OAK_CHEST_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_CHEST_BOAT), 
    PALE_OAK_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_BOAT), 
    PALE_OAK_CHEST_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_CHEST_BOAT), 
    SPRUCE_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_BOAT), 
    SPRUCE_CHEST_BOAT((EntityType)EntityTypes1_21_2.ABSTRACT_CHEST_BOAT), 
    LIVING_ENTITY((EntityType)EntityTypes1_21_2.ENTITY, (String)null), 
    ARMOR_STAND((EntityType)EntityTypes1_21_2.LIVING_ENTITY), 
    PLAYER((EntityType)EntityTypes1_21_2.LIVING_ENTITY), 
    MOB((EntityType)EntityTypes1_21_2.LIVING_ENTITY, (String)null), 
    ENDER_DRAGON((EntityType)EntityTypes1_21_2.MOB), 
    SLIME((EntityType)EntityTypes1_21_2.MOB), 
    MAGMA_CUBE((EntityType)EntityTypes1_21_2.SLIME), 
    AMBIENT_CREATURE((EntityType)EntityTypes1_21_2.MOB, (String)null), 
    BAT((EntityType)EntityTypes1_21_2.AMBIENT_CREATURE), 
    FLYING_MOB((EntityType)EntityTypes1_21_2.MOB, (String)null), 
    GHAST((EntityType)EntityTypes1_21_2.FLYING_MOB), 
    PHANTOM((EntityType)EntityTypes1_21_2.FLYING_MOB), 
    PATHFINDER_MOB((EntityType)EntityTypes1_21_2.MOB, (String)null), 
    ALLAY((EntityType)EntityTypes1_21_2.PATHFINDER_MOB), 
    ABSTRACT_GOLEM((EntityType)EntityTypes1_21_2.PATHFINDER_MOB, (String)null), 
    SNOW_GOLEM((EntityType)EntityTypes1_21_2.ABSTRACT_GOLEM), 
    IRON_GOLEM((EntityType)EntityTypes1_21_2.ABSTRACT_GOLEM), 
    SHULKER((EntityType)EntityTypes1_21_2.ABSTRACT_GOLEM), 
    ABSTRACT_AGEABLE((EntityType)EntityTypes1_21_2.PATHFINDER_MOB, (String)null), 
    ABSTRACT_VILLAGER((EntityType)EntityTypes1_21_2.ABSTRACT_AGEABLE, (String)null), 
    VILLAGER((EntityType)EntityTypes1_21_2.ABSTRACT_VILLAGER), 
    WANDERING_TRADER((EntityType)EntityTypes1_21_2.ABSTRACT_VILLAGER), 
    ABSTRACT_ANIMAL((EntityType)EntityTypes1_21_2.ABSTRACT_AGEABLE, (String)null), 
    AXOLOTL((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    CHICKEN((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    PANDA((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    PIG((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    POLAR_BEAR((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    RABBIT((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    SHEEP((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    BEE((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    TURTLE((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    FOX((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    FROG((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    GOAT((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    HOGLIN((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    STRIDER((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    SNIFFER((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    ARMADILLO((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    COW((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL), 
    MOOSHROOM((EntityType)EntityTypes1_21_2.COW), 
    TAMABLE_ANIMAL((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL, (String)null), 
    CAT((EntityType)EntityTypes1_21_2.TAMABLE_ANIMAL), 
    OCELOT((EntityType)EntityTypes1_21_2.TAMABLE_ANIMAL), 
    WOLF((EntityType)EntityTypes1_21_2.TAMABLE_ANIMAL), 
    PARROT((EntityType)EntityTypes1_21_2.TAMABLE_ANIMAL), 
    ABSTRACT_HORSE((EntityType)EntityTypes1_21_2.ABSTRACT_ANIMAL, (String)null), 
    HORSE((EntityType)EntityTypes1_21_2.ABSTRACT_HORSE), 
    SKELETON_HORSE((EntityType)EntityTypes1_21_2.ABSTRACT_HORSE), 
    ZOMBIE_HORSE((EntityType)EntityTypes1_21_2.ABSTRACT_HORSE), 
    CAMEL((EntityType)EntityTypes1_21_2.ABSTRACT_HORSE), 
    ABSTRACT_CHESTED_HORSE((EntityType)EntityTypes1_21_2.ABSTRACT_HORSE, (String)null), 
    DONKEY((EntityType)EntityTypes1_21_2.ABSTRACT_CHESTED_HORSE), 
    MULE((EntityType)EntityTypes1_21_2.ABSTRACT_CHESTED_HORSE), 
    LLAMA((EntityType)EntityTypes1_21_2.ABSTRACT_CHESTED_HORSE), 
    TRADER_LLAMA((EntityType)EntityTypes1_21_2.LLAMA), 
    ABSTRACT_MONSTER((EntityType)EntityTypes1_21_2.PATHFINDER_MOB, (String)null), 
    BLAZE((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    CREEPER((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    ENDERMITE((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    ENDERMAN((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    GIANT((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    SILVERFISH((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    VEX((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    WITHER((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    BREEZE((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    ZOGLIN((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    WARDEN((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    CREAKING((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    CREAKING_TRANSIENT((EntityType)EntityTypes1_21_2.CREAKING), 
    ABSTRACT_SKELETON((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER, (String)null), 
    SKELETON((EntityType)EntityTypes1_21_2.ABSTRACT_SKELETON), 
    STRAY((EntityType)EntityTypes1_21_2.ABSTRACT_SKELETON), 
    WITHER_SKELETON((EntityType)EntityTypes1_21_2.ABSTRACT_SKELETON), 
    BOGGED((EntityType)EntityTypes1_21_2.ABSTRACT_SKELETON), 
    ZOMBIE((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    DROWNED((EntityType)EntityTypes1_21_2.ZOMBIE), 
    HUSK((EntityType)EntityTypes1_21_2.ZOMBIE), 
    ZOMBIFIED_PIGLIN((EntityType)EntityTypes1_21_2.ZOMBIE), 
    ZOMBIE_VILLAGER((EntityType)EntityTypes1_21_2.ZOMBIE), 
    GUARDIAN((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    ELDER_GUARDIAN((EntityType)EntityTypes1_21_2.GUARDIAN), 
    SPIDER((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER), 
    CAVE_SPIDER((EntityType)EntityTypes1_21_2.SPIDER), 
    ABSTRACT_PIGLIN((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER, (String)null), 
    PIGLIN((EntityType)EntityTypes1_21_2.ABSTRACT_PIGLIN), 
    PIGLIN_BRUTE((EntityType)EntityTypes1_21_2.ABSTRACT_PIGLIN), 
    AGEABLE_WATER_CREATURE((EntityType)EntityTypes1_21_2.ABSTRACT_AGEABLE, (String)null), 
    DOLPHIN((EntityType)EntityTypes1_21_2.AGEABLE_WATER_CREATURE), 
    SQUID((EntityType)EntityTypes1_21_2.AGEABLE_WATER_CREATURE), 
    GLOW_SQUID((EntityType)EntityTypes1_21_2.SQUID), 
    WATER_ANIMAL((EntityType)EntityTypes1_21_2.PATHFINDER_MOB, (String)null), 
    ABSTRACT_FISH((EntityType)EntityTypes1_21_2.WATER_ANIMAL, (String)null), 
    PUFFERFISH((EntityType)EntityTypes1_21_2.ABSTRACT_FISH), 
    TADPOLE((EntityType)EntityTypes1_21_2.ABSTRACT_FISH), 
    ABSTRACT_SCHOOLING_FISH((EntityType)EntityTypes1_21_2.ABSTRACT_FISH, (String)null), 
    COD((EntityType)EntityTypes1_21_2.ABSTRACT_SCHOOLING_FISH), 
    SALMON((EntityType)EntityTypes1_21_2.ABSTRACT_SCHOOLING_FISH), 
    TROPICAL_FISH((EntityType)EntityTypes1_21_2.ABSTRACT_SCHOOLING_FISH), 
    ABSTRACT_RAIDER((EntityType)EntityTypes1_21_2.ABSTRACT_MONSTER, (String)null), 
    WITCH((EntityType)EntityTypes1_21_2.ABSTRACT_RAIDER), 
    RAVAGER((EntityType)EntityTypes1_21_2.ABSTRACT_RAIDER), 
    ABSTRACT_ILLAGER((EntityType)EntityTypes1_21_2.ABSTRACT_RAIDER, (String)null), 
    SPELLCASTER_ILLAGER((EntityType)EntityTypes1_21_2.ABSTRACT_ILLAGER, (String)null), 
    VINDICATOR((EntityType)EntityTypes1_21_2.ABSTRACT_ILLAGER), 
    PILLAGER((EntityType)EntityTypes1_21_2.ABSTRACT_ILLAGER), 
    EVOKER((EntityType)EntityTypes1_21_2.SPELLCASTER_ILLAGER), 
    ILLUSIONER((EntityType)EntityTypes1_21_2.SPELLCASTER_ILLAGER);
    
    private static final EntityType[] TYPES;
    private final EntityType parent;
    private final String identifier;
    private int id;
    
    private EntityTypes1_21_2(final EntityType parent) {
        this.id = -1;
        this.parent = parent;
        this.identifier = Key.namespaced(this.name().toLowerCase(Locale.ROOT));
    }
    
    private EntityTypes1_21_2(final EntityType parent, final String identifier) {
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
        return EntityTypeUtil.getTypeFromId(EntityTypes1_21_2.TYPES, typeId, EntityTypes1_21_2.PIG);
    }
    
    public static void initialize(final Protocol<?, ?, ?, ?> protocol) {
        EntityTypeUtil.initialize(values(), EntityTypes1_21_2.TYPES, protocol, (type, id) -> type.id = id);
    }
    
    static {
        TYPES = EntityTypeUtil.createSizedArray(values());
    }
}
