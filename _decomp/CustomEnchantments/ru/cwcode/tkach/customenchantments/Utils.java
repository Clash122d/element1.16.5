// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.Damageable;
import ru.cwcode.cwutils.numbers.Rand;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import java.util.TreeMap;

public class Utils
{
    private static final TreeMap<Integer, String> map;
    
    public static String integerToRoman5(int number) {
        final boolean inverse = number < 0;
        number = Math.abs(number);
        final int l = Utils.map.floorKey(number);
        if (number == l) {
            return Utils.map.get(number);
        }
        return (inverse ? "-" : "") + (String)Utils.map.get(l) + integerToRoman5(number - l);
    }
    
    public static int applyUnbreaking(final ItemStack tool, int brokenBlocks, final double chanceToAdd) {
        final int durability = tool.getEnchantmentLevel(Enchantment.DURABILITY);
        final double chanceToUseDurability = 1.0 / (durability + 1) + chanceToAdd;
        for (int i = brokenBlocks; i > 0; --i) {
            if (!Rand.testChance(chanceToUseDurability)) {
                --brokenBlocks;
            }
        }
        return brokenBlocks;
    }
    
    public static void subtractDurability(final ItemStack itemStack, int durability, final double chanceToAdd) {
        if (itemStack == null || itemStack.getType().isEmpty() || durability <= 0) {
            return;
        }
        final ItemMeta meta = itemStack.getItemMeta();
        if (meta instanceof final Damageable damageable) {
            durability = applyUnbreaking(itemStack, durability, chanceToAdd);
            final int nextDamage = damageable.getDamage() + durability;
            if (nextDamage > itemStack.getType().getMaxDurability()) {
                itemStack.subtract();
            }
            else {
                damageable.setDamage(nextDamage);
                itemStack.setItemMeta(meta);
            }
        }
    }
    
    static {
        (map = new TreeMap<Integer, String>()).put(1000, "M");
        Utils.map.put(900, "CM");
        Utils.map.put(500, "D");
        Utils.map.put(400, "CD");
        Utils.map.put(100, "C");
        Utils.map.put(90, "XC");
        Utils.map.put(50, "L");
        Utils.map.put(40, "XL");
        Utils.map.put(10, "X");
        Utils.map.put(9, "IX");
        Utils.map.put(5, "V");
        Utils.map.put(4, "IV");
        Utils.map.put(1, "I");
    }
}
