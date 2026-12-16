// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.entities;

import java.util.HashMap;
import java.util.Map;

public class EntityTypes1_12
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
        AREA_EFFECT_CLOUD(3, EntityType.ENTITY), 
        END_CRYSTAL(200, EntityType.ENTITY), 
        EVOKER_FANGS(33, EntityType.ENTITY), 
        EXPERIENCE_ORB(2, EntityType.ENTITY), 
        EYE_OF_ENDER(15, EntityType.ENTITY), 
        FALLING_BLOCK(21, EntityType.ENTITY), 
        ITEM(1, EntityType.ENTITY), 
        TNT(20, EntityType.ENTITY), 
        LIGHTNING_BOLT(EntityType.ENTITY), 
        HANGING_ENTITY(EntityType.ENTITY), 
        LEASH_KNOT(8, EntityType.HANGING_ENTITY), 
        ITEM_FRAME(18, EntityType.HANGING_ENTITY), 
        PAINTING(9, EntityType.HANGING_ENTITY), 
        PROJECTILE(EntityType.ENTITY), 
        FIREWORK_ROCKET(22, EntityType.ENTITY), 
        LLAMA_SPIT(104, EntityType.ENTITY), 
        SHULKER_BULLET(25, EntityType.ENTITY), 
        SNOWBALL(11, EntityType.PROJECTILE), 
        ENDER_PEARL(14, EntityType.PROJECTILE), 
        EGG(7, EntityType.PROJECTILE), 
        EXPERIENCE_BOTTLE(17, EntityType.PROJECTILE), 
        POTION(16, EntityType.PROJECTILE), 
        FISHING_HOOK(EntityType.ENTITY), 
        ABSTRACT_ARROW(EntityType.ENTITY), 
        ARROW(10, EntityType.ABSTRACT_ARROW), 
        SPECTRAL_ARROW(24, EntityType.ABSTRACT_ARROW), 
        HURTING_PROJECTILE(EntityType.ENTITY), 
        DRAGON_FIREBALL(26, EntityType.HURTING_PROJECTILE), 
        FIREBALL(12, EntityType.HURTING_PROJECTILE), 
        SMALL_FIREBALL(13, EntityType.HURTING_PROJECTILE), 
        WITHER_SKULL(19, EntityType.HURTING_PROJECTILE), 
        BOAT(41, EntityType.ENTITY), 
        ABSTRACT_MINECART(EntityType.ENTITY), 
        MINECART(42, EntityType.ABSTRACT_MINECART), 
        FURNACE_MINECART(44, EntityType.ABSTRACT_MINECART), 
        COMMAND_BLOCK_MINECART(40, EntityType.ABSTRACT_MINECART), 
        TNT_MINECART(45, EntityType.ABSTRACT_MINECART), 
        SPAWNER_MINECART(47, EntityType.ABSTRACT_MINECART), 
        ABSTRACT_MINECART_CONTAINER(EntityType.ABSTRACT_MINECART), 
        CHEST_MINECART(43, EntityType.ABSTRACT_MINECART_CONTAINER), 
        HOPPER_MINECART(46, EntityType.ABSTRACT_MINECART_CONTAINER), 
        LIVING_ENTITY_BASE(EntityType.ENTITY), 
        ARMOR_STAND(30, EntityType.LIVING_ENTITY_BASE), 
        PLAYER(EntityType.LIVING_ENTITY_BASE), 
        LIVING_ENTITY(EntityType.LIVING_ENTITY_BASE), 
        ENDER_DRAGON(63, EntityType.LIVING_ENTITY), 
        ABSTRACT_CREATURE(EntityType.LIVING_ENTITY), 
        SLIME(55, EntityType.LIVING_ENTITY), 
        MAGMA_CUBE(62, EntityType.SLIME), 
        FLYING_MOB(EntityType.LIVING_ENTITY), 
        GHAST(56, EntityType.FLYING_MOB), 
        AMBIENT_CREATURE(EntityType.LIVING_ENTITY), 
        BAT(65, EntityType.AMBIENT_CREATURE), 
        ABSTRACT_GOLEM(EntityType.ABSTRACT_CREATURE), 
        SNOW_GOLEM(97, EntityType.ABSTRACT_GOLEM), 
        IRON_GOLEM(99, EntityType.ABSTRACT_GOLEM), 
        SHULKER(69, EntityType.ABSTRACT_GOLEM), 
        WATER_ANIMAL(EntityType.ABSTRACT_CREATURE), 
        SQUID(94, EntityType.WATER_ANIMAL), 
        ABSTRACT_AGEABLE(EntityType.ABSTRACT_CREATURE), 
        VILLAGER(120, EntityType.ABSTRACT_AGEABLE), 
        ABSTRACT_ANIMAL(EntityType.ABSTRACT_AGEABLE), 
        CHICKEN(93, EntityType.ABSTRACT_ANIMAL), 
        COW(92, EntityType.ABSTRACT_ANIMAL), 
        MOOSHROOM(96, EntityType.COW), 
        PIG(90, EntityType.ABSTRACT_ANIMAL), 
        POLAR_BEAR(102, EntityType.ABSTRACT_ANIMAL), 
        RABBIT(101, EntityType.ABSTRACT_ANIMAL), 
        SHEEP(91, EntityType.ABSTRACT_ANIMAL), 
        TAMABLE_ANIMAL(EntityType.ABSTRACT_ANIMAL), 
        OCELOT(98, EntityType.TAMABLE_ANIMAL), 
        WOLF(95, EntityType.TAMABLE_ANIMAL), 
        ABSTRACT_SHOULDER_RIDING(EntityType.TAMABLE_ANIMAL), 
        PARROT(105, EntityType.ABSTRACT_SHOULDER_RIDING), 
        ABSTRACT_HORSE(EntityType.ABSTRACT_ANIMAL), 
        HORSE(100, EntityType.ABSTRACT_HORSE), 
        SKELETON_HORSE(28, EntityType.ABSTRACT_HORSE), 
        ZOMBIE_HORSE(29, EntityType.ABSTRACT_HORSE), 
        CHESTED_HORSE(EntityType.ABSTRACT_HORSE), 
        DONKEY(31, EntityType.CHESTED_HORSE), 
        MULE(32, EntityType.CHESTED_HORSE), 
        LLAMA(103, EntityType.CHESTED_HORSE), 
        ABSTRACT_MONSTER(EntityType.ABSTRACT_CREATURE), 
        BLAZE(61, EntityType.ABSTRACT_MONSTER), 
        CREEPER(50, EntityType.ABSTRACT_MONSTER), 
        ENDERMITE(67, EntityType.ABSTRACT_MONSTER), 
        ENDERMAN(58, EntityType.ABSTRACT_MONSTER), 
        GIANT(53, EntityType.ABSTRACT_MONSTER), 
        SILVERFISH(60, EntityType.ABSTRACT_MONSTER), 
        VEX(35, EntityType.ABSTRACT_MONSTER), 
        WITCH(66, EntityType.ABSTRACT_MONSTER), 
        WITHER(64, EntityType.ABSTRACT_MONSTER), 
        ABSTRACT_SKELETON(EntityType.ABSTRACT_MONSTER), 
        SKELETON(51, EntityType.ABSTRACT_SKELETON), 
        STRAY(6, EntityType.ABSTRACT_SKELETON), 
        WITHER_SKELETON(5, EntityType.ABSTRACT_SKELETON), 
        ZOMBIE(54, EntityType.ABSTRACT_MONSTER), 
        HUSK(23, EntityType.ZOMBIE), 
        ZOMBIE_PIGMEN(57, EntityType.ZOMBIE), 
        ZOMBIE_VILLAGER(27, EntityType.ZOMBIE), 
        GUARDIAN(68, EntityType.ABSTRACT_MONSTER), 
        ELDER_GUARDIAN(4, EntityType.GUARDIAN), 
        SPIDER(52, EntityType.ABSTRACT_MONSTER), 
        CAVE_SPIDER(59, EntityType.ABSTRACT_MONSTER), 
        ABSTRACT_ILLAGER(EntityType.ABSTRACT_MONSTER), 
        SPELLCASTER_ILLAGER(EntityType.ABSTRACT_ILLAGER), 
        VINDICATOR(36, EntityType.ABSTRACT_ILLAGER), 
        EVOKER(34, EntityType.SPELLCASTER_ILLAGER), 
        ILLUSIONER(37, EntityType.SPELLCASTER_ILLAGER);
        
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
        FISHIHNG_HOOK(90, EntityType.FISHING_HOOK), 
        SPECTRAL_ARROW(91, EntityType.SPECTRAL_ARROW), 
        DRAGON_FIREBALL(93, EntityType.DRAGON_FIREBALL);
        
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
