// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_16_5.inventory;

import java.lang.reflect.Field;
import org.by1337.blib.util.invoke.LambdaMetafactoryUtil;
import net.minecraft.server.v1_16_R3.Slot;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftInventoryPlayer;
import net.minecraft.server.v1_16_R3.PacketPlayOutSetSlot;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftInventory;
import net.minecraft.server.v1_16_R3.Container;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import java.util.Iterator;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.PacketPlayOutOpenWindow;
import io.papermc.paper.adventure.PaperAdventure;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.entity.HumanEntity;
import java.util.Collection;
import java.util.ArrayList;
import net.kyori.adventure.text.Component;
import org.bukkit.inventory.Inventory;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import java.util.function.BiConsumer;
import org.by1337.blib.inventory.InventoryUtil;

public class InventoryUtilV1_16_5 implements InventoryUtil
{
    private static final BiConsumer<EntityPlayer, Integer> CONTAINER_UPDATE_DELAY;
    
    @Override
    public void sendFakeTitle(final Inventory inventory, final Component newTitle) {
        for (final HumanEntity humanEntity : new ArrayList(inventory.getViewers())) {
            if (humanEntity instanceof final CraftPlayer craftPlayer) {
                final EntityPlayer entityPlayer = craftPlayer.getHandle();
                final PacketPlayOutOpenWindow packet = new PacketPlayOutOpenWindow(entityPlayer.activeContainer.windowId, entityPlayer.activeContainer.getType(), PaperAdventure.asVanilla(newTitle));
                entityPlayer.playerConnection.sendPacket((Packet)packet);
                entityPlayer.updateInventory(entityPlayer.activeContainer);
            }
        }
    }
    
    @Override
    public void setPacketItem(final Inventory inventory, final Player player, final ItemStack itemStack, int index) {
        if (inventory instanceof PlayerInventory) {
            if (index < net.minecraft.server.v1_16_R3.PlayerInventory.getHotbarSize()) {
                index += 36;
            }
            else if (index > 39) {
                index += 5;
            }
            else if (index > 35) {
                index = 8 - (index - 36);
            }
        }
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutSetSlot((inventory instanceof PlayerInventory) ? 0 : ((Container)((CraftInventory)inventory).getInventory()).windowId, index, CraftItemStack.asNMSCopy(itemStack)));
    }
    
    public void setPacketItemInCursor(final Player player, final ItemStack itemStack) {
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutSetSlot(-1, -1, CraftItemStack.asNMSCopy(itemStack)));
    }
    
    public void silentSetItem(final Inventory inventory, final ItemStack itemStack, final int slot) {
        if (inventory instanceof PlayerInventory) {
            final CraftInventoryPlayer inv = (CraftInventoryPlayer)inventory;
            inv.getInventory().setItem(slot, CraftItemStack.asNMSCopy(itemStack));
        }
        else {
            final Container menu = (Container)((CraftInventory)inventory).getInventory();
            final net.minecraft.server.v1_16_R3.ItemStack nmsItem = CraftItemStack.asNMSCopy(itemStack);
            menu.slots.get(slot).set(nmsItem);
            menu.items.set(slot, (Object)nmsItem);
        }
    }
    
    @Override
    public void flushInv(final Player player) {
        ((CraftPlayer)player).getHandle().activeContainer.c();
    }
    
    @Override
    public void disableAutoFlush(final Player player) {
        InventoryUtilV1_16_5.CONTAINER_UPDATE_DELAY.accept(((CraftPlayer)player).getHandle(), Integer.MAX_VALUE);
    }
    
    @Override
    public void enableAutoFlush(final Player player) {
        final CraftPlayer craftPlayer = (CraftPlayer)player;
        InventoryUtilV1_16_5.CONTAINER_UPDATE_DELAY.accept(craftPlayer.getHandle(), craftPlayer.getHandle().world.paperConfig.containerUpdateTickRate);
    }
    
    static {
        try {
            final Field field = EntityPlayer.class.getDeclaredField("containerUpdateDelay");
            field.setAccessible(true);
            CONTAINER_UPDATE_DELAY = LambdaMetafactoryUtil.setterOf(field);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
}
