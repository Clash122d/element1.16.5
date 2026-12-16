// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view.drawer;

import org.jetbrains.annotations.Nullable;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import ru.cwcode.cwutils.protocol.Packet;
import org.bukkit.entity.Player;
import java.util.Collection;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.inventory.ItemStack;

public class ExtendedViewDrawer extends PagedViewDrawer
{
    volatile int inventorySize;
    volatile ItemStack[] playerInventoryBuffer;
    
    public ExtendedViewDrawer() {
        this.playerInventoryBuffer = new ItemStack[36];
    }
    
    @Override
    public void draw(final MenuContext context) {
        if (this.buffer != null) {
            return;
        }
        this.inventorySize = context.view().getInventory().getSize();
        super.draw(context);
    }
    
    @Override
    public void drawChars(final MenuContext context, final Collection<Character> characters) {
        if (this.buffer != null) {
            return;
        }
        this.inventorySize = context.view().getInventory().getSize();
        super.drawChars(context, characters);
    }
    
    public void sendSlotPacket(final Player player, final int slot) {
        final ItemStack item = this.playerInventoryBuffer[slot];
        Packet.setSlot(player, (slot > 27) ? (slot - 27) : (slot + 9), (item == null) ? ExtendedViewDrawer.AIR : item, -2);
    }
    
    @Override
    protected int getDrawingSize(final MenuContext context) {
        return NumbersUtils.notGreater(context.view().getShape().getJoinedShape().length(), this.inventorySize + 36);
    }
    
    @Override
    protected void setItem(final MenuContext context, final int slot, @Nullable final ItemStack item) {
        if (slot < this.inventorySize) {
            super.setItem(context, slot, item);
        }
        else {
            this.playerInventoryBuffer[slot - this.inventorySize] = item;
        }
    }
    
    @Override
    protected void drawBuffer(final MenuContext context) {
        super.drawBuffer(context);
        for (int i = 0; i < this.playerInventoryBuffer.length; ++i) {
            this.sendSlotPacket(context.player(), i);
        }
    }
    
    public ItemStack[] getPlayerInventoryBuffer() {
        return this.playerInventoryBuffer;
    }
    
    public int getTopInventorySize() {
        return this.inventorySize;
    }
}
