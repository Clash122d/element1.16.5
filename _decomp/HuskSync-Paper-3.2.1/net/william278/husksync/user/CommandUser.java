// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.user;

import net.william278.husksync.libraries.minedown.adventure.MineDown;
import net.kyori.adventure.text.Component;
import net.william278.husksync.libraries.annotations.NotNull;
import net.kyori.adventure.audience.Audience;

public interface CommandUser
{
    @NotNull
    Audience getAudience();
    
    boolean hasPermission(@NotNull final String p0);
    
    default void sendMessage(@NotNull final Component component) {
        this.getAudience().sendMessage(component);
    }
    
    default void sendMessage(@NotNull final MineDown mineDown) {
        this.sendMessage(mineDown.toComponent());
    }
}
