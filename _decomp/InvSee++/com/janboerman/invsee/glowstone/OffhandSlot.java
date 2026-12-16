// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import org.bukkit.inventory.EquipmentSlot;
import net.glowstone.inventory.GlowInventorySlot;

class OffhandSlot extends DelegatingSlot
{
    OffhandSlot(final GlowInventorySlot delegate) {
        super(delegate);
        this.setEquipmentSlot(EquipmentSlot.OFF_HAND);
    }
}
