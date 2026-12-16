// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version;

import org.bukkit.inventory.Inventory;
import net.minecraft.server.v1_7_R4.Slot;
import net.minecraft.server.v1_7_R4.ContainerAnvil;
import org.bukkit.craftbukkit.v1_7_R4.entity.CraftPlayer;
import net.minecraft.server.v1_7_R4.EntityPlayer;
import net.minecraft.server.v1_7_R4.ICrafting;
import net.minecraft.server.v1_7_R4.Container;
import net.minecraft.server.v1_7_R4.PacketPlayOutExperience;
import net.minecraft.server.v1_7_R4.PacketPlayOutCloseWindow;
import net.minecraft.server.v1_7_R4.Packet;
import net.minecraft.server.v1_7_R4.PacketPlayOutOpenWindow;
import net.minecraft.server.v1_7_R4.EntityHuman;
import org.bukkit.craftbukkit.v1_7_R4.event.CraftEventFactory;
import org.bukkit.entity.Player;

public class Wrapper1_7_R4 implements VersionWrapper
{
    @Override
    public int getNextContainerId(final Player player, final AnvilContainerWrapper container) {
        return this.toNMS(player).nextContainerCounter();
    }
    
    @Override
    public void handleInventoryCloseEvent(final Player player) {
        CraftEventFactory.handleInventoryCloseEvent((EntityHuman)this.toNMS(player));
        this.toNMS(player).m();
    }
    
    @Override
    public void sendPacketOpenWindow(final Player player, final int containerId, final Object guiTitle) {
        this.toNMS(player).playerConnection.sendPacket((Packet)new PacketPlayOutOpenWindow(containerId, 8, "", 9, false));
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
        this.toNMS(player).activeContainer = this.toNMS(player).defaultContainer;
    }
    
    @Override
    public void setActiveContainer(final Player player, final AnvilContainerWrapper container) {
        this.toNMS(player).activeContainer = (Container)container;
    }
    
    @Override
    public void setActiveContainerId(final AnvilContainerWrapper container, final int containerId) {
        ((Container)container).windowId = containerId;
    }
    
    @Override
    public void addActiveContainerSlotListener(final AnvilContainerWrapper container, final Player player) {
        ((Container)container).addSlotListener((ICrafting)this.toNMS(player));
    }
    
    @Override
    public AnvilContainerWrapper newContainerAnvil(final Player player, final Object guiTitle) {
        return new AnvilContainer((EntityHuman)this.toNMS(player));
    }
    
    @Override
    public boolean isCustomTitleSupported() {
        return false;
    }
    
    @Override
    public Object literalChatComponent(final String content) {
        return null;
    }
    
    @Override
    public Object jsonChatComponent(final String json) {
        return null;
    }
    
    private EntityPlayer toNMS(final Player player) {
        return ((CraftPlayer)player).getHandle();
    }
    
    private class AnvilContainer extends ContainerAnvil implements AnvilContainerWrapper
    {
        public AnvilContainer(final EntityHuman entityhuman) {
            super(entityhuman.inventory, entityhuman.world, 0, 0, 0, entityhuman);
        }
        
        public void e() {
            final Slot output = this.getSlot(2);
            if (!output.hasItem()) {
                final Slot input = this.getSlot(0);
                if (input.hasItem()) {
                    output.set(input.getItem().cloneItemStack());
                }
            }
            this.a = 0;
            this.b();
        }
        
        public boolean a(final EntityHuman human) {
            return true;
        }
        
        public void b(final EntityHuman entityhuman) {
        }
        
        public Inventory getBukkitInventory() {
            return this.getBukkitView().getTopInventory();
        }
    }
}
