// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.util.inventory;

import net.minecraft.server.v1_8_R3.ChatComponentText;
import net.minecraft.server.v1_8_R3.IChatBaseComponent;
import org.bukkit.inventory.InventoryHolder;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import java.util.Iterator;
import java.util.Collection;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftHumanEntity;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.util.nbt.TagBase;
import de.Keyle.MyPet.util.nbt.TagList;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import net.minecraft.server.v1_8_R3.World;
import net.minecraft.server.v1_8_R3.Entity;
import net.minecraft.server.v1_8_R3.EntityItem;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.util.CraftMagicNumbers;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import org.bukkit.Location;
import org.bukkit.inventory.Inventory;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.apache.commons.lang.StringUtils;
import de.Keyle.MyPet.api.Util;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftInventory;
import org.bukkit.entity.HumanEntity;
import net.minecraft.server.v1_8_R3.ItemStack;
import java.util.List;
import de.Keyle.MyPet.api.util.Compat;
import org.bukkit.event.Listener;
import net.minecraft.server.v1_8_R3.IInventory;

@Compat("v1_8_R3")
public class CustomInventory implements IInventory, Listener, de.Keyle.MyPet.api.util.inventory.CustomInventory
{
    private String inventroyName;
    private List<ItemStack> items;
    private int size;
    private int stackSize;
    private List<HumanEntity> transaction;
    private CraftInventory bukkitInventory;
    
    public CustomInventory() {
        this.inventroyName = "";
        this.items = new ArrayList<ItemStack>();
        this.size = 0;
        this.stackSize = 64;
        this.transaction = new ArrayList<HumanEntity>();
        this.bukkitInventory = null;
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
    }
    
    public CustomInventory(final int size, final String name) {
        this.inventroyName = "";
        this.items = new ArrayList<ItemStack>();
        this.size = 0;
        this.stackSize = 64;
        this.transaction = new ArrayList<HumanEntity>();
        this.bukkitInventory = null;
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
        this.setSize(size);
        this.setName(name);
    }
    
    public int getSize() {
        return this.size;
    }
    
    public void setSize(int size) {
        size /= (int)9.0;
        size *= 9;
        this.size = Util.clamp(size, 0, 54);
        for (int i = this.items.size(); i < this.size; ++i) {
            this.items.add(i, null);
        }
    }
    
    public String getName() {
        return this.inventroyName;
    }
    
    public void setName(String name) {
        if (name != null) {
            name = StringUtils.left(name, 64);
            this.inventroyName = name;
        }
    }
    
    public ItemStack getItem(final int i) {
        if (i < this.size) {
            return this.items.get(i);
        }
        return null;
    }
    
    public void setItem(final int i, final ItemStack itemStack) {
        if (i < this.items.size()) {
            this.items.set(i, itemStack);
        }
        else {
            for (int x = this.items.size(); x < i; ++x) {
                this.items.add(x, null);
            }
            this.items.add(i, itemStack);
        }
        this.update();
    }
    
    public int addItem(org.bukkit.inventory.ItemStack itemAdd) {
        if (itemAdd == null) {
            return 0;
        }
        itemAdd = itemAdd.clone();
        for (int i = 0; i < this.getSize(); ++i) {
            final CraftItemStack craftItem = CraftItemStack.asCraftMirror(this.getItem(i));
            if (ItemStackComparator.compareItem(itemAdd, (org.bukkit.inventory.ItemStack)craftItem)) {
                if (craftItem.getAmount() < craftItem.getMaxStackSize()) {
                    while (craftItem.getAmount() < craftItem.getMaxStackSize() && itemAdd.getAmount() > 0) {
                        craftItem.setAmount(craftItem.getAmount() + 1);
                        itemAdd.setAmount(itemAdd.getAmount() - 1);
                    }
                    if (itemAdd.getAmount() == 0) {
                        break;
                    }
                }
            }
        }
        if (itemAdd.getAmount() > 0) {
            for (int i = 0; i < this.getSize(); ++i) {
                if (this.getItem(i) == null) {
                    if (itemAdd.getAmount() <= itemAdd.getMaxStackSize()) {
                        this.setItem(i, CraftItemStack.asNMSCopy(itemAdd.clone()));
                        itemAdd.setAmount(0);
                        break;
                    }
                    final CraftItemStack itemStack = (CraftItemStack)itemAdd.clone();
                    itemStack.setAmount(itemStack.getMaxStackSize());
                    this.setItem(i, CraftItemStack.asNMSCopy((org.bukkit.inventory.ItemStack)itemStack));
                    itemAdd.setAmount(itemAdd.getAmount() - itemStack.getMaxStackSize());
                    if (itemAdd.getAmount() == 0) {
                        break;
                    }
                }
            }
        }
        return itemAdd.getAmount();
    }
    
    public Inventory getBukkitInventory() {
        if (this.bukkitInventory == null) {
            this.bukkitInventory = new CraftInventory((IInventory)this);
        }
        return (Inventory)this.bukkitInventory;
    }
    
