// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.redirect;

import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import me.lucko.helper.profiles.Profile;
import javax.annotation.Nonnull;

public interface PlayerRedirector
{
    void redirectPlayer(@Nonnull final String p0, @Nonnull final Profile p1);
    
    default void redirectPlayer(@Nonnull final String serverId, @Nonnull final Player player) {
        this.redirectPlayer(serverId, Profile.create((HumanEntity)player));
    }
}
