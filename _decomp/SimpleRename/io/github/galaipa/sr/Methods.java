// 
// Decompiled by Procyon v0.6.0
// 

package io.github.galaipa.sr;

import java.util.HashMap;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.entity.Player;
import com.comphenix.protocol.wrappers.nbt.NbtFactory;
import com.comphenix.protocol.wrappers.nbt.NbtCompound;
import com.comphenix.protocol.utility.MinecraftReflection;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.ChatColor;
import java.util.Collection;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Arrays;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Map;

public class Methods
{
    public static Map<String, ItemMeta> copy;
    
    public static void setName(final ItemStack item, final String name, final boolean overrideDefaultFormat) {
        final ItemMeta itemStackMeta = item.getItemMeta();
        itemStackMeta.setDisplayName(Utils.formatString(name, overrideDefaultFormat));
        item.setItemMeta(itemStackMeta);
    }
    
    private static List<String> multiLineLore(final String lore, final boolean overrideDefaultFormat) {
        final List<String> loreList = Arrays.asList(lore.split("\\\\n"));
        final ListIterator<String> itr = loreList.listIterator();
        while (itr.hasNext()) {
            itr.set(Utils.formatString(itr.next(), overrideDefaultFormat));
        }
        return loreList;
    }
    
    public static void setLore(final ItemStack itemStack, final String name, final boolean overrideDefaultFormat) {
        final String lore = Utils.formatString(name, overrideDefaultFormat);
        final List<String> loreList = multiLineLore(lore, overrideDefaultFormat);
        final ArrayList<String> finalLore = new ArrayList<String>(loreList);
        finalLore.add("");
        finalLore.add(ChatColor.GREEN + "\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435 \u0431\u044b\u043b\u043e \u0438\u0437\u043c\u0435\u043d\u0435\u043d\u043e \u0438\u0433\u0440\u043e\u043a\u043e\u043c.");
        final ItemMeta itemStackMeta = itemStack.getItemMeta();
        itemStackMeta.setLore((List)finalLore);
        itemStack.setItemMeta(itemStackMeta);
    }
    
    public static void addLore(final ItemStack itemStack, final String loreString, final boolean overrideDefaultFormat) {
        final List<String> lore = itemStack.getItemMeta().getLore();
        if (lore == null) {
            setLore(itemStack, loreString, overrideDefaultFormat);
        }
        else {
            final List<String> newLore = multiLineLore(loreString, overrideDefaultFormat);
            lore.addAll(newLore);
            final ItemMeta itemStackMeta = itemStack.getItemMeta();
            itemStackMeta.setLore((List)lore);
            itemStack.setItemMeta(itemStackMeta);
        }
    }
    
    public static void setBookAuthor(final ItemStack book, final String name) {
        final BookMeta meta = (BookMeta)book.getItemMeta();
        meta.setAuthor(name);
        book.setItemMeta((ItemMeta)meta);
    }
    
    public static void setBookTitle(final ItemStack book, final String name) {
        final BookMeta meta = (BookMeta)book.getItemMeta();
        meta.setDisplayName((String)null);
        meta.setTitle(name);
        book.setItemMeta((ItemMeta)meta);
    }
    
    public static ItemStack unSignBook(final ItemStack book) {
        final BookMeta oldMeta = (BookMeta)book.getItemMeta();
        ItemStack unsigned;
        try {
            unsigned = new ItemStack(Material.WRITABLE_BOOK, 1);
        }
        catch (final NoSuchFieldError e) {
            unsigned = new ItemStack(Material.matchMaterial("BOOK_AND_QUILL"), 1);
        }
        final BookMeta newMeta = (BookMeta)unsigned.getItemMeta();
        newMeta.setPages(oldMeta.getPages());
        unsigned.setItemMeta((ItemMeta)newMeta);
        return unsigned;
    }
    
    public static void clearItem(final ItemStack item) {
        final ItemMeta itemStackMeta = item.getItemMeta();
        itemStackMeta.setDisplayName((String)null);
        itemStackMeta.setLore((List)null);
        item.setItemMeta(itemStackMeta);
    }
    
    public static void duplicateItem(final ItemStack item, final int amount) {
        final int amountInHand = item.getAmount();
        final int result = amountInHand * amount;
        item.setAmount(result);
    }
    
    public static void getAmountItem(final ItemStack item, final int amount) {
        final int max = item.getMaxStackSize();
        if (max < amount) {
            item.setAmount(max);
        }
        else {
            item.setAmount(amount);
        }
    }
    
