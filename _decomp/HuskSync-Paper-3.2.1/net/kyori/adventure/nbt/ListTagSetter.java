// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.nbt;

import net.william278.husksync.libraries.annotations.NotNull;

public interface ListTagSetter<R, T extends BinaryTag>
{
    @NotNull
    R add(final T tag);
    
    @NotNull
    R add(final Iterable<? extends T> tags);
}
