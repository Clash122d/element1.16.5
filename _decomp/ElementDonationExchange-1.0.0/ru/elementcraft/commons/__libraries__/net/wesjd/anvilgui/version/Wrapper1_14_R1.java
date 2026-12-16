// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version;

import org.bukkit.inventory.Inventory;
import net.minecraft.server.v1_14_R1.IInventory;
import net.minecraft.server.v1_14_R1.Slot;
import net.minecraft.server.v1_14_R1.World;
import net.minecraft.server.v1_14_R1.ContainerAccess;
import net.minecraft.server.v1_14_R1.BlockPosition;
import org.bukkit.craftbukkit.v1_14_R1.CraftWorld;
import net.minecraft.server.v1_14_R1.ContainerAnvil;
import org.bukkit.craftbukkit.v1_14_R1.entity.CraftPlayer;
import net.minecraft.server.v1_14_R1.EntityPlayer;
import net.minecraft.server.v1_14_R1.ChatComponentText;
import net.minecraft.server.v1_14_R1.ICrafting;
import net.minecraft.server.v1_14_R1.Container;
import net.minecraft.server.v1_14_R1.PacketPlayOutExperience;
import net.minecraft.server.v1_14_R1.PacketPlayOutCloseWindow;
import net.minecraft.server.v1_14_R1.Packet;
import net.minecraft.server.v1_14_R1.PacketPlayOutOpenWindow;
import net.minecraft.server.v1_14_R1.IChatBaseComponent;
import net.minecraft.server.v1_14_R1.Containers;
import net.minecraft.server.v1_14_R1.EntityHuman;
import org.bukkit.craftbukkit.v1_14_R1.event.CraftEventFactory;
import ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version.special.AnvilContainer1_14_4_R1;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;

public class Wrapper1_14_R1 implements VersionWrapper
{
    private final boolean IS_ONE_FOURTEEN;
    
    public Wrapper1_14_R1() {
        this.IS_ONE_FOURTEEN = Bukkit.getBukkitVersion().contains("1.14.4");
    }
    
    private int getRealNextContainerId(final Player player) {
        return this.toNMS(player).nextContainerCounter();
    }
    
    @Override
    public int getNextContainerId(final Player player, final AnvilContainerWrapper container) {
        if (this.IS_ONE_FOURTEEN) {
            return ((AnvilContainer1_14_4_R1)container).getContainerId();
        }
        return ((AnvilContainer)container).getContainerId();
    }
    
    @Override
    public void handleInventoryCloseEvent(final Player player) {
        CraftEventFactory.handleInventoryCloseEvent((EntityHuman)this.toNMS(player));
        this.toNMS(player).m();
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
        if (this.IS_ONE_FOURTEEN) {
            return new AnvilContainer1_14_4_R1(player, this.getRealNextContainerId(player), (IChatBaseComponent)guiTitle);
        }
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
        public AnvilContainer(final Player player, final IChatBaseComponent guiTitle) {
            super(Wrapper1_14_R1.this.getRealNextContainerId(player), ((CraftPlayer)player).getHandle().inventory, ContainerAccess.at((World)((CraftWorld)player.getWorld()).getHandle(), new BlockPosition(0, 0, 0)));
            this.checkReachable = false;
            this.setTitle(guiTitle);
        }
        
        public void e() {
            final Slot output = this.getSlot(2);
            if (!output.hasItem()) {
                final Slot input = this.getSlot(0);
                if (input.hasItem()) {
                    output.set(input.getItem().cloneItemStack());
                }
            }
            this.levelCost.a(0);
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
        
        public Inventory getBukkitInventory() {
            return this.getBukkitView().getTopInventory();
        }
    }
}
