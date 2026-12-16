// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Util;

import java.util.HashMap;
import org.bukkit.Material;
import org.bukkit.entity.ArmorStand;
import com.MobFarmManager.Zrips.MFM;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Guardian;
import org.bukkit.entity.Skeleton;
import org.bukkit.entity.Zombie;
import org.bukkit.entity.Ambient;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Monster;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.entity.Entity;

public class Util
{
    public static String getCustomName(final Entity entity) {
        if (Version.isCurrentEqualOrHigher(Version.v1_8_R1)) {
            return entity.getCustomName();
        }
        if (entity instanceof Monster) {
            return ((Monster)entity).getCustomName();
        }
        if (entity instanceof Animals) {
            return ((Animals)entity).getCustomName();
        }
        if (entity instanceof Ambient) {
            return ((Ambient)entity).getCustomName();
        }
        return null;
    }
    
    public static String getFullName(final Entity entity) {
        if (Version.isCurrentEqualOrHigher(Version.v1_11_R1)) {
            return entity.getType().name();
        }
        String s = entity.getType().name();
        final String string;
        switch (string = entity.getType().toString()) {
            case "ZOMBIE": {
                if (Version.isCurrentEqualOrHigher(Version.v1_10_R1) && ((Zombie)entity).getVillagerProfession().toString().equals("HUSK")) {
                    s = String.valueOf(s) + "_HUSK";
                    break;
                }
                break;
            }
            case "SKELETON": {
                final Skeleton skeleton = (Skeleton)entity;
                if (skeleton.getSkeletonType().toString().equals("WITHER")) {
                    s = String.valueOf(s) + "_WITHER";
                    break;
                }
                if (skeleton.getSkeletonType().toString().equals("STRAY")) {
                    s = String.valueOf(s) + "_STRAY";
                    break;
                }
                break;
            }
            case "GUARDIAN": {
                if (((Guardian)entity).isElder()) {
                    s = String.valueOf(s) + "_ELDER";
                    break;
                }
                break;
            }
            case "HORSE": {
                final Horse horse = (Horse)entity;
                if (horse.getVariant().toString().equals("UNDEAD_HORSE")) {
                    s = String.valueOf(s) + "_ZOMBIE";
                    break;
                }
                if (horse.getVariant().toString().equals("SKELETON_HORSE")) {
                    s = String.valueOf(s) + "_SKELETON";
                    break;
                }
                break;
            }
            default:
                break;
        }
        return s;
    }
    
    public static int getDefaultLimit(final EntityType entityType) {
        int n = -1;
        final String string;
        switch ((string = entityType.toString()).hashCode()) {
            case -2125864634: {
                if (!string.equals("VILLAGER")) {
                    return n;
                }
                return 20;
            }
            case -1975104561: {
                if (!string.equals("ENDER_PEARL")) {
                    return n;
                }
                break;
            }
            case -1969257312: {
                if (!string.equals("OCELOT")) {
                    return n;
                }
                return 20;
            }
            case -1942082154: {
                if (!string.equals("PARROT")) {
                    return n;
                }
                break;
            }
            case -1935027645: {
                if (!string.equals("PIGLIN")) {
                    return n;
                }
                return 20;
            }
            case -1847105819: {
                if (!string.equals("SILVERFISH")) {
                    return n;
                }
                return 30;
            }
            case -1842623771: {
                if (!string.equals("SPIDER")) {
                    return n;
                }
                return 30;
            }
            case -1781303918: {
                if (!string.equals("ENDERMAN")) {
                    return n;
                }
                return 30;
            }
            case -1734240269: {
                if (!string.equals("WITHER")) {
                    return n;
                }
                break;
            }
            case -1643195009: {
                if (!string.equals("ZOGLIN")) {
                    return n;
                }
                return 20;
            }
            case -1643025882: {
                if (!string.equals("ZOMBIE")) {
                    return n;
                }
                return 30;
            }
            case -1484593075: {
                if (!string.equals("SKELETON")) {
                    return n;
                }
                return 30;
            }
            case -1430253686: {
                if (!string.equals("ENDER_DRAGON")) {
                    return n;
                }
                n = 5;
                return n;
            }
            case -1385440745: {
                if (!string.equals("PIG_ZOMBIE")) {
                    return n;
                }
                return 30;
            }
            case -1337905961: {
                if (!string.equals("SNOWMAN")) {
                    return n;
                }
                return 20;
            }
            case -1163786087: {
                if (!string.equals("STRIDER")) {
                    return n;
                }
                return 20;
            }
            case -1023865567: {
                if (!string.equals("ZOMBIFIED_PIGLIN")) {
                    return n;
                }
                return 20;
            }
            case -875444988: {
                if (!string.equals("MUSHROOM_COW")) {
                    return n;
                }
                return 20;
            }
            case -562844383: {
                if (!string.equals("ITEM_FRAME")) {
                    return n;
                }
                return 30;
            }
            case -291037131: {
                if (!string.equals("POLAR_BEAR")) {
                    return n;
                }
                break;
            }
            case -106320427: {
                if (!string.equals("IRON_GOLEM")) {
                    return n;
                }
                return 20;
            }
            case 65525: {
                if (!string.equals("BAT")) {
                    return n;
                }
                return 20;
            }
            case 65634: {
                if (!string.equals("BEE")) {
                    return n;
                }
                return 20;
            }
            case 66923: {
                if (!string.equals("COW")) {
                    return n;
                }
                return 20;
            }
            case 79214: {
                if (!string.equals("PIG")) {
                    return n;
                }
                return 20;
            }
            case 2044224: {
                if (!string.equals("BOAT")) {
                    return n;
                }
                break;
            }
            case 2193179: {
                if (!string.equals("GOAT")) {
                    return n;
                }
                return 20;
            }
            case 2670162: {
                if (!string.equals("WOLF")) {
                    return n;
                }
                return 20;
            }
            case 13282263: {
                if (!string.equals("CAVE_SPIDER")) {
                    return n;
                }
                return 30;
            }
            case 62553065: {
                if (!string.equals("ARROW")) {
                    return n;
                }
                break;
            }
            case 63281826: {
                if (!string.equals("BLAZE")) {
                    return n;
                }
                return 30;
            }
            case 67780065: {
                if (!string.equals("GHAST")) {
                    return n;
                }
                return 30;
            }
            case 67809701: {
                if (!string.equals("GIANT")) {
                    return n;
                }
                return 20;
            }
            case 68928445: {
                if (!string.equals("HORSE")) {
                    return n;
                }
                return 20;
            }
            case 78865723: {
                if (!string.equals("SHEEP")) {
                    return n;
                }
                return 20;
            }
            case 78988968: {
                if (!string.equals("SLIME")) {
                    return n;
                }
                return 30;
            }
            case 79149330: {
                if (!string.equals("SQUID")) {
                    return n;
                }
                return 20;
            }
            case 82603943: {
                if (!string.equals("WITCH")) {
                    return n;
                }
                return 20;
            }
            case 152863283: {
                if (!string.equals("AXOLOTL")) {
                    return n;
                }
                return 20;
            }
            case 219275573: {
                if (!string.equals("FIREBALL")) {
                    return n;
                }
                break;
            }
            case 219914823: {
                if (!string.equals("FIREWORK")) {
                    return n;
                }
                break;
            }
            case 614161333: {
                if (!string.equals("ENDERMITE")) {
                    return n;
                }
                return 30;
            }
            case 1282404205: {
                if (!string.equals("MAGMA_CUBE")) {
                    return n;
                }
                return 20;
            }
            case 1295910038: {
                if (!string.equals("ARMOR_STAND")) {
                    return n;
                }
                break;
            }
            case 1463990677: {
                if (!string.equals("CHICKEN")) {
                    return n;
                }
                return 20;
            }
            case 1746652494: {
                if (!string.equals("CREEPER")) {
                    return n;
                }
                return 30;
            }
            case 1950247904: {
                if (!string.equals("GLOW_SQUID")) {
                    return n;
                }
                return 20;
            }
            case 2041798783: {
                if (!string.equals("ENDER_CRYSTAL")) {
                    return n;
                }
                break;
            }
            case 2136447569: {
                if (!string.equals("HOGLIN")) {
                    return n;
                }
                return 20;
            }
        }
        n = 10;
        return n;
        n = 20;
        return n;
        n = 30;
        return n;
    }
    
