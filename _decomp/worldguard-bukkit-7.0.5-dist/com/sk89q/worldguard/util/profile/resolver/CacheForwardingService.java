// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profile.resolver;

import java.util.function.Predicate;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableList;
import javax.annotation.Nullable;
import java.io.IOException;
import com.sk89q.worldguard.util.profile.Profile;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.util.profile.cache.ProfileCache;

public class CacheForwardingService implements ProfileService
{
    private final ProfileService resolver;
    private final ProfileCache cache;
    
    public CacheForwardingService(final ProfileService resolver, final ProfileCache cache) {
        Preconditions.checkNotNull((Object)resolver);
        Preconditions.checkNotNull((Object)cache);
        this.resolver = resolver;
        this.cache = cache;
    }
    
    @Override
    public int getIdealRequestLimit() {
        return this.resolver.getIdealRequestLimit();
    }
    
    @Nullable
    @Override
    public Profile findByName(final String name) throws IOException, InterruptedException {
        final Profile profile = this.resolver.findByName(name);
        if (profile != null) {
            this.cache.put(profile);
        }
        return profile;
    }
    
    @Override
    public ImmutableList<Profile> findAllByName(final Iterable<String> names) throws IOException, InterruptedException {
        final ImmutableList<Profile> profiles = this.resolver.findAllByName(names);
        for (final Profile profile : profiles) {
            this.cache.put(profile);
        }
        return profiles;
    }
    
    @Override
    public void findAllByName(final Iterable<String> names, final Predicate<Profile> consumer) throws IOException, InterruptedException {
        this.resolver.findAllByName(names, input -> {
            this.cache.put(input);
            return consumer.test(input);
        });
    }
}
