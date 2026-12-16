// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_20_4_R3;

import javax.annotation.Nullable;
import net.minecraft.world.inventory.ContainerPlayer;
import com.mojang.datafixers.util.Pair;
import net.minecraft.world.IInventory;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.world.inventory.Slot;

class EquipmentSlot extends Slot
{
    private final MinecraftKey noItemIcon;
    
    EquipmentSlot(final MainNmsInventory inventory, final int index, final int magicX, final int magicY, final MinecraftKey noItemIcon) {
        super((IInventory)inventory, index, magicX, magicY);
        this.noItemIcon = noItemIcon;
    }
    
    @Nullable
    public Pair<MinecraftKey, MinecraftKey> c() {
        return (Pair<MinecraftKey, MinecraftKey>)Pair.of((Object)ContainerPlayer.v, (Object)this.noItemIcon);
    }
}
