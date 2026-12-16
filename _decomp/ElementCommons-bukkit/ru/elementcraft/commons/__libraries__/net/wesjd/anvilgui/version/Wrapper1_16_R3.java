// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version;

import org.bukkit.inventory.Inventory;
import net.minecraft.server.v1_16_R3.IInventory;
import net.minecraft.server.v1_16_R3.Slot;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.ContainerAccess;
import net.minecraft.server.v1_16_R3.BlockPosition;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.inventory.ItemStack;
import java.util.function.Function;
import net.minecraft.server.v1_16_R3.ContainerAnvil;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import net.minecraft.server.v1_16_R3.ChatComponentText;
import net.minecraft.server.v1_16_R3.ICrafting;
import net.minecraft.server.v1_16_R3.Container;
import net.minecraft.server.v1_16_R3.PacketPlayOutExperience;
import net.minecraft.server.v1_16_R3.PacketPlayOutCloseWindow;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.PacketPlayOutOpenWindow;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import net.minecraft.server.v1_16_R3.Containers;
import net.minecraft.server.v1_16_R3.EntityHuman;
import org.bukkit.craftbukkit.v1_16_R3.event.CraftEventFactory;
import org.bukkit.entity.Player;

public class Wrapper1_16_R3 implements VersionWrapper
{
    private int getRealNextContainerId(final Player player) {
        return this.toNMS(player).nextContainerCounter();
    }
    
    @Override
    public int getNextContainerId(final Player player, final AnvilContainerWrapper container) {
        return ((AnvilContainer)container).getContainerId();
    }
    
    @Override
    public void handleInventoryCloseEvent(final Player player) {
        CraftEventFactory.handleInventoryCloseEvent((EntityHuman)this.toNMS(player));
        this.toNMS(player).o();
    }
    
    @Override
    public void sendPacketOpenWindow(final Player player, final int containerId, final Object guiTitle) {
        this.toNMS(player).playerConnection.sendPacket((Packet)new PacketPlayOutOpenWindow(containerId, Containers.ANVIL, (IChatBaseComponent)guiTitle));
    }
    
    @Override
    public void sendPacketCloseWindow(final Player player, final int containerId) {
        this.toNMS(player).playerConnection.sendPacket((Packet)new PacketPlayOutCloseWindow(containerId));
    }
    
    @Override
    public void sendPacketExperienceChange(final Player player, final int experienceLevel) {
        this.toNMS(player).playerConnection.sendPacket((Packet)new PacketPlayOutExperience(0.0f, 0, experienceLevel));
    }
    
    @Override
    public void setActiveContainerDefault(final Player player) {
        this.toNMS(player).activeContainer = (Container)this.toNMS(player).defaultContainer;
    }
    
    @Override
    public void setActiveContainer(final Player player, final AnvilContainerWrapper container) {
        this.toNMS(player).activeContainer = (Container)container;
    }
    
    @Override
    public void setActiveContainerId(final AnvilContainerWrapper container, final int containerId) {
    }
    
    @Override
    public void addActiveContainerSlotListener(final AnvilContainerWrapper container, final Player player) {
        ((Container)container).addSlotListener((ICrafting)this.toNMS(player));
    }
    
    @Override
    public AnvilContainerWrapper newContainerAnvil(final Player player, final Object guiTitle) {
        return new AnvilContainer(player, (IChatBaseComponent)guiTitle);
    }
    
    @Override
    public Object literalChatComponent(final String content) {
        return new ChatComponentText(content);
    }
    
    @Override
    public Object jsonChatComponent(final String json) {
        return IChatBaseComponent.ChatSerializer.a(json);
    }
    
    private EntityPlayer toNMS(final Player player) {
        return ((CraftPlayer)player).getHandle();
    }
    
    private class AnvilContainer extends ContainerAnvil implements AnvilContainerWrapper
    {
        private Function<String, ItemStack> renameVisitor;
        
        public AnvilContainer(final Player player, final IChatBaseComponent guiTitle) {
            super(Wrapper1_16_R3.this.getRealNextContainerId(player), ((CraftPlayer)player).getHandle().inventory, ContainerAccess.at((World)((CraftWorld)player.getWorld()).getHandle(), new BlockPosition(0, 0, 0)));
            this.checkReachable = false;
            this.setTitle(guiTitle);
        }
        
        public void setLeftItem(final ItemStack item) {
            this.getSlot(0).set(CraftItemStack.asNMSCopy(item));
        }
        
        public void setMiddleItem(final ItemStack item) {
            this.getSlot(1).set(CraftItemStack.asNMSCopy(item));
        }
        
        public void setRightItem(final ItemStack item) {
            this.getSlot(2).set(CraftItemStack.asNMSCopy(item));
        }
        
        public void e() {
            final Slot output = this.getSlot(2);
            if (!output.hasItem()) {
                final Slot input = this.getSlot(0);
                if (input.hasItem()) {
                    output.set(input.getItem().cloneItemStack());
                }
            }
            this.levelCost.set(0);
            this.c();
        }
        
        public void b(final EntityHuman entityhuman) {
        }
        
        protected void a(final EntityHuman entityhuman, final World world, final IInventory iinventory) {
        }
        
        public int getContainerId() {
            return this.windowId;
        }
        
        public String getRenameText() {
            return this.renameText;
        }
        
        public void setRenameText(final String text) {
            final Slot inputLeft = this.getSlot(0);
            if (inputLeft.hasItem()) {
                inputLeft.getItem().a((IChatBaseComponent)new ChatComponentText(text));
            }
        }
        
        public void setRenameVisitor(final Function<String, ItemStack> renameVisitor) {
            this.renameVisitor = renameVisitor;
        }
        
        public Inventory getBukkitInventory() {
            return this.getBukkitView().getTopInventory();
        }
        
        public void a(final String s) {
            if (this.renameVisitor == null) {
                super.a(s);
                return;
            }
            final ItemStack item = this.renameVisitor.apply(s);
            if (item == null) {
                super.a(s);
                return;
            }
            this.renameText = s;
            this.getSlot(2).set(CraftItemStack.asNMSCopy(item));
        }
    }
}
