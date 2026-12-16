// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal;

import java.util.Collections;
import java.util.WeakHashMap;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventory;
import com.janboerman.invsee.spigot.api.MainSpectatorInventory;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.Map;

public class OpenSpectatorsCache
{
    private Map<UUID, WeakReference<MainSpectatorInventory>> openInventories;
    private Map<UUID, WeakReference<EnderSpectatorInventory>> openEnderChests;
    
    public OpenSpectatorsCache() {
        this.openInventories = Collections.synchronizedMap(new WeakHashMap<UUID, WeakReference<MainSpectatorInventory>>());
        this.openEnderChests = Collections.synchronizedMap(new WeakHashMap<UUID, WeakReference<EnderSpectatorInventory>>());
    }
    
    public void cache(final MainSpectatorInventory spectatorInventory) {
        this.cache(spectatorInventory, false);
    }
    
    public void cache(final MainSpectatorInventory spectatorInventory, final boolean force) {
        final WeakReference<MainSpectatorInventory> ref;
        final MainSpectatorInventory oldSpectatorInv;
        if (force || (ref = this.openInventories.get(spectatorInventory.getSpectatedPlayerId())) == null || (oldSpectatorInv = ref.get()) == null) {
            this.openInventories.put(spectatorInventory.getSpectatedPlayerId(), new WeakReference<MainSpectatorInventory>(spectatorInventory));
        }
    }
    
    public void cache(final EnderSpectatorInventory spectatorInventory) {
        this.cache(spectatorInventory, false);
    }
    
    public void cache(final EnderSpectatorInventory spectatorInventory, final boolean force) {
        final WeakReference<EnderSpectatorInventory> ref;
        final EnderSpectatorInventory oldSpectatorInv;
        if (force || (ref = this.openEnderChests.get(spectatorInventory.getSpectatedPlayerId())) == null || (oldSpectatorInv = ref.get()) == null) {
            this.openEnderChests.put(spectatorInventory.getSpectatedPlayerId(), new WeakReference<EnderSpectatorInventory>(spectatorInventory));
        }
    }
    
    public MainSpectatorInventory getMainSpectatorInventory(final UUID targetPlayerId) {
        final WeakReference<MainSpectatorInventory> ref = this.openInventories.get(targetPlayerId);
        if (ref == null) {
            return null;
        }
        return ref.get();
    }
    
    public EnderSpectatorInventory getEnderSpectatorInventory(final UUID targetPlayerId) {
        final WeakReference<EnderSpectatorInventory> ref = this.openEnderChests.get(targetPlayerId);
        if (ref == null) {
            return null;
        }
        return ref.get();
    }
}
