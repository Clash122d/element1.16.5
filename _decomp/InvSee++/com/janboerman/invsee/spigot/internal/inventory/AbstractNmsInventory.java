// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal.inventory;

import org.bukkit.Location;
import com.janboerman.invsee.utils.UUIDHelper;
import java.util.ArrayList;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.entity.HumanEntity;
import java.util.List;
import com.janboerman.invsee.spigot.api.CreationOptions;
import java.util.UUID;
import com.janboerman.invsee.spigot.api.SpectatorInventory;

public abstract class AbstractNmsInventory<Slot, Bukkit extends SpectatorInventory<Slot>, NMS extends AbstractNmsInventory<Slot, Bukkit, NMS>> implements ShallowCopy<NMS>
{
    public final UUID targetPlayerUuid;
    public final String targetPlayerName;
    public final CreationOptions<Slot> creationOptions;
    private Bukkit bukkit;
    protected int maxStack;
    private final List<HumanEntity> transaction;
    protected InventoryHolder owner;
    
    protected AbstractNmsInventory(final UUID targetPlayerUuid, final String targetPlayerName, final CreationOptions<Slot> creationOptions) {
        this.transaction = new ArrayList<HumanEntity>(1);
        this.targetPlayerUuid = UUIDHelper.copy(targetPlayerUuid);
        this.targetPlayerName = targetPlayerName;
        this.maxStack = this.defaultMaxStack();
        this.creationOptions = creationOptions;
    }
    
    protected abstract Bukkit createBukkit();
    
    public Bukkit bukkit() {
        return (this.bukkit == null) ? (this.bukkit = this.createBukkit()) : this.bukkit;
    }
    
    public void onOpen(final HumanEntity who) {
        this.transaction.add(who);
    }
    
    public void onClose(final HumanEntity who) {
        this.transaction.remove(who);
    }
    
    public List<HumanEntity> getViewers() {
        return this.transaction;
    }
    
    public InventoryHolder getOwner() {
        return this.owner;
    }
    
    public Location getLocation() {
        return null;
    }
}
