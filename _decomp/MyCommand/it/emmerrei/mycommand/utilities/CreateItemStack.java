// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import org.bukkit.inventory.meta.ItemMeta;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import org.bukkit.enchantments.Enchantment;
import java.util.HashMap;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import java.util.logging.Logger;

public class CreateItemStack
{
    static Logger log;
    
    static {
        CreateItemStack.log = Logger.getLogger("Minecraft");
    }
    
    public static ItemStack Create(final Player player, final String Item_Name, final String Value) {
        if (Value.split(":").length > 3) {
            ItemStack new_Item = new ItemStack(Material.AIR, 0);
            int item_amount = 1;
            try {
                item_amount = Integer.valueOf(Value.split(":")[2]);
                if (item_amount > 64) {
                    item_amount = 64;
                }
            }
            catch (final NumberFormatException e2) {
                item_amount = 1;
            }
            int item_data = 0;
            String item_displayed_name = null;
            String Lore = null;
            String Enchantments = null;
            try {
                item_data = Integer.valueOf(Value.split(":")[3]);
            }
            catch (final Exception e3) {
                CreateItemStack.log.info("[MyCmd] ItemStack : ItemMeta must be an number : " + Value);
                item_data = 0;
            }
            if (Value.split(":").length > 4) {
                Enchantments = Value.split(":")[4];
            }
            if (Value.split(":").length > 5) {
                item_displayed_name = Value.split(":")[5];
            }
            if (Value.split(":").length > 6) {
                Lore = Value.split(":")[6];
            }
            final HashMap<String, Integer> enchants_and_level = new HashMap<String, Integer>();
            int level = 0;
            try {
                if (Enchantments != null && !Enchantments.equalsIgnoreCase("")) {
                    boolean addenchant = true;
                    String latest_enchant_added = "";
                    String[] split;
                    for (int length = (split = Enchantments.split(";")).length, i = 0; i < length; ++i) {
                        final String s = split[i];
                        if (addenchant) {
                            enchants_and_level.put(s, 0);
                            latest_enchant_added = s;
                            addenchant = false;
                        }
                        else {
                            level = Integer.valueOf(s);
                            enchants_and_level.put(latest_enchant_added, level);
                            addenchant = true;
                        }
                    }
                }
            }
            catch (final Exception ex) {}
            try {
                if (item_data == 0) {
                    new_Item = new ItemStack(Material.getMaterial(Item_Name), item_amount);
                }
                else {
                    new_Item = new ItemStack(Material.getMaterial(Item_Name), item_amount, (short)item_data);
                }
            }
            catch (final Exception e4) {
                CreateItemStack.log.info("[MyCmd] Impossible create this ItemStack : " + Value);
                return new_Item;
            }
            if (!enchants_and_level.isEmpty()) {
                for (final String e5 : enchants_and_level.keySet()) {
                    try {
                        new_Item.addUnsafeEnchantment(Enchantment.getByName(e5), (int)enchants_and_level.get(e5));
                    }
                    catch (final Exception err) {
                        CreateItemStack.log.info("[MyCmd] Impossible add this enchant : " + e5 + " on this item :" + Value);
                    }
                }
            }
            if (item_displayed_name != null) {
                item_displayed_name = ReplaceVariables.Replace(player, item_displayed_name, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                final ItemMeta im = new_Item.getItemMeta();
                im.setDisplayName(item_displayed_name);
                new_Item.setItemMeta(im);
            }
            if (Lore != null) {
                final ArrayList<String> lores = new ArrayList<String>();
                String[] split2;
                for (int length2 = (split2 = Lore.split(";")).length, j = 0; j < length2; ++j) {
                    String s2 = split2[j];
                    s2 = ReplaceVariables.Replace(player, s2, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                    lores.add(s2);
                }
                final ItemMeta im2 = new_Item.getItemMeta();
                im2.setLore((List)lores);
                new_Item.setItemMeta(im2);
            }
            return new_Item;
        }
        int item_amount2 = 1;
        if (Value.split(":").length > 2) {
            try {
                item_amount2 = Integer.valueOf(Value.split(":")[2]);
            }
            catch (final NumberFormatException e6) {
                item_amount2 = 1;
            }
        }
        final ItemStack item_to_return = new ItemStack(Material.getMaterial(Item_Name), item_amount2);
        return item_to_return;
    }
    
    public static boolean withdrawItems(final Player player, final String Item, final String MODE) {
        String item_to_withdraw = Item;
        if (item_to_withdraw.startsWith(" ")) {
            item_to_withdraw = item_to_withdraw.replaceFirst(" ", "");
        }
        String item_name = "";
        int item_amount = 0;
        String item_displayed_name = "";
        try {
            item_name = item_to_withdraw.split(":")[0];
        }
        catch (final NumberFormatException e) {
            CreateItemStack.log.info("[MYCMD] An error occurred trying to get the material name for the function withdrawItems");
            return false;
        }
        try {
            if (item_to_withdraw.split(":").length > 1) {
                item_amount = Integer.valueOf(item_to_withdraw.split(":")[1]);
            }
        }
        catch (final NumberFormatException e) {
            CreateItemStack.log.info("[MYCMD] An error occurred trying to get the amount for the function withdrawItems");
            return false;
        }
        try {
            if (item_to_withdraw.split(":").length > 2) {
                item_displayed_name = item_to_withdraw.split(":")[2];
            }
        }
        catch (final Exception e2) {
            CreateItemStack.log.info("[MYCMD] An error occurred trying to get the item displayed name for the function withdrawItems");
            return false;
        }
        if (player.getInventory().contains(Material.getMaterial(item_name))) {
            for (int i = 0; i <= 35; ++i) {
                if (player.getInventory().getItem(i) != null && player.getInventory().getItem(i).getType().name().equalsIgnoreCase(item_name)) {
                    if (MODE.equalsIgnoreCase("CLEAR")) {
                        if (item_displayed_name == "") {
                            player.getInventory().clear(i);
                            return true;
                        }
                        if (player.getInventory().getItem(i).getItemMeta().getDisplayName().equalsIgnoreCase(item_displayed_name.replaceAll("&", "§"))) {
                            player.getInventory().clear(i);
                            return true;
                        }
                    }
                    else if (MODE.equalsIgnoreCase("CLEAR_ALL")) {
                        if (item_displayed_name != "") {
                            if (player.getInventory().getItem(i).getItemMeta().getDisplayName().equalsIgnoreCase(item_displayed_name.replaceAll("&", "§"))) {
                                player.getInventory().clear(i);
                            }
                        }
                        else {
                            player.getInventory().clear(i);
                        }
                        if (i == 35) {
                            return true;
                        }
                    }
                    else if (player.getInventory().getItem(i).getAmount() >= item_amount) {
                        if (item_displayed_name != "") {
                            if (player.getInventory().getItem(i).getItemMeta().getDisplayName().equalsIgnoreCase(item_displayed_name.replaceAll("&", "§"))) {
                                if (player.getInventory().getItem(i).getAmount() >= item_amount) {
                                    player.getInventory().clear(i);
                                    return true;
                                }
                                player.getInventory().getItem(i).setAmount(player.getInventory().getItem(i).getAmount() - item_amount);
                                return true;
                            }
                        }
                        else {
                            if (player.getInventory().getItem(i).getAmount() >= item_amount) {
                                player.getInventory().clear(i);
                                return true;
                            }
                            player.getInventory().getItem(i).setAmount(player.getInventory().getItem(i).getAmount() - item_amount);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
