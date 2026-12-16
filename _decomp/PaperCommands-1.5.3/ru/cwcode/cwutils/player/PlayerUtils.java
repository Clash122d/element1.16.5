// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.player;

import org.bukkit.potion.PotionEffect;
import ru.cwcode.cwutils.entity.DamageCalculator;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.attribute.Attribute;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.BoundingBox;
import org.bukkit.Location;
import com.destroystokyo.paper.profile.ProfileProperty;
import com.destroystokyo.paper.profile.PlayerProfile;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.util.Vector;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.entity.Item;
import java.util.Collection;
import org.bukkit.entity.Entity;
import java.util.Comparator;
import java.util.Optional;
import java.util.ArrayList;
import org.bukkit.entity.LivingEntity;
import java.util.List;
import org.bukkit.Material;
import java.util.Iterator;
import java.util.HashMap;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;

public class PlayerUtils
{
    public static void safeGive(final Player player, final ItemStack item) {
        final HashMap<Integer, ItemStack> noSpace = player.getInventory().addItem(new ItemStack[] { item });
        for (final ItemStack toDrop : noSpace.values()) {
            player.getWorld().dropItem(player.getLocation(), toDrop);
        }
    }
    
    public static boolean removeItems(final Player player, final ItemStack itemStack, final int amount) {
        if (getItemAmount(player, itemStack) >= amount) {
            clearItemsForce(player, itemStack, amount);
            return true;
        }
        return false;
    }
    
    public static int getItemAmount(final Player player, final ItemStack itemStack) {
        int count = 0;
        for (int i = 0; i < player.getInventory().getSize(); ++i) {
            final ItemStack stack = player.getInventory().getItem(i);
            if (stack != null) {
                if (itemStack.isSimilar(stack)) {
                    count += stack.getAmount();
                }
            }
        }
        return count;
    }
    
    public static void clearItemsForce(final Player player, final ItemStack itemStack, int amount) {
        for (int i = 0; i < player.getInventory().getSize(); ++i) {
            final ItemStack stack = player.getInventory().getItem(i);
            if (stack != null) {
                if (itemStack.isSimilar(stack)) {
                    if (stack.getAmount() == 0) {
                        break;
                    }
                    if (stack.getAmount() <= amount) {
                        amount -= stack.getAmount();
                        stack.setAmount(-1);
                    }
                    if (stack.getAmount() > amount) {
                        stack.setAmount(stack.getAmount() - amount);
                        amount = 0;
                    }
                }
            }
        }
    }
    
    public static boolean removeItems(final Player player, final Material material, final int amount) {
        if (getItemAmount(player, material) >= amount) {
            clearItemsForce(player, material, amount);
            return true;
        }
        return false;
    }
    
    public static int getItemAmount(final Player player, final Material material) {
        int count = 0;
        for (int i = 0; i < player.getInventory().getSize(); ++i) {
            final ItemStack stack = player.getInventory().getItem(i);
            if (stack != null) {
                if (stack.getType() == material) {
                    count += stack.getAmount();
                }
            }
        }
        return count;
    }
    
    public static void clearItemsForce(final Player player, final Material material, int amount) {
        for (int i = 0; i < player.getInventory().getSize(); ++i) {
            final ItemStack stack = player.getInventory().getItem(i);
            if (stack != null) {
                if (material == stack.getType()) {
                    if (stack.getAmount() == 0) {
                        break;
                    }
                    if (stack.getAmount() <= amount) {
                        amount -= stack.getAmount();
                        stack.setAmount(-1);
                    }
                    if (stack.getAmount() > amount) {
                        stack.setAmount(stack.getAmount() - amount);
                        amount = 0;
                    }
                }
            }
        }
    }
    
    public static List<LivingEntity> getNearbyLivingEntities(final Player player, final double radius) {
        final List<LivingEntity> list = new ArrayList<LivingEntity>();
        for (final LivingEntity x : player.getLocation().getNearbyLivingEntities(radius)) {
            if (!x.equals(player)) {
                list.add(x);
            }
        }
        return list;
    }
    
    public static Optional<LivingEntity> getNearbyLivingEntity(final Player player, final double radius) {
        boolean seen = false;
        LivingEntity best = null;
        final Comparator<LivingEntity> comparator = Comparator.comparingDouble(c -> player.getLocation().distance(c.getLocation()));
        for (final LivingEntity x : player.getLocation().getNearbyLivingEntities(radius)) {
            if (!x.equals(player) && (!seen || comparator.compare(x, best) < 0)) {
                seen = true;
                best = x;
            }
        }
        return seen ? Optional.of(best) : Optional.empty();
    }
    
