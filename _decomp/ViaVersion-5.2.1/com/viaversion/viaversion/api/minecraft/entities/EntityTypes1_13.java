// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.entities;

import java.util.HashMap;
import java.util.Map;

public class EntityTypes1_13
{
    public static EntityType getTypeFromId(final int typeId, final boolean object) {
        EntityType type;
        if (object) {
            type = ObjectType.getEntityType(typeId);
        }
        else {
            type = EntityType.findById(typeId);
        }
        return type;
    }
    
    public enum EntityType implements com.viaversion.viaversion.api.minecraft.entities.EntityType
    {
        ENTITY, 
        AREA_EFFECT_CLOUD(0, EntityType.ENTITY), 
        END_CRYSTAL(16, EntityType.ENTITY), 
        EVOKER_FANGS(20, EntityType.ENTITY), 
        EXPERIENCE_ORB(22, EntityType.ENTITY), 
        EYE_OF_ENDER(23, EntityType.ENTITY), 
        FALLING_BLOCK(24, EntityType.ENTITY), 
        ITEM(32, EntityType.ENTITY), 
        TNT(55, EntityType.ENTITY), 
        LIGHTNING_BOLT(91, EntityType.ENTITY), 
        HANGING_ENTITY(EntityType.ENTITY), 
        LEASH_KNOT(35, EntityType.HANGING_ENTITY), 
        ITEM_FRAME(33, EntityType.HANGING_ENTITY), 
        PAINTING(49, EntityType.HANGING_ENTITY), 
        PROJECTILE(EntityType.ENTITY), 
        FIREWORK_ROCKET(25, EntityType.ENTITY), 
        LLAMA_SPIT(37, EntityType.ENTITY), 
        SHULKER_BULLET(60, EntityType.ENTITY), 
        SNOWBALL(67, EntityType.PROJECTILE), 
        ENDER_PEARL(75, EntityType.PROJECTILE), 
        EGG(74, EntityType.PROJECTILE), 
        EXPERIENCE_BOTTLE(76, EntityType.PROJECTILE), 
        POTION(77, EntityType.PROJECTILE), 
        FISHING_BOBBER(93, EntityType.ENTITY), 
        ABSTRACT_ARROW(EntityType.ENTITY), 
        ARROW(2, EntityType.ABSTRACT_ARROW), 
        SPECTRAL_ARROW(68, EntityType.ABSTRACT_ARROW), 
        TRIDENT(94, EntityType.ABSTRACT_ARROW), 
        HURTING_PROJECTILE(EntityType.ENTITY), 
        DRAGON_FIREBALL(13, EntityType.HURTING_PROJECTILE), 
        FIREBALL(34, EntityType.HURTING_PROJECTILE), 
        SMALL_FIREBALL(65, EntityType.HURTING_PROJECTILE), 
        WITHER_SKULL(85, EntityType.HURTING_PROJECTILE), 
        BOAT(5, EntityType.ENTITY), 
        ABSTRACT_MINECART(EntityType.ENTITY), 
        MINECART(39, EntityType.ABSTRACT_MINECART), 
        FURNACE_MINECART(42, EntityType.ABSTRACT_MINECART), 
        COMMAND_BLOCK_MINECART(41, EntityType.ABSTRACT_MINECART), 
        TNT_MINECART(45, EntityType.ABSTRACT_MINECART), 
        SPAWNER_MINECART(44, EntityType.ABSTRACT_MINECART), 
        ABSTRACT_MINECART_CONTAINER(EntityType.ABSTRACT_MINECART), 
        CHEST_MINECART(40, EntityType.ABSTRACT_MINECART_CONTAINER), 
        HOPPER_MINECART(43, EntityType.ABSTRACT_MINECART_CONTAINER), 
        LIVING_ENTITY_BASE(EntityType.ENTITY), 
        ARMOR_STAND(1, EntityType.LIVING_ENTITY_BASE), 
        PLAYER(92, EntityType.LIVING_ENTITY_BASE), 
        LIVING_ENTITY(EntityType.LIVING_ENTITY_BASE), 
        ENDER_DRAGON(17, EntityType.LIVING_ENTITY), 
        ABSTRACT_CREATURE(EntityType.LIVING_ENTITY), 
        SLIME(64, EntityType.LIVING_ENTITY), 
        MAGMA_CUBE(38, EntityType.SLIME), 
        FLYING_MOB(EntityType.ABSTRACT_CREATURE), 
        GHAST(26, EntityType.FLYING_MOB), 
        PHANTOM(90, EntityType.FLYING_MOB), 
        AMBIENT_CREATURE(-1, EntityType.LIVING_ENTITY), 
        BAT(3, EntityType.AMBIENT_CREATURE), 
        ABSTRACT_GOLEM(EntityType.ABSTRACT_CREATURE), 
        SNOW_GOLEM(66, EntityType.ABSTRACT_GOLEM), 
        IRON_GOLEM(80, EntityType.ABSTRACT_GOLEM), 
        SHULKER(59, EntityType.ABSTRACT_GOLEM), 
        WATER_ANIMAL(EntityType.ABSTRACT_CREATURE), 
        SQUID(70, EntityType.WATER_ANIMAL), 
        DOLPHIN(12, EntityType.WATER_ANIMAL), 
        ABSTRACT_FISH(EntityType.WATER_ANIMAL), 
        COD(8, EntityType.ABSTRACT_FISH), 
        PUFFERFISH(52, EntityType.ABSTRACT_FISH), 
        SALMON(57, EntityType.ABSTRACT_FISH), 
        TROPICAL_FISH(72, EntityType.ABSTRACT_FISH), 
        ABSTRACT_AGEABLE(EntityType.ABSTRACT_CREATURE), 
        VILLAGER(79, EntityType.ABSTRACT_AGEABLE), 
        ABSTRACT_ANIMAL(EntityType.ABSTRACT_AGEABLE), 
        CHICKEN(7, EntityType.ABSTRACT_ANIMAL), 
        COW(9, EntityType.ABSTRACT_ANIMAL), 
        MOOSHROOM(47, EntityType.COW), 
        PIG(51, EntityType.ABSTRACT_ANIMAL), 
        POLAR_BEAR(54, EntityType.ABSTRACT_ANIMAL), 
        RABBIT(56, EntityType.ABSTRACT_ANIMAL), 
        SHEEP(58, EntityType.ABSTRACT_ANIMAL), 
        TURTLE(73, EntityType.ABSTRACT_ANIMAL), 
        TAMABLE_ANIMAL(EntityType.ABSTRACT_ANIMAL), 
        OCELOT(48, EntityType.TAMABLE_ANIMAL), 
        WOLF(86, EntityType.TAMABLE_ANIMAL), 
        ABSTRACT_SHOULDER_RIDING(EntityType.TAMABLE_ANIMAL), 
        PARROT(50, EntityType.ABSTRACT_SHOULDER_RIDING), 
        ABSTRACT_HORSE(EntityType.ABSTRACT_ANIMAL), 
        HORSE(29, EntityType.ABSTRACT_HORSE), 
        SKELETON_HORSE(63, EntityType.ABSTRACT_HORSE), 
        ZOMBIE_HORSE(88, EntityType.ABSTRACT_HORSE), 
        CHESTED_HORSE(EntityType.ABSTRACT_HORSE), 
        DONKEY(11, EntityType.CHESTED_HORSE), 
        MULE(46, EntityType.CHESTED_HORSE), 
        LLAMA(36, EntityType.CHESTED_HORSE), 
        ABSTRACT_MONSTER(EntityType.ABSTRACT_CREATURE), 
        BLAZE(4, EntityType.ABSTRACT_MONSTER), 
        CREEPER(10, EntityType.ABSTRACT_MONSTER), 
        ENDERMITE(19, EntityType.ABSTRACT_MONSTER), 
        ENDERMAN(18, EntityType.ABSTRACT_MONSTER), 
        GIANT(27, EntityType.ABSTRACT_MONSTER), 
        SILVERFISH(61, EntityType.ABSTRACT_MONSTER), 
        VEX(78, EntityType.ABSTRACT_MONSTER), 
        WITCH(82, EntityType.ABSTRACT_MONSTER), 
        WITHER(83, EntityType.ABSTRACT_MONSTER), 
        ABSTRACT_SKELETON(EntityType.ABSTRACT_MONSTER), 
        SKELETON(62, EntityType.ABSTRACT_SKELETON), 
        STRAY(71, EntityType.ABSTRACT_SKELETON), 
        WITHER_SKELETON(84, EntityType.ABSTRACT_SKELETON), 
        ZOMBIE(87, EntityType.ABSTRACT_MONSTER), 
        DROWNED(14, EntityType.ZOMBIE), 
        HUSK(30, EntityType.ZOMBIE), 
        ZOMBIE_PIGMAN(53, EntityType.ZOMBIE), 
        ZOMBIE_VILLAGER(89, EntityType.ZOMBIE), 
        GUARDIAN(28, EntityType.ABSTRACT_MONSTER), 
        ELDER_GUARDIAN(15, EntityType.GUARDIAN), 
        SPIDER(69, EntityType.ABSTRACT_MONSTER), 
        CAVE_SPIDER(6, EntityType.SPIDER), 
        ABSTRACT_ILLAGER(EntityType.ABSTRACT_MONSTER), 
        SPELLCASTER_ILLAGER(EntityType.ABSTRACT_ILLAGER), 
        VINDICATOR(81, EntityType.ABSTRACT_ILLAGER), 
        EVOKER(21, EntityType.SPELLCASTER_ILLAGER), 
        ILLUSIONER(31, EntityType.SPELLCASTER_ILLAGER);
        