    public static void makeUnbreakable(ItemStack item, final boolean unbreakable) {
        final String version = Bukkit.getServer().getBukkitVersion().split("-")[0];
        if (Integer.parseInt(version.split("\\.")[1]) < 9) {
            item = MinecraftReflection.getBukkitItemStack((Object)item);
            final NbtCompound compound = (NbtCompound)NbtFactory.fromItemTag(MinecraftReflection.getBukkitItemStack((Object)item));
            if (unbreakable) {
                compound.put("Unbreakable", 1);
            }
            else {
                compound.remove("Unbreakable");
            }
            NbtFactory.setItemTag(item, compound);
            item.setDurability((short)0);
        }
        else {
            final ItemMeta itemStackMeta = item.getItemMeta();
            itemStackMeta.setUnbreakable(unbreakable);
            item.setItemMeta(itemStackMeta);
        }
    }
    
    public static void copyMeta(final Player player) {
        final ItemStack item = player.getItemInHand();
        final ItemMeta meta = item.getItemMeta();
        Methods.copy.put(player.getName(), meta);
    }
    
    public static void pasteMeta(final Player player) {
        final ItemStack item1 = player.getItemInHand();
        final int slot = player.getInventory().getHeldItemSlot();
        final ItemMeta metaData = Methods.copy.get(player.getName());
        item1.setItemMeta(metaData);
        player.getInventory().removeItem(new ItemStack[] { item1 });
        player.getInventory().setItem(slot, item1);
    }
    
    public static void helpInfo(final Player sender, final String version1) {
        sender.sendMessage(ChatColor.YELLOW + "Simple Rename Commands v" + ChatColor.GREEN + version1);
        sender.sendMessage(ChatColor.BLUE + "/rename or /setname");
        sender.sendMessage(ChatColor.BLUE + "/relore or /setlore");
        sender.sendMessage(ChatColor.BLUE + "/addlore");
        sender.sendMessage(ChatColor.BLUE + "/sr characters");
        sender.sendMessage(ChatColor.BLUE + "/sr clear");
        sender.sendMessage(ChatColor.BLUE + "/sr book setAuthor/setTitle/unSign");
        sender.sendMessage(ChatColor.BLUE + "/sr getskull");
        sender.sendMessage(ChatColor.BLUE + "/sr copy/paste");
        sender.sendMessage(ChatColor.BLUE + "/sr duplicate");
        sender.sendMessage(ChatColor.BLUE + "/sr getamount");
        sender.sendMessage(ChatColor.BLUE + "/sr mob <name>");
        sender.sendMessage(ChatColor.BLUE + "/sr reload");
        sender.sendMessage(ChatColor.BLUE + "/removelore <lineN>");
        sender.sendMessage(ChatColor.BLUE + "/sr hideflags");
        sender.sendMessage(ChatColor.BLUE + "/sr showflags");
        sender.sendMessage(ChatColor.BLUE + "/sr glow/unglow");
        sender.sendMessage(ChatColor.BLUE + "/sr breakable/unbreakable");
    }
    
    public static ItemStack getSkull(final String owner) {
        ItemStack skull = null;
        try {
            skull = new ItemStack(Material.PLAYER_HEAD, 1);
        }
        catch (final NoSuchFieldError e) {
            skull = new ItemStack(Material.matchMaterial("SKULL_ITEM"), 1);
        }
        skull.setDurability((short)3);
        final SkullMeta meta = (SkullMeta)skull.getItemMeta();
        meta.setOwner(owner);
        skull.setItemMeta((ItemMeta)meta);
        return skull;
    }
    
    public static void glowItem(final ItemStack item) {
        final ItemMeta itemStackMeta = item.getItemMeta();
        itemStackMeta.addEnchant(Enchantment.LURE, 0, true);
        itemStackMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        item.setItemMeta(itemStackMeta);
    }
    
    public static void unGlowItem(final ItemStack item) {
        final ItemMeta itemStackMeta = item.getItemMeta();
        itemStackMeta.removeEnchant(Enchantment.LURE);
        item.setItemMeta(itemStackMeta);
    }
    
    public static void hideFlags(final ItemStack item) {
        final ItemMeta itemStackMeta = item.getItemMeta();
        itemStackMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        itemStackMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
        itemStackMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_POTION_EFFECTS });
        item.setItemMeta(itemStackMeta);
    }
    
    public static void showFlags(final ItemStack item) {
        final ItemMeta itemStackMeta = item.getItemMeta();
        itemStackMeta.removeItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        itemStackMeta.removeItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
        itemStackMeta.removeItemFlags(new ItemFlag[] { ItemFlag.HIDE_POTION_EFFECTS });
        item.setItemMeta(itemStackMeta);
    }
    
    public static void removeLore(final ItemStack item, final int n) {
        final ItemMeta itemStackMeta = item.getItemMeta();
        if (itemStackMeta.hasLore() && n != -1) {
            final List<String> list = itemStackMeta.getLore();
            if (list.size() >= n + 1) {
                list.remove(n);
                itemStackMeta.setLore((List)list);
            }
        }
        else {
            itemStackMeta.setLore((List)null);
        }
        item.setItemMeta(itemStackMeta);
    }
    
    static {
        Methods.copy = new HashMap<String, ItemMeta>();
    }
}
