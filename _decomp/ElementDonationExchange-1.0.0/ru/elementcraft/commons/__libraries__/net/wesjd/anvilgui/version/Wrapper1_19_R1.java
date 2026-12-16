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
import org.bukkit.craftbukkit.v1_19_R1.CraftWorld;
import net.minecraft.world.inventory.ContainerAnvil;
import net.minecraft.world.inventory.Container;
import net.minecraft.network.protocol.game.PacketPlayOutExperience;
import net.minecraft.network.protocol.game.PacketPlayOutCloseWindow;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutOpenWindow;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.world.inventory.Containers;
import net.minecraft.world.entity.player.EntityHuman;
import org.bukkit.craftbukkit.v1_19_R1.event.CraftEventFactory;
import ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version.special.AnvilContainer1_19_1_R1;
import org.bukkit.craftbukkit.v1_19_R1.entity.CraftPlayer;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;

public final class Wrapper1_19_R1 implements VersionWrapper
{
    private final boolean IS_ONE_NINETEEN_ONE;
    
    public Wrapper1_19_R1() {
        this.IS_ONE_NINETEEN_ONE = (Bukkit.getBukkitVersion().contains("1.19.1") || Bukkit.getBukkitVersion().contains("1.19.2"));
    }
    
    private int getRealNextContainerId(final Player player) {
        return this.toNMS(player).nextContainerCounter();
    }
    
    private EntityPlayer toNMS(final Player player) {
        return ((CraftPlayer)player).getHandle();
    }
    
    @Override
    public int getNextContainerId(final Player player, final AnvilContainerWrapper container) {
        if (this.IS_ONE_NINETEEN_ONE) {
            return ((AnvilContainer1_19_1_R1)container).getContainerId();
        }
        return ((AnvilContainer)container).getContainerId();
    }
    
    @Override
    public void handleInventoryCloseEvent(final Player player) {
        CraftEventFactory.handleInventoryCloseEvent((EntityHuman)this.toNMS(player));
        this.toNMS(player).r();
    }
    
    @Override
    public void sendPacketOpenWindow(final Player player, final int containerId, final Object inventoryTitle) {
        this.toNMS(player).b.a((Packet)new PacketPlayOutOpenWindow(containerId, Containers.h, (IChatBaseComponent)inventoryTitle));
    }
    
    @Override
    public void sendPacketCloseWindow(final Player player, final int containerId) {
        this.toNMS(player).b.a((Packet)new PacketPlayOutCloseWindow(containerId));
    }
    
    @Override
    public void sendPacketExperienceChange(final Player player, final int experienceLevel) {
        this.toNMS(player).b.a((Packet)new PacketPlayOutExperience(0.0f, 0, experienceLevel));
    }
    
    @Override
    public void setActiveContainerDefault(final Player player) {
        this.toNMS(player).bU = (Container)this.toNMS(player).bT;
    }
    
    @Override
    public void setActiveContainer(final Player player, final AnvilContainerWrapper container) {
        this.toNMS(player).bU = (Container)container;
    }
    
    @Override
    public void setActiveContainerId(final AnvilContainerWrapper container, final int containerId) {
    }
    
    @Override
    public void addActiveContainerSlotListener(final AnvilContainerWrapper container, final Player player) {
        this.toNMS(player).a((Container)container);
    }
    
    @Override
    public AnvilContainerWrapper newContainerAnvil(final Player player, final Object title) {
        if (this.IS_ONE_NINETEEN_ONE) {
            return new AnvilContainer1_19_1_R1(player, this.getRealNextContainerId(player), (IChatBaseComponent)title);
        }
        return new AnvilContainer(player, this.getRealNextContainerId(player), (IChatBaseComponent)title);
    }
    
    @Override
    public Object literalChatComponent(final String content) {
        return IChatBaseComponent.b(content);
    }
    
    @Override
    public Object jsonChatComponent(final String json) {
        return IChatBaseComponent.ChatSerializer.a(json);
    }
    
    private static class AnvilContainer extends ContainerAnvil implements AnvilContainerWrapper
    {
        public AnvilContainer(final Player player, final int containerId, final IChatBaseComponent guiTitle) {
            super(containerId, ((CraftPlayer)player).getHandle().fB(), ContainerAccess.a((World)((CraftWorld)player.getWorld()).getHandle(), new BlockPosition(0, 0, 0)));
            this.checkReachable = false;
            this.setTitle(guiTitle);
        }
        
        public void l() {
            final Slot output = this.b(2);
            if (!output.f()) {
                output.e(this.b(0).e().o());
            }
            this.w.a(0);
            this.b();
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
            final Slot inputLeft = this.b(0);
            if (inputLeft.f()) {
                inputLeft.e().a((IChatBaseComponent)IChatBaseComponent.b(text));
            }
        }
        
        public Inventory getBukkitInventory() {
            return this.getBukkitView().getTopInventory();
        }
    }
}
