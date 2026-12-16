// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_12_R1;

import net.minecraft.server.v1_12_R1.IInventory;
import net.minecraft.server.v1_12_R1.Slot;

class ChestplateSlot extends Slot
{
    ChestplateSlot(final MainNmsInventory inventory, final int index, final int magicX, final int magicY) {
        super((IInventory)inventory, index, magicX, magicY);
    }
}
