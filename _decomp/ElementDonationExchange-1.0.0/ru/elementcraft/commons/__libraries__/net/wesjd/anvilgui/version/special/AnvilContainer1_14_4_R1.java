// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version.special;

import org.bukkit.inventory.Inventory;
import net.minecraft.server.v1_14_R1.ChatComponentText;
import net.minecraft.server.v1_14_R1.IInventory;
import net.minecraft.server.v1_14_R1.EntityHuman;
import net.minecraft.server.v1_14_R1.Slot;
import net.minecraft.server.v1_14_R1.World;
import net.minecraft.server.v1_14_R1.ContainerAccess;
import net.minecraft.server.v1_14_R1.BlockPosition;
import org.bukkit.craftbukkit.v1_14_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_14_R1.entity.CraftPlayer;
import net.minecraft.server.v1_14_R1.IChatBaseComponent;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version.VersionWrapper;
import net.minecraft.server.v1_14_R1.ContainerAnvil;

public class AnvilContainer1_14_4_R1 extends ContainerAnvil implements VersionWrapper.AnvilContainerWrapper
{
    public AnvilContainer1_14_4_R1(final Player player, final int containerId, final IChatBaseComponent guiTitle) {
        super(containerId, ((CraftPlayer)player).getHandle().inventory, ContainerAccess.at((World)((CraftWorld)player.getWorld()).getHandle(), new BlockPosition(0, 0, 0)));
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
    
    public Inventory getBukkitInventory() {
        return this.getBukkitView().getTopInventory();
    }
}