    public static <T extends Entity> List<T> getNearbyEntities(final Class<T> type, final Player player, final double radius) {
        if (type == Player.class) {
            final List<Player> list = new ArrayList<Player>();
            for (final Player x : player.getWorld().getNearbyPlayers(player.getLocation(), radius)) {
                if (x != player) {
                    list.add(x);
                }
            }
            return (List<T>)list;
        }
        return new ArrayList<T>(player.getWorld().getNearbyEntitiesByType((Class)type, player.getLocation(), radius));
    }
    
    public static void pushItemToPlayer(final Player player, final Item item, final JavaPlugin plugin) {
        item.setVelocity(new Vector(0.0, 0.45, 0.0));
        Bukkit.getScheduler().runTaskLater((Plugin)plugin, () -> item.setVelocity(player.getLocation().add(0.0, 1.35, 0.0).subtract(item.getLocation()).toVector().normalize().multiply(0.65)), 5L);
    }
    
    public static String getTextureValue(final PlayerProfile playerProfile) {
        String value = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDVhZGI2ZmZhMmM1YzBlMzUwYzI4NDk5MTM4YTU1NjY0NDFkN2JjNTczZGUxOTg5ZmRlMjEyZmNiMTk2NjgyNiJ9fX0=";
        if (playerProfile != null) {
            for (final ProfileProperty profileProperty : playerProfile.getProperties()) {
                if (profileProperty.getName().equals("textures")) {
                    value = profileProperty.getValue();
                }
            }
        }
        return value;
    }
    
    public static void setMainItemCooldown(final Player player, final int ticks) {
        player.setCooldown(player.getInventory().getItemInMainHand().getType(), ticks);
    }
    
    public static boolean isMainItemCooldown(final Player player) {
        return player.hasCooldown(player.getInventory().getItemInMainHand().getType());
    }
    
    public static boolean isTargeting(final Player player, final Location target, final double expand, final double distance) {
        final Location eyeLocation = player.getEyeLocation();
        final BoundingBox boundingBox = new BoundingBox(target.getX(), target.getY(), target.getZ(), target.getX(), target.getY(), target.getZ());
        boundingBox.expand(expand);
        final RayTraceResult rayTraceResult = boundingBox.rayTrace(eyeLocation.toVector(), eyeLocation.getDirection(), distance);
        return rayTraceResult != null;
    }
    
    public static int getExpToLevelUp(final int level) {
        if (level <= 15) {
            return 2 * level + 7;
        }
        if (level <= 30) {
            return 5 * level - 38;
        }
        return 9 * level - 158;
    }
    
    public static int getExpAtLevel(final int level) {
        if (level <= 16) {
            return (int)(Math.pow(level, 2.0) + 6 * level);
        }
        if (level <= 31) {
            return (int)(2.5 * Math.pow(level, 2.0) - 40.5 * level + 360.0);
        }
        return (int)(4.5 * Math.pow(level, 2.0) - 162.5 * level + 2220.0);
    }
    
    public static int getPlayerExp(final Player player) {
        int exp = 0;
        final int level = player.getLevel();
        exp += getExpAtLevel(level);
        exp += Math.round(getExpToLevelUp(level) * player.getExp());
        return exp;
    }
    
    public static int changePlayerExp(final Player player, final int exp) {
        final int currentExp = getPlayerExp(player);
        player.setExp(0.0f);
        player.setLevel(0);
        final int newExp = currentExp + exp;
        player.giveExp(newExp);
        return newExp;
    }
    
    public static void damagePlayer(final Player player, final double damage) {
        final double points = player.getAttribute(Attribute.GENERIC_ARMOR).getValue();
        final double toughness = player.getAttribute(Attribute.GENERIC_ARMOR_TOUGHNESS).getValue();
        final PotionEffect effect = player.getPotionEffect(PotionEffectType.DAMAGE_RESISTANCE);
        final int resistance = (effect == null) ? 0 : effect.getAmplifier();
        final int epf = DamageCalculator.getEPF(player.getInventory());
        player.damage(DamageCalculator.calculateDamageApplied(damage, points, toughness, resistance, epf));
    }
}
