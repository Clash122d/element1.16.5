// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_20_4_R3;

import net.minecraft.world.inventory.ContainerPlayer;

class ChestplateSlot extends EquipmentSlot
{
    ChestplateSlot(final MainNmsInventory inventory, final int index, final int magicX, final int magicY) {
        super(inventory, index, magicX, magicY, ContainerPlayer.x);
    }
}
