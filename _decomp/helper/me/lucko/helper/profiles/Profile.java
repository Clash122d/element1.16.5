// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.profiles;

import java.util.Optional;
import org.bukkit.entity.HumanEntity;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import java.util.UUID;

public interface Profile
{
    @Nonnull
    default Profile create(@Nonnull final UUID uniqueId, @Nullable final String name) {
        return new SimpleProfile(uniqueId, name);
    }
    
    @Nonnull
    default Profile create(final HumanEntity player) {
        return new SimpleProfile(player.getUniqueId(), player.getName());
    }
    
    @Nonnull
    UUID getUniqueId();
    
    @Nonnull
    Optional<String> getName();
    
    long getTimestamp();
}
