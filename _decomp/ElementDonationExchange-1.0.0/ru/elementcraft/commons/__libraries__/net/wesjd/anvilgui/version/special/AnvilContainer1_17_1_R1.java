// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version.special;

import org.bukkit.inventory.Inventory;
import net.minecraft.network.chat.ChatComponentText;
import net.minecraft.world.IInventory;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.level.World;
import net.minecraft.world.inventory.ContainerAccess;
import net.minecraft.core.BlockPosition;
import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import net.minecraft.network.chat.IChatBaseComponent;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version.VersionWrapper;
import net.minecraft.world.inventory.ContainerAnvil;

public class AnvilContainer1_17_1_R1 extends ContainerAnvil implements VersionWrapper.AnvilContainerWrapper
{
    public AnvilContainer1_17_1_R1(final Player player, final int containerId, final IChatBaseComponent guiTitle) {
        super(containerId, ((CraftPlayer)player).getHandle().getInventory(), ContainerAccess.at((World)((CraftWorld)player.getWorld()).getHandle(), new BlockPosition(0, 0, 0)));
        this.checkReachable = false;
        this.setTitle(guiTitle);
    }
    
    public void l() {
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
