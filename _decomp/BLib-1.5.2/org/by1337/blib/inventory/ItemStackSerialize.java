// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.inventory;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;

public interface ItemStackSerialize
{
    @NotNull
    String serialize(@NotNull final ItemStack p0) throws IllegalArgumentException;
    
    @NotNull
    String serializeAndCompress(@NotNull final ItemStack p0) throws IllegalArgumentException;
    
    @NotNull
    ItemStack deserialize(@NotNull final String p0) throws IllegalArgumentException;
    
    @NotNull
    ItemStack decompressAndDeserialize(@NotNull final String p0) throws IllegalArgumentException;
    
    String compress(final String p0) throws IOException;
    
    String decompress(final String p0) throws IOException;
}
