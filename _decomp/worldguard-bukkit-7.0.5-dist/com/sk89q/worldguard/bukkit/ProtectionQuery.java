// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit;

import com.sk89q.worldguard.bukkit.event.entity.DamageEntityEvent;
import com.sk89q.worldguard.bukkit.event.entity.UseEntityEvent;
import org.bukkit.entity.Entity;
import com.sk89q.worldguard.bukkit.event.entity.SpawnEntityEvent;
import org.bukkit.entity.EntityType;
import com.sk89q.worldguard.bukkit.event.block.UseBlockEvent;
import com.sk89q.worldguard.bukkit.event.block.BreakBlockEvent;
import org.bukkit.block.Block;
import com.sk89q.worldguard.bukkit.util.Events;
import com.sk89q.worldguard.bukkit.event.DelegateEvents;
import org.bukkit.event.Event;
import com.sk89q.worldguard.bukkit.event.block.PlaceBlockEvent;
import com.sk89q.worldguard.bukkit.cause.Cause;
import org.bukkit.Material;
import org.bukkit.Location;
import javax.annotation.Nullable;

public class ProtectionQuery
{
    public boolean testBlockPlace(@Nullable final Object cause, final Location location, final Material newMaterial) {
        return !Events.fireAndTestCancel((Event)DelegateEvents.setSilent((T)new PlaceBlockEvent(null, Cause.create(cause), location, newMaterial)));
    }
    
    public boolean testBlockBreak(@Nullable final Object cause, final Block block) {
        return !Events.fireAndTestCancel((Event)DelegateEvents.setSilent((T)new BreakBlockEvent(null, Cause.create(cause), block)));
    }
    
    public boolean testBlockInteract(@Nullable final Object cause, final Block block) {
        return !Events.fireAndTestCancel((Event)DelegateEvents.setSilent((T)new UseBlockEvent(null, Cause.create(cause), block)));
    }
    
    public boolean testEntityPlace(@Nullable final Object cause, final Location location, final EntityType type) {
        return !Events.fireAndTestCancel((Event)DelegateEvents.setSilent((T)new SpawnEntityEvent(null, Cause.create(cause), location, type)));
    }
    
    public boolean testEntityDestroy(@Nullable final Object cause, final Entity entity) {
        return !Events.fireAndTestCancel((Event)DelegateEvents.setSilent((T)new SpawnEntityEvent(null, Cause.create(cause), entity)));
    }
    
    public boolean testEntityInteract(@Nullable final Object cause, final Entity entity) {
        return !Events.fireAndTestCancel((Event)DelegateEvents.setSilent((T)new UseEntityEvent(null, Cause.create(cause), entity)));
    }
    
    public boolean testEntityDamage(@Nullable final Object cause, final Entity entity) {
        return !Events.fireAndTestCancel((Event)DelegateEvents.setSilent((T)new DamageEntityEvent(null, Cause.create(cause), entity)));
    }
}
