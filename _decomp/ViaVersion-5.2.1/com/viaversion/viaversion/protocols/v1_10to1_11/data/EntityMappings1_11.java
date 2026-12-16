// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_10to1_11.data;

import com.google.common.collect.HashBiMap;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.util.Key;
import com.google.common.collect.BiMap;

public class EntityMappings1_11
{
    private static final BiMap<String, String> oldToNewNames;
    
    private static void rewrite(final String oldName, final String newName) {
        EntityMappings1_11.oldToNewNames.put((Object)oldName, (Object)Key.namespaced(newName));
    }
    
    public static void toClient(final CompoundTag tag) {
        toClient(tag, false);
    }
    
    public static void toClient(final CompoundTag tag, final boolean backwards) {
        final StringTag idTag = tag.getStringTag("id");
        if (idTag != null) {
            final String newName = (String)(backwards ? EntityMappings1_11.oldToNewNames.inverse().get((Object)idTag.getValue()) : ((String)EntityMappings1_11.oldToNewNames.get((Object)idTag.getValue())));
            if (newName != null) {
                idTag.setValue(newName);
            }
        }
    }
    
    public static void toClientSpawner(final CompoundTag tag) {
        toClientSpawner(tag, false);
    }
    
    public static void toClientSpawner(final CompoundTag tag, final boolean backwards) {
        if (tag == null) {
            return;
        }
        final CompoundTag spawnDataTag = tag.getCompoundTag("SpawnData");
        if (spawnDataTag != null) {
            toClient(spawnDataTag, backwards);
        }
    }
    
    public static void toClientItem(final Item item) {
        toClientItem(item, false);
    }
    
    public static void toClientItem(final Item item, final boolean backwards) {
        if (hasEntityTag(item)) {
            toClient(item.tag().getCompoundTag("EntityTag"), backwards);
        }
    }
    
    public static void toServerItem(final Item item) {
        toServerItem(item, false);
    }
    
    public static void toServerItem(final Item item, final boolean backwards) {
        if (!hasEntityTag(item)) {
            return;
        }
        final CompoundTag entityTag = item.tag().getCompoundTag("EntityTag");
        final StringTag idTag = entityTag.getStringTag("id");
        if (idTag != null) {
            final String newName = (String)(backwards ? EntityMappings1_11.oldToNewNames.get((Object)idTag.getValue()) : ((String)EntityMappings1_11.oldToNewNames.inverse().get((Object)idTag.getValue())));
            if (newName != null) {
                idTag.setValue(newName);
            }
        }
    }
    
    private static boolean hasEntityTag(final Item item) {
        if (item == null || item.identifier() != 383) {
            return false;
        }
        final CompoundTag tag = item.tag();
        if (tag == null) {
            return false;
        }
        final CompoundTag entityTag = tag.getCompoundTag("EntityTag");
        return entityTag != null && entityTag.getStringTag("id") != null;
    }
    
    static {
        oldToNewNames = (BiMap)HashBiMap.create();
        rewrite("AreaEffectCloud", "area_effect_cloud");
        rewrite("ArmorStand", "armor_stand");
        rewrite("Arrow", "arrow");
        rewrite("Bat", "bat");
        rewrite("Blaze", "blaze");
        rewrite("Boat", "boat");
        rewrite("CaveSpider", "cave_spider");
        rewrite("Chicken", "chicken");
        rewrite("Cow", "cow");
        rewrite("Creeper", "creeper");
        rewrite("Donkey", "donkey");
        rewrite("DragonFireball", "dragon_fireball");
        rewrite("ElderGuardian", "elder_guardian");
        rewrite("EnderCrystal", "ender_crystal");
        rewrite("EnderDragon", "ender_dragon");
        rewrite("Enderman", "enderman");
        rewrite("Endermite", "endermite");
        rewrite("EntityHorse", "horse");
        rewrite("EyeOfEnderSignal", "eye_of_ender_signal");
        rewrite("FallingSand", "falling_block");
        rewrite("Fireball", "fireball");
        rewrite("FireworksRocketEntity", "fireworks_rocket");
        rewrite("Ghast", "ghast");
        rewrite("Giant", "giant");
        rewrite("Guardian", "guardian");
        rewrite("Husk", "husk");
        rewrite("Item", "item");
        rewrite("ItemFrame", "item_frame");
        rewrite("LavaSlime", "magma_cube");
        rewrite("LeashKnot", "leash_knot");
        rewrite("MinecartChest", "chest_minecart");
        rewrite("MinecartCommandBlock", "commandblock_minecart");
        rewrite("MinecartFurnace", "furnace_minecart");
        rewrite("MinecartHopper", "hopper_minecart");
        rewrite("MinecartRideable", "minecart");
        rewrite("MinecartSpawner", "spawner_minecart");
        rewrite("MinecartTNT", "tnt_minecart");
        rewrite("Mule", "mule");
        rewrite("MushroomCow", "mooshroom");
        rewrite("Ozelot", "ocelot");
        rewrite("Painting", "painting");
        rewrite("Pig", "pig");
        rewrite("PigZombie", "zombie_pigman");
        rewrite("PolarBear", "polar_bear");
        rewrite("PrimedTnt", "tnt");
        rewrite("Rabbit", "rabbit");
        rewrite("Sheep", "sheep");
        rewrite("Shulker", "shulker");
        rewrite("ShulkerBullet", "shulker_bullet");
        rewrite("Silverfish", "silverfish");
        rewrite("Skeleton", "skeleton");
        rewrite("SkeletonHorse", "skeleton_horse");
        rewrite("Slime", "slime");
        rewrite("SmallFireball", "small_fireball");
        rewrite("Snowball", "snowball");
        rewrite("SnowMan", "snowman");
        rewrite("SpectralArrow", "spectral_arrow");
        rewrite("Spider", "spider");
        rewrite("Squid", "squid");
        rewrite("Stray", "stray");
        rewrite("ThrownEgg", "egg");
        rewrite("ThrownEnderpearl", "ender_pearl");
        rewrite("ThrownExpBottle", "xp_bottle");
        rewrite("ThrownPotion", "potion");
        rewrite("Villager", "villager");
        rewrite("VillagerGolem", "villager_golem");
        rewrite("Witch", "witch");
        rewrite("WitherBoss", "wither");
        rewrite("WitherSkeleton", "wither_skeleton");
        rewrite("WitherSkull", "wither_skull");
        rewrite("Wolf", "wolf");
        rewrite("XPOrb", "xp_orb");
        rewrite("Zombie", "zombie");
        rewrite("ZombieHorse", "zombie_horse");
        rewrite("ZombieVillager", "zombie_villager");
    }
}
