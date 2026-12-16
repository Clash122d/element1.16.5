// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version.special;

import org.bukkit.inventory.Inventory;
import net.minecraft.world.IInventory;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.level.World;
import net.minecraft.world.inventory.ContainerAccess;
import net.minecraft.core.BlockPosition;
import org.bukkit.craftbukkit.v1_19_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_19_R1.entity.CraftPlayer;
import net.minecraft.network.chat.IChatBaseComponent;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version.VersionWrapper;
import net.minecraft.world.inventory.ContainerAnvil;

public class AnvilContainer1_19_1_R1 extends ContainerAnvil implements VersionWrapper.AnvilContainerWrapper
{
    public AnvilContainer1_19_1_R1(final Player player, final int containerId, final IChatBaseComponent guiTitle) {
        super(containerId, ((CraftPlayer)player).getHandle().fA(), ContainerAccess.a((World)((CraftWorld)player.getWorld()).getHandle(), new BlockPosition(0, 0, 0)));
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
    
    public String getRenameText() {
        return this.v;
    }
    
    public void setRenameText(final String text) {
        final Slot inputLeft = this.b(0);
        if (inputLeft.f()) {
            inputLeft.e().a((IChatBaseComponent)IChatBaseComponent.b(text));
        }
    }
    
    public int getContainerId() {
        return this.j;
    }
    
    public Inventory getBukkitInventory() {
        return this.getBukkitView().getTopInventory();
    }
}
