// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_16_R3;

import net.minecraft.server.v1_16_R3.IInventory;
import net.minecraft.server.v1_16_R3.Slot;

class ChestplateSlot extends Slot
{
    ChestplateSlot(final MainNmsInventory inventory, final int index, final int magicX, final int magicY) {
        super((IInventory)inventory, index, magicX, magicY);
    }
}
