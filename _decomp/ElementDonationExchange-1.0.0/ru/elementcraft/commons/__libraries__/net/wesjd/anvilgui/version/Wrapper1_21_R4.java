// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version;

import org.bukkit.inventory.Inventory;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.IInventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.level.World;
import net.minecraft.world.inventory.ContainerAccess;
import net.minecraft.core.BlockPosition;
import org.bukkit.craftbukkit.v1_21_R4.CraftWorld;
import net.minecraft.world.inventory.ContainerAnvil;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.IRegistryCustom;
import net.minecraft.world.inventory.Container;
import net.minecraft.network.protocol.game.PacketPlayOutExperience;
import net.minecraft.network.protocol.game.PacketPlayOutCloseWindow;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutOpenWindow;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.world.inventory.Containers;
import java.lang.reflect.Method;
import net.minecraft.world.entity.player.EntityHuman;
import org.bukkit.craftbukkit.v1_21_R4.event.CraftEventFactory;
import org.bukkit.craftbukkit.v1_21_R4.entity.CraftPlayer;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.entity.Player;

public final class Wrapper1_21_R4 implements VersionWrapper
{
    private int getRealNextContainerId(final Player player) {
        return this.toNMS(player).nextContainerCounter();
    }
    
    private EntityPlayer toNMS(final Player player) {
        return ((CraftPlayer)player).getHandle();
    }
    
    @Override
    public int getNextContainerId(final Player player, final AnvilContainerWrapper container) {
        return ((AnvilContainer)container).getContainerId();
    }
    
    @Override
    public void handleInventoryCloseEvent(final Player player) {
        try {
            CraftEventFactory.handleInventoryCloseEvent((EntityHuman)this.toNMS(player));
        }
        catch (final NoSuchMethodError ignored) {
            try {
                final Class<?> inventoryCloseEventReasonClass = Class.forName("org.bukkit.event.inventory.InventoryCloseEvent$Reason");
                final Method handleInventoryCloseEventMethod = CraftEventFactory.class.getMethod("handleInventoryCloseEvent", EntityHuman.class, inventoryCloseEventReasonClass);
                handleInventoryCloseEventMethod.invoke(null, this.toNMS(player), inventoryCloseEventReasonClass.getField("UNKNOWN").get(null));
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
        this.toNMS(player).p();
    }
    
    @Override
    public void sendPacketOpenWindow(final Player player, final int containerId, final Object inventoryTitle) {
        this.toNMS(player).f.b((Packet)new PacketPlayOutOpenWindow(containerId, Containers.i, (IChatBaseComponent)inventoryTitle));
    }
    
    @Override
    public void sendPacketCloseWindow(final Player player, final int containerId) {
        this.toNMS(player).f.b((Packet)new PacketPlayOutCloseWindow(containerId));
    }
    
    @Override
    public void sendPacketExperienceChange(final Player player, final int experienceLevel) {
        this.toNMS(player).f.b((Packet)new PacketPlayOutExperience(0.0f, 0, experienceLevel));
    }
    
    @Override
    public void setActiveContainerDefault(final Player player) {
        this.toNMS(player).bR = (Container)this.toNMS(player).bQ;
    }
    
    @Override
    public void setActiveContainer(final Player player, final AnvilContainerWrapper container) {
        this.toNMS(player).bR = (Container)container;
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
        return new AnvilContainer(player, this.getRealNextContainerId(player), (IChatBaseComponent)title);
    }
    
    @Override
    public Object literalChatComponent(final String content) {
        return IChatBaseComponent.b(content);
    }
    
    @Override
    public Object jsonChatComponent(final String json) {
        return IChatBaseComponent.ChatSerializer.a(json, (HolderLookup.a)IRegistryCustom.b);
    }
    
    private static class AnvilContainer extends ContainerAnvil implements AnvilContainerWrapper
    {
        public AnvilContainer(final Player player, final int containerId, final IChatBaseComponent guiTitle) {
            super(containerId, ((CraftPlayer)player).getHandle().gj(), ContainerAccess.a((World)((CraftWorld)player.getWorld()).getHandle(), new BlockPosition(0, 0, 0)));
            this.checkReachable = false;
            this.setTitle(guiTitle);
        }
        
        public void l() {
            final Slot output = this.b(2);
            if (!output.h()) {
                output.f(this.b(0).g().v());
            }
            this.y.a(0);
            this.b();
            this.d();
        }
        
        public void a(final EntityHuman player) {
        }
        
        protected void a(final EntityHuman player, final IInventory container) {
        }
        
        public int getContainerId() {
            return this.l;
        }
        
        public String getRenameText() {
            return this.x;
        }
        
        public void setRenameText(final String text) {
            final Slot inputLeft = this.b(0);
            if (inputLeft.h()) {
                inputLeft.g().b(DataComponents.g, (Object)IChatBaseComponent.b(text));
            }
        }
        
        public Inventory getBukkitInventory() {
            return ((Container)this).getBukkitView().getTopInventory();
        }
    }
}
