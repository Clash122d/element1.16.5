// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.util.iconmenu;

import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.component.ItemLore;
import org.bukkit.craftbukkit.v1_20_R4.util.CraftChatMessage;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.util.Unit;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.core.component.DataComponents;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_20_R4.inventory.CraftItemStack;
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
import de.Keyle.MyPet.compat.v1_20_R4.util.inventory.CustomInventory;
import java.lang.reflect.Method;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_20_R4")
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
                    this.minecraftInventory.a(slot, ItemStack.l);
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
        if (is.a(DataComponents.b) == null) {
            is.b(DataComponents.b, (Object)CustomData.a(new NBTTagCompound()));
        }
        if (icon.isGlowing()) {
            is.b(DataComponents.t, (Object)true);
        }
        is.b(DataComponents.p, (Object)Unit.a);
        final ItemAttributeModifiers itemattributemodifiers = (ItemAttributeModifiers)is.a(DataComponents.n, (Object)ItemAttributeModifiers.a);
        final List<ItemAttributeModifiers.b> newEntries = new ArrayList<ItemAttributeModifiers.b>();
        for (final ItemAttributeModifiers.b modifierEntry : itemattributemodifiers.b()) {
            final AttributeModifier modifier = modifierEntry.b();
            if (modifier.b() != Item.e && modifier.b() != Item.f) {
                newEntries.add(modifierEntry);
            }
        }
        is.b(DataComponents.n, (Object)new ItemAttributeModifiers((List)newEntries, true));
        if (!icon.getTitle().equals("")) {
            is.b(DataComponents.g, (Object)IChatBaseComponent.b(icon.getTitle()));
        }
        if (!icon.getLore().isEmpty()) {
            final List<IChatBaseComponent> loreTag = new ArrayList<IChatBaseComponent>();
            for (String loreLine : icon.getLore()) {
                if (loreLine.isEmpty()) {
                    loreLine = " ";
                }
                final IChatBaseComponent cm = CraftChatMessage.fromStringOrNull(loreLine);
                loreTag.add(cm);
            }
            is.b(DataComponents.i, (Object)new ItemLore((List)loreTag));
        }
        return is;
    }
    
    static {
        IconMenuInventory.applyToItemMethod = null;
        try {
            final Class<?> craftMetaItemClass = Class.forName("org.bukkit.craftbukkit.v1_20_R4.inventory.CraftMetaItem");
            IconMenuInventory.applyToItemMethod = ReflectionUtil.getMethod(craftMetaItemClass, "applyToItem", NBTTagCompound.class);
        }
        catch (final ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
