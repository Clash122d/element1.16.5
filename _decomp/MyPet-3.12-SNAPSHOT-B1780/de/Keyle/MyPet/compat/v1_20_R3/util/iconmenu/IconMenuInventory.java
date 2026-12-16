// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R3.util.iconmenu;

import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.chat.IChatBaseComponent;
import org.bukkit.craftbukkit.v1_20_R3.util.CraftChatMessage;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import de.Keyle.MyPet.compat.v1_20_R3.util.inventory.ItemStackNBTConverter;
import de.Keyle.MyPet.util.nbt.TagList;
import de.Keyle.MyPet.util.nbt.TagShort;
import de.Keyle.MyPet.util.nbt.TagBase;
import de.Keyle.MyPet.util.nbt.TagString;
import de.Keyle.MyPet.util.nbt.TagCompound;
import java.lang.reflect.InvocationTargetException;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_20_R3.inventory.CraftItemStack;
import java.util.Collections;
import org.bukkit.inventory.Inventory;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.world.item.ItemStack;
import de.Keyle.MyPet.api.gui.IconMenuItem;
import org.bukkit.entity.Player;
import org.bukkit.entity.HumanEntity;
import de.Keyle.MyPet.api.gui.IconMenu;
import de.Keyle.MyPet.compat.v1_20_R3.util.inventory.CustomInventory;
import java.lang.reflect.Method;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_20_R3")
public class IconMenuInventory implements de.Keyle.MyPet.api.gui.IconMenuInventory
{
    private static Method applyToItemMethod;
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
                this.minecraftInventory.a(slot, item);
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
                    this.minecraftInventory.a(slot, item);
                }
                else {
                    this.minecraftInventory.a(slot, ItemStack.f);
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
        ItemStack is = CraftItemStack.asNMSCopy(new org.bukkit.inventory.ItemStack(icon.getMaterial(), icon.getAmount()));
        if (is == null) {
            is = CraftItemStack.asNMSCopy(new org.bukkit.inventory.ItemStack(Material.STONE));
        }
        if (is.v() == null) {
            is.c(new NBTTagCompound());
        }
        if (icon.getBukkitMeta() != null) {
            try {
                IconMenuInventory.applyToItemMethod.invoke(icon.getBukkitMeta(), is.v());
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
            is.v().a("Enchantments", ItemStackNBTConverter.compoundToVanillaCompound(enchList));
        }
        else {
            is.v().r("Enchantments");
        }
        is.v().a("HideFlags", 63);
        NBTTagCompound display;
        if (is.v().e("display")) {
            display = is.v().p("display");
        }
        else {
            display = new NBTTagCompound();
            is.v().a("display", (NBTBase)display);
        }
        if (!icon.getTitle().equals("")) {
            display.a("Name", "{\"text\":\"" + icon.getTitle() + "\"}");
        }
        if (!icon.getLore().isEmpty()) {
            final NBTTagList loreTag = new NBTTagList();
            display.a("Lore", (NBTBase)loreTag);
            for (String loreLine : icon.getLore()) {
                if (loreLine.isEmpty()) {
                    loreLine = " ";
                }
                final IChatBaseComponent cm = CraftChatMessage.fromStringOrNull(loreLine);
                loreTag.add((Object)NBTTagString.a(IChatBaseComponent.ChatSerializer.a(cm)));
            }
        }
        if (icon.hasMeta()) {
            final TagCompound tag = new TagCompound();
            icon.getMeta().applyTo(tag);
            final NBTTagCompound vanillaTag = (NBTTagCompound)ItemStackNBTConverter.compoundToVanillaCompound(tag);
            for (final String key : vanillaTag.e()) {
                is.v().a(key, vanillaTag.c(key));
            }
        }
        if (icon.getTags() != null) {
            final NBTTagCompound vanillaTag2 = (NBTTagCompound)ItemStackNBTConverter.compoundToVanillaCompound(icon.getTags());
            for (final String key2 : vanillaTag2.e()) {
                is.v().a(key2, vanillaTag2.c(key2));
            }
        }
        return is;
    }
    
    static {
        IconMenuInventory.applyToItemMethod = null;
        try {
            final Class<?> craftMetaItemClass = Class.forName("org.bukkit.craftbukkit.v1_20_R3.inventory.CraftMetaItem");
            IconMenuInventory.applyToItemMethod = ReflectionUtil.getMethod(craftMetaItemClass, "applyToItem", NBTTagCompound.class);
        }
        catch (final ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
