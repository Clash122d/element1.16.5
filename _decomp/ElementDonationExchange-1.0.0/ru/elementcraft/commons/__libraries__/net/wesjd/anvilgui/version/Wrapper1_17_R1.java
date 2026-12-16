// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version;

import org.bukkit.inventory.Inventory;
import net.minecraft.world.IInventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.level.World;
import net.minecraft.world.inventory.ContainerAccess;
import net.minecraft.core.BlockPosition;
import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import net.minecraft.world.inventory.ContainerAnvil;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.network.chat.ChatComponentText;
import net.minecraft.world.inventory.Container;
import net.minecraft.network.protocol.game.PacketPlayOutExperience;
import net.minecraft.network.protocol.game.PacketPlayOutCloseWindow;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutOpenWindow;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.world.inventory.Containers;
import net.minecraft.world.entity.player.EntityHuman;
import org.bukkit.craftbukkit.v1_17_R1.event.CraftEventFactory;
import ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version.special.AnvilContainer1_17_1_R1;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;

public class Wrapper1_17_R1 implements VersionWrapper
{
    private final boolean IS_ONE_SEVENTEEN_ONE;
    
    public Wrapper1_17_R1() {
        this.IS_ONE_SEVENTEEN_ONE = Bukkit.getBukkitVersion().contains("1.17.1");
    }
    
    private int getRealNextContainerId(final Player player) {
        return this.toNMS(player).nextContainerCounter();
    }
    
    @Override
    public int getNextContainerId(final Player player, final AnvilContainerWrapper container) {
        if (this.IS_ONE_SEVENTEEN_ONE) {
            return ((AnvilContainer1_17_1_R1)container).getContainerId();
        }
        return ((AnvilContainer)container).getContainerId();
    }
    
    @Override
    public void handleInventoryCloseEvent(final Player player) {
        CraftEventFactory.handleInventoryCloseEvent((EntityHuman)this.toNMS(player));
        this.toNMS(player).o();
    }
    
    @Override
    public void sendPacketOpenWindow(final Player player, final int containerId, final Object guiTitle) {
        this.toNMS(player).b.sendPacket((Packet)new PacketPlayOutOpenWindow(containerId, Containers.h, (IChatBaseComponent)guiTitle));
    }
    
    @Override
    public void sendPacketCloseWindow(final Player player, final int containerId) {
        this.toNMS(player).b.sendPacket((Packet)new PacketPlayOutCloseWindow(containerId));
    }
    
    @Override
    public void sendPacketExperienceChange(final Player player, final int experienceLevel) {
        this.toNMS(player).b.sendPacket((Packet)new PacketPlayOutExperience(0.0f, 0, experienceLevel));
    }
    
    @Override
    public void setActiveContainerDefault(final Player player) {
        this.toNMS(player).bV = (Container)this.toNMS(player).bU;
    }
    
    @Override
    public void setActiveContainer(final Player player, final AnvilContainerWrapper container) {
        this.toNMS(player).bV = (Container)container;
    }
    
    @Override
    public void setActiveContainerId(final AnvilContainerWrapper container, final int containerId) {
    }
    
    @Override
    public void addActiveContainerSlotListener(final AnvilContainerWrapper container, final Player player) {
        this.toNMS(player).initMenu((Container)container);
    }
    
    @Override
    public AnvilContainerWrapper newContainerAnvil(final Player player, final Object guiTitle) {
        if (this.IS_ONE_SEVENTEEN_ONE) {
            return new AnvilContainer1_17_1_R1(player, this.getRealNextContainerId(player), (IChatBaseComponent)guiTitle);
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
            super(Wrapper1_17_R1.this.getRealNextContainerId(player), ((CraftPlayer)player).getHandle().getInventory(), ContainerAccess.at((World)((CraftWorld)player.getWorld()).getHandle(), new BlockPosition(0, 0, 0)));
            this.checkReachable = false;
            this.setTitle(guiTitle);
        }
        
        public void i() {
            final Slot output = this.getSlot(2);
            if (!output.hasItem()) {
                final Slot input = this.getSlot(0);
                if (input.hasItem()) {
                    output.set(input.getItem().cloneItemStack());
                }
            }
            this.w.set(0);
            this.updateInventory();
            this.d();
        }
        
        public void b(final EntityHuman player) {
        }
        
        protected void a(final EntityHuman player, final IInventory container) {
        }
        
        public int getContainerId() {
            return this.j;
        }
        
        public String getRenameText() {
            return this.v;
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
