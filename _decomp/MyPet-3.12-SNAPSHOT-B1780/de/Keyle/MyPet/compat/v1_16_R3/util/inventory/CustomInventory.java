// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.util.inventory;

import org.bukkit.inventory.InventoryHolder;
import net.minecraft.server.v1_16_R3.Container;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import net.minecraft.server.v1_16_R3.ICrafting;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import net.minecraft.server.v1_16_R3.PacketPlayOutOpenWindow;
import net.minecraft.server.v1_16_R3.ChatComponentText;
import net.minecraft.server.v1_16_R3.Containers;
import org.bukkit.craftbukkit.v1_16_R3.event.CraftEventFactory;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftContainer;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import java.util.Iterator;
import java.util.Collection;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftHumanEntity;
import net.minecraft.server.v1_16_R3.EntityHuman;
import de.Keyle.MyPet.util.nbt.TagBase;
import de.Keyle.MyPet.util.nbt.TagList;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import java.util.LinkedList;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.EntityItem;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.Location;
import org.bukkit.inventory.Inventory;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import org.apache.commons.lang.StringUtils;
import de.Keyle.MyPet.api.Util;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftInventory;
import org.bukkit.entity.HumanEntity;
import java.util.List;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.NonNullList;
import de.Keyle.MyPet.api.util.Compat;
import org.bukkit.event.Listener;
import net.minecraft.server.v1_16_R3.IInventory;

@Compat("v1_16_R3")
public class CustomInventory implements IInventory, Listener, de.Keyle.MyPet.api.util.inventory.CustomInventory
{
    private String inventroyName;
    private final NonNullList<ItemStack> items;
    private int size;
    private int stackSize;
    private final List<HumanEntity> transaction;
    private CraftInventory bukkitInventory;
    
    public CustomInventory() {
        this.inventroyName = "";
        this.items = (NonNullList<ItemStack>)NonNullList.a(64, (Object)ItemStack.b);
        this.size = 0;
        this.stackSize = 64;
        this.transaction = new ArrayList<HumanEntity>();
        this.bukkitInventory = null;
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
    }
    
    public CustomInventory(final int size, final String name) {
        this();
        this.setSize(size);
        this.setName(name);
    }
    
    public int getSize() {
        return this.size;
    }
    
    public void setSize(int size) {
        size /= (int)9.0;
        size *= 9;
        this.size = Util.clamp(size, 9, 54);
        for (int i = this.items.size(); i < this.size; ++i) {
            this.items.set(i, (Object)ItemStack.b);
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
            return (ItemStack)this.items.get(i);
        }
        return ItemStack.b;
    }
    
    public void setItem(final int i, final ItemStack itemStack) {
        if (i < this.items.size()) {
            this.items.set(i, (Object)itemStack);
        }
        else {
            this.items.add(i, (Object)itemStack);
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
                if (this.getItem(i) == ItemStack.b) {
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
            this.bukkitInventory = new CraftInventory(this) {
                public String getTitle() {
                    return CustomInventory.this.inventroyName;
                }
                
                public String getName() {
                    return CustomInventory.this.inventroyName;
                }
            };
        }
        return (Inventory)this.bukkitInventory;
    }
    
    public void dropContentAt(final Location loc) {
        final World world = (World)((CraftWorld)loc.getWorld()).getHandle();
        for (int i = 0; i < this.getSize(); ++i) {
            ItemStack is = this.splitWithoutUpdate(i);
            if (is != null && !is.isEmpty()) {
                is = is.cloneItemStack();
                final EntityItem itemEntity = new EntityItem(world, loc.getX(), loc.getY(), loc.getZ(), is);
                itemEntity.pickupDelay = 20;
                world.addEntity((Entity)itemEntity);
            }
        }
    }
    
    public ItemStack splitStack(final int slot, final int subtract) {
        if (slot >= this.size || this.items.get(slot) == ItemStack.b) {
            return ItemStack.b;
        }
        if (((ItemStack)this.items.get(slot)).getCount() <= subtract) {
            final ItemStack itemStack = (ItemStack)this.items.get(slot);
            this.items.set(slot, (Object)ItemStack.b);
            return itemStack;
        }
        final ItemStack splittedStack = ((ItemStack)this.items.get(slot)).cloneAndSubtract(subtract);
        if (((ItemStack)this.items.get(slot)).getCount() == 0) {
            this.items.set(slot, (Object)ItemStack.b);
        }
        return splittedStack;
    }
    
    public List<ItemStack> getContents() {
        final List<ItemStack> itemStack = new LinkedList<ItemStack>();
        for (int i = 0; i < this.getSize(); ++i) {
            itemStack.add(i, (ItemStack)this.items.get(i));
        }
        return itemStack;
    }
    
    public TagCompound save(final TagCompound compound) {
        final List<TagCompound> itemList = new ArrayList<TagCompound>();
        for (int i = 0; i < this.items.size(); ++i) {
            final ItemStack itemStack = (ItemStack)this.items.get(i);
            if (itemStack != ItemStack.b) {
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
    
    public void onOpen(final CraftHumanEntity who) {
        this.transaction.add((HumanEntity)who);
    }
    
    public void onClose(final CraftHumanEntity who) {
        this.transaction.remove(who);
        if (this.items.size() > this.size) {
            for (int counterOutside = this.items.size() - 1; counterOutside >= this.size; --counterOutside) {
                if (this.items.get(counterOutside) != ItemStack.b) {
                    for (int counterInside = 0; counterInside < this.size; ++counterInside) {
                        if (this.items.get(counterInside) == ItemStack.b) {
                            this.items.set(counterInside, (Object)this.items.get(counterOutside));
                            this.items.set(counterOutside, (Object)ItemStack.b);
                        }
                    }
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
        final EntityPlayer entityPlayer = ((CraftPlayer)player).getHandle();
        Container container = (Container)new CraftContainer(this.getBukkitInventory(), (EntityHuman)entityPlayer, entityPlayer.nextContainerCounter());
        container = CraftEventFactory.callInventoryOpenEvent(entityPlayer, container);
        if (container != null) {
            Containers customSize = Containers.GENERIC_9X1;
            switch (this.getSize()) {
                case 18: {
                    customSize = Containers.GENERIC_9X2;
                    break;
                }
                case 27: {
                    customSize = Containers.GENERIC_9X3;
                    break;
                }
                case 36: {
                    customSize = Containers.GENERIC_9X4;
                    break;
                }
                case 45: {
                    customSize = Containers.GENERIC_9X5;
                    break;
                }
                case 54: {
                    customSize = Containers.GENERIC_9X6;
                    break;
                }
            }
            entityPlayer.playerConnection.sendPacket((Packet)new PacketPlayOutOpenWindow(container.windowId, customSize, (IChatBaseComponent)new ChatComponentText(this.getName())));
            (entityPlayer.activeContainer = container).addSlotListener((ICrafting)entityPlayer);
        }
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
    
    public Location getLocation() {
        return null;
    }
    
    public ItemStack splitWithoutUpdate(final int i) {
        if (this.items.get(i) != ItemStack.b) {
            final ItemStack itemstack = (ItemStack)this.items.get(i);
            this.items.set(i, (Object)ItemStack.b);
            return itemstack;
        }
        return ItemStack.b;
    }
    
    public void update() {
    }
    
    public void clear() {
    }
    
    public boolean isNotEmpty() {
        return !this.isEmpty();
    }
    
    public boolean isEmpty() {
        return this.items.size() == 0;
    }
}