    public static boolean ignoreArmorStand(final Entity entity) {
        if (Version.isCurrentEqualOrLower(Version.v1_7_R4)) {
            return false;
        }
        if (MFM.getInstance().getConfigManager().isIgnoreFullArmorStands() && entity.getType() == EntityType.ARMOR_STAND) {
            final ArmorStand armorStand = (ArmorStand)entity;
            if (armorStand.getEquipment().getLeggings().getType() != Material.AIR || armorStand.getEquipment().getBoots().getType() != Material.AIR || armorStand.getEquipment().getChestplate().getType() != Material.AIR || armorStand.getEquipment().getHelmet().getType() != Material.AIR || (Version.isCurrentEqualOrHigher(Version.v1_9_R1) && (armorStand.getEquipment().getItemInHand().getType() != Material.AIR || armorStand.getEquipment().getItemInOffHand().getType() != Material.AIR)) || (Version.isCurrentEqual(Version.v1_8_R1) && armorStand.getEquipment().getItemInHand().getType() != Material.AIR)) {
                return true;
            }
        }
        return false;
    }
    
    public static HashMap<String, Integer> getExtraMobs() {
        final HashMap hashMap = new HashMap();
        if (Version.isCurrentEqual(Version.v1_7_R4)) {
            hashMap.put("HORSE_SKELETON", 10);
            hashMap.put("HORSE_ZOMBIE", 10);
            hashMap.put("SKELETON_WITHER", 10);
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_8_R1) && Version.isCurrentEqualOrLower(Version.v1_10_R1)) {
            hashMap.put("SKELETON_HORSE", 10);
            hashMap.put("ZOMBIE_HORSE", 10);
            hashMap.put("WITHER_SKELETON", 10);
            hashMap.put("ELDER_GUARDIAN", 10);
        }
        if (Version.isCurrentEqual(Version.v1_10_R1)) {
            hashMap.put("SKELETON_STRAY", 20);
            hashMap.put("ZOMBIE_HUSK", 20);
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_11_R1)) {
            hashMap.put("SKELETON_HORSE", 10);
            hashMap.put("ZOMBIE_HORSE", 10);
            hashMap.put("WITHER_SKELETON", 10);
            hashMap.put("ELDER_GUARDIAN", 10);
            hashMap.put("STRAY", 20);
            hashMap.put("HUSK", 20);
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            hashMap.put("DOLPHIN", 10);
            hashMap.put("DROWNED", 10);
            hashMap.put("COD", 20);
            hashMap.put("SALMON", 20);
            hashMap.put("PUFFERFISH", 20);
            hashMap.put("TROPICAL_FISH", 20);
            hashMap.put("PHANTOM", 20);
            hashMap.put("TURTLE", 20);
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_14_R1)) {
            hashMap.put("FOX", 10);
            hashMap.put("PANDA", 20);
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_15_R1)) {
            hashMap.put("BEE", 20);
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
            hashMap.put("AXOLOTL", 20);
            hashMap.put("GLOW_SQUID", 10);
            hashMap.put("GOAT", 20);
        }
        return hashMap;
    }
}
