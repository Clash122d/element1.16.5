// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.nbt;

import lonelibs.org.jetbrains.annotations.NotNull;

public interface ListTagSetter<R, T extends BinaryTag>
{
    @NotNull
    R add(final T tag);
    
    @NotNull
    R add(final Iterable<? extends T> tags);
}
