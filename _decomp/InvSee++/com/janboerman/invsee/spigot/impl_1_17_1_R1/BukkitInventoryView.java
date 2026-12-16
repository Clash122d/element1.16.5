// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_17_1_R1;

import com.janboerman.invsee.spigot.api.SpectatorInventory;
import com.janboerman.invsee.spigot.api.template.Mirror;
import java.util.Objects;
import com.janboerman.invsee.spigot.api.target.Target;
import com.janboerman.invsee.spigot.api.CreationOptions;
import com.janboerman.invsee.spigot.api.SpectatorInventoryView;
import org.bukkit.inventory.InventoryView;

abstract class BukkitInventoryView<Slot> extends InventoryView implements SpectatorInventoryView<Slot>
{
    private final CreationOptions<Slot> creationOptions;
    protected Target target;
    
    BukkitInventoryView(final CreationOptions<Slot> creationOptions) {
        this.creationOptions = Objects.requireNonNull(creationOptions, "creation options cannot be null");
    }
    
    public CreationOptions<Slot> getCreationOptions() {
        return this.creationOptions.clone();
    }
    
    public Mirror<Slot> getMirror() {
        return this.creationOptions.getMirror();
    }
    
    public Target getTarget() {
        final SpectatorInventory<Slot> top = this.getTopInventory();
        return (this.target == null) ? (this.target = Target.byGameProfile(top.getSpectatedPlayerId(), top.getSpectatedPlayerName())) : this.target;
    }
}
