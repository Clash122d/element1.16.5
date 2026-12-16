// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.jbannotations.Contract;
import net.skinsrestorer.shadow.jbannotations.NotNull;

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
