// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.itemset;

import java.util.Iterator;
import java.util.List;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.Material;
import it.emmerrei.mycommand.Main;
import org.bukkit.entity.Player;
import java.util.logging.Logger;
import java.util.ArrayList;

public class LoadItems
{
    public static ArrayList<ItemSetClass> ItemSetItems;
    static Logger log;
    public static boolean Empty_Message;
    
    static {
        LoadItems.ItemSetItems = new ArrayList<ItemSetClass>();
        LoadItems.log = Logger.getLogger("Minecraft");
        LoadItems.Empty_Message = true;
    }
    
    public static void Load(final String set_name, final Player player) {
        final String[] items = Main.instance.itemsetconfig.getConfigurationSection("itemset").getKeys(false).toArray(new String[0]);
        final List<String> list = new ArrayList<String>();
        String[] array;
        for (int length = (array = items).length, i = 0; i < length; ++i) {
            final String s = array[i];
            list.add(s);
        }
        if (list.contains(set_name)) {
            LoadItems.ItemSetItems.clear();
            final String[] Itemstoload = Main.instance.itemsetconfig.getConfigurationSection("itemset." + set_name).getKeys(false).toArray(new String[0]);
            String[] array2;
            for (int length2 = (array2 = Itemstoload).length, j = 0; j < length2; ++j) {
                final String ItemToAdd = array2[j];
                Material Item = Material.AIR;
                String Name = null;
                List<String> Lore = new ArrayList<String>();
                String on_RightClick = null;
                String on_LeftClick = null;
                try {
                    Item = Material.getMaterial(ItemToAdd);
                }
                catch (final Exception e) {
                    LoadItems.log.info("[Mycmd ItemSet] Impossible create this ItemStack : " + ItemToAdd);
                    continue;
                }
                if (Main.instance.itemsetconfig.isSet("itemset." + set_name + "." + ItemToAdd + ".name")) {
                    Name = Main.instance.itemsetconfig.getString("itemset." + set_name + "." + ItemToAdd + ".name");
                }
                if (Main.instance.itemsetconfig.isSet("itemset." + set_name + "." + ItemToAdd + ".lore")) {
                    Lore = Main.instance.itemsetconfig.getStringList("itemset." + set_name + "." + ItemToAdd + ".lore");
                }
                if (Main.instance.itemsetconfig.isSet("itemset." + set_name + "." + ItemToAdd + ".name")) {
                    Name = Main.instance.itemsetconfig.getString("itemset." + set_name + "." + ItemToAdd + ".name");
                }
                if (Main.instance.itemsetconfig.isSet("itemset." + set_name + "." + ItemToAdd + ".on_rightclick")) {
                    on_RightClick = Main.instance.itemsetconfig.getString("itemset." + set_name + "." + ItemToAdd + ".on_rightclick");
                }
                if (Main.instance.itemsetconfig.isSet("itemset." + set_name + "." + ItemToAdd + ".on_leftclick")) {
                    on_LeftClick = Main.instance.itemsetconfig.getString("itemset." + set_name + "." + ItemToAdd + ".on_leftclick");
                }
                LoadItems.ItemSetItems.add(new ItemSetClass(Item, Name, Lore, on_RightClick, on_LeftClick));
            }
            if (player == null) {
                LoadItems.log.info("= Itemset: loaded " + set_name);
            }
            else {
                player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aLoaded!");
                if (!Main.ITEMSET_ENABLED) {
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dType §b/mycmd-itemset on§d for active.");
                }
            }
        }
        else if (player == null) {
            LoadItems.log.info("= Itemset error , the set " + set_name + " doesn't exist.");
        }
        else {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§bList not found.");
        }
    }
    
    public static boolean CheckIfContainsThisMaterial(final Material Item) {
        for (final ItemSetClass currentitem : LoadItems.ItemSetItems) {
            if (currentitem.getItem().equals((Object)Item)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean RemoveASpecificMaterial(final Material Item) {
        for (final ItemSetClass currentitem : LoadItems.ItemSetItems) {
            if (currentitem.getItem().equals((Object)Item)) {
                LoadItems.ItemSetItems.remove(currentitem);
                return true;
            }
        }
        return false;
    }
    
    public static ItemSetClass ReturnItemSetClassByItem(final Material Item) {
        for (final ItemSetClass currentitem : LoadItems.ItemSetItems) {
            if (currentitem.getItem().equals((Object)Item)) {
                return currentitem;
            }
        }
        return null;
    }
    
    public static List<String> Debug() {
        final List<String> list = new ArrayList<String>();
        for (final ItemSetClass currentitem : LoadItems.ItemSetItems) {
            String temp = currentitem.getItem().name();
            temp = String.valueOf(temp) + " : ";
            list.add(temp);
        }
        return list;
    }
}
