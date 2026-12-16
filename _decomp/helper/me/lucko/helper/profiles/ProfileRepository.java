// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.profiles;

import me.lucko.helper.promise.Promise;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Objects;
import java.util.Map;
import java.util.Collection;
import java.util.Optional;
import javax.annotation.Nonnull;
import java.util.UUID;

public interface ProfileRepository
{
    @Nonnull
    Profile getProfile(@Nonnull final UUID p0);
    
    @Nonnull
    Optional<Profile> getProfile(@Nonnull final String p0);
    
    @Nonnull
    Collection<Profile> getKnownProfiles();
    
    @Nonnull
    default Map<UUID, Profile> getProfiles(@Nonnull final Iterable<UUID> uniqueIds) {
        Objects.requireNonNull(uniqueIds, "uniqueIds");
        final Map<UUID, Profile> ret = new HashMap<UUID, Profile>();
        for (final UUID uniqueId : uniqueIds) {
            final Profile profile = this.getProfile(uniqueId);
            if (profile.getName().isPresent()) {
                ret.put(uniqueId, profile);
            }
        }
        return ret;
    }
    
    @Nonnull
    default Map<String, Profile> getProfilesByName(@Nonnull final Iterable<String> names) {
        Objects.requireNonNull(names, "names");
        final Map<String, Profile> ret = new HashMap<String, Profile>();
        for (final String name : names) {
            this.getProfile(name).ifPresent(p -> ret.put(name, p));
        }
        return ret;
    }
    
    @Nonnull
    Promise<Profile> lookupProfile(@Nonnull final UUID p0);
    
    @Nonnull
    Promise<Optional<Profile>> lookupProfile(@Nonnull final String p0);
    
    @Nonnull
    Promise<Collection<Profile>> lookupKnownProfiles();
    
    @Nonnull
    Promise<Map<UUID, Profile>> lookupProfiles(@Nonnull final Iterable<UUID> p0);
    
    @Nonnull
    Promise<Map<String, Profile>> lookupProfilesByName(@Nonnull final Iterable<String> p0);
}