        private static final Map<Integer, EntityType> TYPES;
        private final int id;
        private final EntityType parent;
        
        private EntityType() {
            this.id = -1;
            this.parent = null;
        }
        
        private EntityType(final EntityType parent) {
            this.id = -1;
            this.parent = parent;
        }
        
        private EntityType(final int id, final EntityType parent) {
            this.id = id;
            this.parent = parent;
        }
        
        @Override
        public int getId() {
            return this.id;
        }
        
        @Override
        public EntityType getParent() {
            return this.parent;
        }
        
        @Override
        public String identifier() {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean isAbstractType() {
            return this.id != -1;
        }
        
        public static EntityType findById(final int id) {
            if (id == -1) {
                return null;
            }
            return EntityType.TYPES.get(id);
        }
        
        static {
            TYPES = new HashMap<Integer, EntityType>();
            for (final EntityType type : values()) {
                EntityType.TYPES.put(type.id, type);
            }
        }
    }
    
    public enum ObjectType implements com.viaversion.viaversion.api.minecraft.entities.ObjectType
    {
        BOAT(1, EntityType.BOAT), 
        ITEM(2, EntityType.ITEM), 
        AREA_EFFECT_CLOUD(3, EntityType.AREA_EFFECT_CLOUD), 
        MINECART(10, EntityType.MINECART), 
        TNT_PRIMED(50, EntityType.TNT), 
        ENDER_CRYSTAL(51, EntityType.END_CRYSTAL), 
        TIPPED_ARROW(60, EntityType.ARROW), 
        SNOWBALL(61, EntityType.SNOWBALL), 
        EGG(62, EntityType.EGG), 
        FIREBALL(63, EntityType.FIREBALL), 
        SMALL_FIREBALL(64, EntityType.SMALL_FIREBALL), 
        ENDER_PEARL(65, EntityType.ENDER_PEARL), 
        WITHER_SKULL(66, EntityType.WITHER_SKULL), 
        SHULKER_BULLET(67, EntityType.SHULKER_BULLET), 
        LLAMA_SPIT(68, EntityType.LLAMA_SPIT), 
        FALLING_BLOCK(70, EntityType.FALLING_BLOCK), 
        ITEM_FRAME(71, EntityType.ITEM_FRAME), 
        EYE_OF_ENDER(72, EntityType.EYE_OF_ENDER), 
        POTION(73, EntityType.POTION), 
        EXPERIENCE_BOTTLE(75, EntityType.EXPERIENCE_BOTTLE), 
        FIREWORK_ROCKET(76, EntityType.FIREWORK_ROCKET), 
        LEASH(77, EntityType.LEASH_KNOT), 
        ARMOR_STAND(78, EntityType.ARMOR_STAND), 
        EVOKER_FANGS(79, EntityType.EVOKER_FANGS), 
        FISHIHNG_HOOK(90, EntityType.FISHING_BOBBER), 
        SPECTRAL_ARROW(91, EntityType.SPECTRAL_ARROW), 
        DRAGON_FIREBALL(93, EntityType.DRAGON_FIREBALL), 
        TRIDENT(94, EntityType.TRIDENT);
        
        private static final Map<Integer, ObjectType> TYPES;
        private final int id;
        private final EntityType type;
        
        private ObjectType(final int id, final EntityType type) {
            this.id = id;
            this.type = type;
        }
        
        @Override
        public int getId() {
            return this.id;
        }
        
        @Override
        public EntityType getType() {
            return this.type;
        }
        
        public static ObjectType findById(final int id) {
            if (id == -1) {
                return null;
            }
            return ObjectType.TYPES.get(id);
        }
        
        public static EntityType getEntityType(final int id) {
            final ObjectType objectType = findById(id);
            return (objectType != null) ? objectType.type : null;
        }
        
        static {
            TYPES = new HashMap<Integer, ObjectType>();
            for (final ObjectType type : values()) {
                ObjectType.TYPES.put(type.id, type);
            }
        }
    }
}
