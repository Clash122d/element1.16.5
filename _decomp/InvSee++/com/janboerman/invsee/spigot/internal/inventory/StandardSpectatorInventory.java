// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal.inventory;

import com.janboerman.invsee.spigot.api.CreationOptions;
import com.janboerman.invsee.spigot.api.template.Mirror;
import com.janboerman.invsee.spigot.api.target.Target;
import java.util.UUID;
import com.janboerman.invsee.spigot.api.SpectatorInventory;

public interface StandardSpectatorInventory<Slot, NMS extends AbstractNmsInventory<Slot, Self, NMS>, Self extends StandardSpectatorInventory<Slot, NMS, Self>> extends SpectatorInventory<Slot>, Wrapper<NMS, Self>
{
    default String getSpectatedPlayerName() {
        return this.getInventory().targetPlayerName;
    }
    
    default UUID getSpectatedPlayerId() {
        return this.getInventory().targetPlayerUuid;
    }
    
    default String getTitle() {
        return this.getInventory().creationOptions.getTitle().titleFor(Target.byGameProfile(this.getSpectatedPlayerId(), this.getSpectatedPlayerName()));
    }
    
    default Mirror<Slot> getMirror() {
        return (Mirror<Slot>)this.getInventory().creationOptions.getMirror();
    }
    
    default CreationOptions<Slot> getCreationOptions() {
        return (CreationOptions<Slot>)this.getInventory().creationOptions.clone();
    }
}
