// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.settings;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.enchantments.Enchantment;
import java.util.List;
import fr.k0bus.creativemanager_libs.k0buscore.utils.StringUtils;
import net.md_5.bungee.api.ChatColor;
import java.util.ArrayList;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;

public enum Protections
{
    CONTAINER("container", Material.CHEST, "Protect container usage", "Container"), 
    SPAWN("spawn", Material.BONE, "Protect spawn egg usage", "Spawn Egg"), 
    DROP("drop", Material.DROPPER, "Protect player drop usage", "Drop"), 
    PICKUP("pickup", Material.TRIPWIRE_HOOK, "Protect pickup item on ground", "PickUp"), 
    BUILD("build", Material.BRICK, "Protect build in creative", "Build"), 
    ENTITY("entity", Material.ITEM_FRAME, "Protect entity usage (ItemFrame / ArmorStand ...)", "Entity"), 
    PVP("pvp", Material.DIAMOND_SWORD, "Disable PVP for Creative", "PVP"), 
    PVE("pve", Material.BONE, "Disable PVE for Creative", "PVE"), 
    LORE("lore", Material.NAME_TAG, "Add lore to Creative Items", "Lore"), 
    LOOT("loot", Material.NAME_TAG, "Deny looting from Creative placed block", "Lootable"), 
    SPAWN_BUILD("spawn-build", Material.PUMPKIN, "Deny spawn monster with build", "Spawn Build"), 
    THROW("throw", Material.ARROW, "Deny throw projectile", "Throw"), 
    COMMANDS("commands", Material.PAPER, "Deny using blacklisted commands", "Commands"), 
    BLOCK_USE("blockuse", Material.FURNACE, "Deny using blacklisted blocks", "Use block"), 
    PL_SLIMEFUN("plugins.slimefun", Material.SLIME_BALL, "Deny using SlimeFun", "Plugins - SlimeFun"), 
    PL_CHESTSHOP("plugins.chestshop", Material.GOLD_NUGGET, "Deny using ChestShop", "Plugins - ChestShop"), 
    COPY("blockcopy", Material.SHEARS, "Deny copy block in Creative", "Block Copy"), 
    ENCHANT_AND_POTION("enchant-and-potion", Material.SHEARS, "Deny player to get Enchanted items / Potions with effects", "Enchant / Potion"), 
    GUI("gui", Material.ENDER_CHEST, "Deny player to open any GUI (Including vanilla container)", "GUI"), 
    PL_CITIZENS("plugins.citizens", Material.NAME_TAG, "Deny player to interact with Citizens", "Plugins - Citizens"), 
    CUSTOM_NBT("custom-nbt", Material.NAME_TAG, "Deny player to get items with custom NBT", "Custom NBT"), 
    ARMOR("armor", Material.CHAINMAIL_HELMET, "Set a defined player armor set", "Creative Armor");
    
    private final String name;
    private final Material icon;
    private final String desc;
    private final String displayName;
    
    private Protections(final String name, final Material icon, final String desc, final String displayName) {
        this.name = name;
        this.icon = icon;
        this.desc = desc;
        this.displayName = displayName;
    }
    
    public String getName() {
        return this.name;
    }
    
    public ItemStack getIconItem(final boolean value) {
        final ItemStack item = new ItemStack(this.icon);
        final ItemMeta itemMeta = item.getItemMeta();
        if (itemMeta != null) {
            final List<String> lore = new ArrayList<String>();
            lore.add(ChatColor.DARK_GRAY + "------");
            lore.add(StringUtils.translateColor(ChatColor.RESET + this.desc));
            lore.add(ChatColor.DARK_GRAY + "------");
            if (value) {
                lore.add(ChatColor.GOLD + "" + ChatColor.BOLD + "Status : " + ChatColor.GREEN + "Enabled");
            }
            else {
                lore.add(ChatColor.GOLD + "" + ChatColor.BOLD + "Status : " + ChatColor.RED + "Disabled");
            }
            itemMeta.setLore((List)lore);
            itemMeta.setDisplayName(ChatColor.RESET + "" + ChatColor.BOLD + ChatColor.GOLD + this.displayName);
            if (value) {
                itemMeta.addEnchant(Enchantment.DURABILITY, 1, true);
            }
            itemMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
            item.setItemMeta(itemMeta);
        }
        return item;
    }
}
