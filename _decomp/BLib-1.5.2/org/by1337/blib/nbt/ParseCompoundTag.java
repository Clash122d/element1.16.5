// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt;

import org.bukkit.persistence.PersistentDataContainer;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import org.by1337.blib.nbt.impl.CompoundTag;
import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;

public interface ParseCompoundTag
{
    @NotNull
    CompoundTag copy(@NotNull final ItemStack p0);
    
    @NotNull
    ItemStack create(@NotNull final CompoundTag p0);
    
    CompletableFuture<CompoundTag> readOfflinePlayerData(@NotNull final UUID p0);
    
    @NotNull
    CompoundTag pdcToCompoundTag(@NotNull final PersistentDataContainer p0);
    
    Object toNMS(@NotNull final NBT p0);
    
    NBT fromNMS(@NotNull final Object p0);
}
