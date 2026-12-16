// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import org.bukkit.inventory.EquipmentSlot;
import net.glowstone.inventory.GlowInventorySlot;

class HelmetSlot extends DelegatingSlot
{
    HelmetSlot(final GlowInventorySlot delegate) {
        super(delegate);
        this.setEquipmentSlot(EquipmentSlot.HEAD);
    }
}
