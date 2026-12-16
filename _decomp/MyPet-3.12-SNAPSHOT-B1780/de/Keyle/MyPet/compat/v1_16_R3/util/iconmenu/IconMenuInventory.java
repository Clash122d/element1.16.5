// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.util.iconmenu;

import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.server.v1_16_R3.NBTTagString;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import org.bukkit.craftbukkit.v1_16_R3.util.CraftChatMessage;
import net.minecraft.server.v1_16_R3.NBTTagList;
import net.minecraft.server.v1_16_R3.NBTBase;
import de.Keyle.MyPet.compat.v1_16_R3.util.inventory.ItemStackNBTConverter;
import de.Keyle.MyPet.util.nbt.TagList;
import de.Keyle.MyPet.util.nbt.TagShort;
import de.Keyle.MyPet.util.nbt.TagBase;
import de.Keyle.MyPet.util.nbt.TagString;
import de.Keyle.MyPet.util.nbt.TagCompound;
import java.lang.reflect.InvocationTargetException;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import java.util.Collections;
import org.bukkit.inventory.Inventory;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.server.v1_16_R3.ItemStack;
import de.Keyle.MyPet.api.gui.IconMenuItem;
import org.bukkit.entity.Player;
import org.bukkit.entity.HumanEntity;
import de.Keyle.MyPet.api.gui.IconMenu;
import de.Keyle.MyPet.compat.v1_16_R3.util.inventory.CustomInventory;
import java.lang.reflect.Method;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_16_R3")
public class IconMenuInventory implements de.Keyle.MyPet.api.gui.IconMenuInventory
{
    private static Method applyToItemMethhod;
    CustomInventory minecraftInventory;
    int size;
    
    public IconMenuInventory() {
        this.size = 0;
    }
    
    public CustomInventory getMinecraftInventory() {
        return this.minecraftInventory;
    }
    
    @Override
    public void open(final IconMenu menu, final HumanEntity player) {
        this.size = menu.getSize();
        this.minecraftInventory = new CustomInventory(this.size, menu.getTitle());
        for (int slot = 0; slot < this.size; ++slot) {
            final IconMenuItem menuItem = menu.getOption(slot);
            if (menuItem != null) {
                final ItemStack item = this.createItemStack(menuItem);
                this.minecraftInventory.setItem(slot, item);
            }
        }
        this.minecraftInventory.open((Player)player);
    }
    
    @Override
    public void update(final IconMenu menu) {
        if (this.minecraftInventory != null) {
            for (int slot = 0; slot < this.size; ++slot) {
                final IconMenuItem menuItem = menu.getOption(slot);
                if (menuItem != null) {
                    final ItemStack item = this.createItemStack(menuItem);
                    this.minecraftInventory.setItem(slot, item);
                }
                else {
                    this.minecraftInventory.setItem(slot, ItemStack.b);
                }
            }
        }
    }
    
    @Override
    public void close() {
        final List<HumanEntity> viewers = new ArrayList<HumanEntity>(this.getViewers());
        for (final HumanEntity viewer : viewers) {
            viewer.closeInventory();
        }
        this.minecraftInventory = null;
    }
    
    @Override
    public boolean isMenuInventory(final Inventory inv) {
        return this.minecraftInventory != null && this.minecraftInventory.getBukkitInventory().equals((Object)inv);
    }
    
    @Override
    public List<HumanEntity> getViewers() {
        if (this.minecraftInventory == null) {
            return Collections.emptyList();
        }
        return this.minecraftInventory.getBukkitInventory().getViewers();
    }
    
    @Override
    public int getSize() {
        return this.size;
    }
    
    protected ItemStack createItemStack(final IconMenuItem icon) {
        ItemStack is = CraftItemStack.asNMSCopy(new org.bukkit.inventory.ItemStack(icon.getMaterial(), icon.getAmount(), (short)icon.getData()));
        if (is == null) {
            is = CraftItemStack.asNMSCopy(new org.bukkit.inventory.ItemStack(Material.STONE));
        }
        if (is.getTag() == null) {
            is.setTag(new NBTTagCompound());
        }
        if (icon.getBukkitMeta() != null) {
            try {
                IconMenuInventory.applyToItemMethhod.invoke(icon.getBukkitMeta(), is.getTag());
            }
            catch (final InvocationTargetException | IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        if (icon.isGlowing()) {
            final TagCompound enchTag = new TagCompound();
            enchTag.put("id", new TagString("minecraft:feather_falling"));
            enchTag.put("lvl", new TagShort(1));
            final TagList enchList = new TagList();
            enchList.addTag(enchTag);
            is.getTag().set("Enchantments", ItemStackNBTConverter.compoundToVanillaCompound(enchList));
        }
        else {
            is.getTag().remove("Enchantments");
        }
        is.getTag().setInt("HideFlags", 63);
        NBTTagCompound display;
        if (is.getTag().hasKey("display")) {
            display = is.getTag().getCompound("display");
        }
        else {
            display = new NBTTagCompound();
            is.getTag().set("display", (NBTBase)display);
        }
        if (!icon.getTitle().equals("")) {
            display.setString("Name", "{\"text\":\"" + icon.getTitle() + "\"}");
        }
        if (icon.getLore().size() > 0) {
            final NBTTagList loreTag = new NBTTagList();
            display.set("Lore", (NBTBase)loreTag);
            for (final String loreLine : icon.getLore()) {
                final IChatBaseComponent cm = CraftChatMessage.fromStringOrNull(loreLine);
                loreTag.add((Object)NBTTagString.a(IChatBaseComponent.ChatSerializer.a(cm)));
            }
        }
        if (icon.hasMeta()) {
            final TagCompound tag = new TagCompound();
            icon.getMeta().applyTo(tag);
            final NBTTagCompound vanillaTag = (NBTTagCompound)ItemStackNBTConverter.compoundToVanillaCompound(tag);
            for (final String key : vanillaTag.getKeys()) {
                is.getTag().set(key, vanillaTag.get(key));
            }
        }
        if (icon.getTags() != null) {
            final NBTTagCompound vanillaTag2 = (NBTTagCompound)ItemStackNBTConverter.compoundToVanillaCompound(icon.getTags());
            for (final String key2 : vanillaTag2.getKeys()) {
                is.getTag().set(key2, vanillaTag2.get(key2));
            }
        }
        return is;
    }
    
    static {
        IconMenuInventory.applyToItemMethhod = null;
        try {
            final Class craftMetaItemClass = Class.forName("org.bukkit.craftbukkit.v1_16_R3.inventory.CraftMetaItem");
            IconMenuInventory.applyToItemMethhod = ReflectionUtil.getMethod(craftMetaItemClass, "applyToItem", NBTTagCompound.class);
        }
        catch (final ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