    public void dropContentAt(final Location loc) {
        final World world = (World)((CraftWorld)loc.getWorld()).getHandle();
        for (int i = 0; i < this.getSize(); ++i) {
            ItemStack is = this.splitWithoutUpdate(i);
            if (is != null && CraftMagicNumbers.getMaterial(is.getItem()) != Material.AIR) {
                is = is.cloneItemStack();
                final EntityItem itemEntity = new EntityItem(world, loc.getX(), loc.getY(), loc.getZ(), is);
                itemEntity.pickupDelay = 20;
                world.addEntity((Entity)itemEntity);
            }
        }
    }
    
    public ItemStack splitStack(final int slot, final int subtract) {
        if (slot >= this.size || this.items.get(slot) == null) {
            return null;
        }
        if (this.items.get(slot).count <= subtract) {
            final ItemStack itemStack = this.items.get(slot);
            this.items.set(slot, null);
            return itemStack;
        }
        final ItemStack itemStack = this.items.get(slot);
        final ItemStack splittedStack = itemStack.cloneAndSubtract(subtract);
        if (this.items.get(slot).count == 0) {
            this.items.set(slot, null);
        }
        return splittedStack;
    }
    
    public ItemStack[] getContents() {
        final ItemStack[] itemStack = new ItemStack[this.getSize()];
        for (int i = 0; i < this.getSize(); ++i) {
            itemStack[i] = this.items.get(i);
        }
        return itemStack;
    }
    
    public TagCompound save(final TagCompound compound) {
        final List<TagCompound> itemList = new ArrayList<TagCompound>();
        for (int i = 0; i < this.items.size(); ++i) {
            final ItemStack itemStack = this.items.get(i);
            if (itemStack != null) {
                final TagCompound item = ItemStackNBTConverter.itemStackToCompound(itemStack);
                item.getCompoundData().put("Slot", new TagByte((byte)i));
                itemList.add(item);
            }
        }
        compound.getCompoundData().put("Items", new TagList(itemList));
        return compound;
    }
    
    public void load(final TagCompound nbtTagCompound) {
        final TagList items = nbtTagCompound.getAs("Items", TagList.class);
        for (int i = 0; i < items.size(); ++i) {
            final TagCompound itemCompound = items.getTagAs(i, (Class<? extends TagCompound>)TagCompound.class);
            final ItemStack itemStack = ItemStackNBTConverter.compoundToItemStack(itemCompound);
            this.setItem(itemCompound.getAs("Slot", TagByte.class).getByteData(), itemStack);
        }
    }
    
    public boolean a(final EntityHuman entityHuman) {
        return true;
    }
    
    public void startOpen(final EntityHuman paramEntityHuman) {
    }
    
    public void onOpen(final CraftHumanEntity who) {
        this.transaction.add((HumanEntity)who);
    }
    
    public void onClose(final CraftHumanEntity who) {
        this.transaction.remove(who);
        if (this.items.size() > this.size) {
            for (int counterOutside = this.items.size() - 1; counterOutside >= this.size; --counterOutside) {
                if (this.items.get(counterOutside) != null) {
                    for (int counterInside = 0; counterInside < this.size; ++counterInside) {
                        if (this.items.get(counterInside) == null) {
                            this.items.set(counterInside, this.items.get(counterOutside));
                            this.items.set(counterOutside, null);
                        }
                    }
                }
                if (this.items.get(counterOutside) == null) {
                    this.items.remove(counterOutside);
                }
            }
        }
    }
    
    @EventHandler
    void onPluginDisable(final PluginDisableEvent event) {
        if (event.getPlugin().equals((Object)MyPetApi.getPlugin())) {
            this.close();
        }
    }
    
    public void close() {
        if (this.transaction.size() > 0) {
            for (final HumanEntity humanEntity : new ArrayList(this.transaction)) {
                humanEntity.closeInventory();
            }
        }
    }
    
    public void open(final Player player) {
        final EntityPlayer eh = ((CraftPlayer)player).getHandle();
        eh.openContainer((IInventory)this);
    }
    
    public void closeContainer(final EntityHuman paramEntityHuman) {
    }
    
    public List<HumanEntity> getViewers() {
        return this.transaction;
    }
    
    public InventoryHolder getOwner() {
        return null;
    }
    
    public int getMaxStackSize() {
        return this.stackSize;
    }
    
    public void setMaxStackSize(final int i) {
        this.stackSize = i;
    }
    
    public ItemStack splitWithoutUpdate(final int i) {
        if (this.items.get(i) != null) {
            final ItemStack itemstack = this.items.get(i);
            this.items.set(i, null);
            return itemstack;
        }
        return null;
    }
    
    public void update() {
    }
    
    public boolean b(final int paramInt, final ItemStack paramItemStack) {
        return true;
    }
    
    public int getProperty(final int i) {
        return 0;
    }
    
    public void b(final int i, final int i1) {
    }
    
    public int g() {
        return 0;
    }
    
    public void l() {
    }
    
    public boolean hasCustomName() {
        return this.inventroyName != null;
    }
    
    public IChatBaseComponent getScoreboardDisplayName() {
        return (IChatBaseComponent)new ChatComponentText(this.inventroyName);
    }
}
