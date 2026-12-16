// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text;

import lonelibs.org.jetbrains.annotations.Nullable;
import lonelibs.org.jetbrains.annotations.Contract;
import lonelibs.org.jetbrains.annotations.NotNull;

public interface NBTComponentBuilder<C extends NBTComponent<C, B>, B extends NBTComponentBuilder<C, B>> extends ComponentBuilder<C, B>
{
    @Contract("_ -> this")
    @NotNull
    B nbtPath(@NotNull final String nbtPath);
    
    @Contract("_ -> this")
    @NotNull
    B interpret(final boolean interpret);
    
    @Contract("_ -> this")
    @NotNull
    B separator(@Nullable final ComponentLike separator);
}
