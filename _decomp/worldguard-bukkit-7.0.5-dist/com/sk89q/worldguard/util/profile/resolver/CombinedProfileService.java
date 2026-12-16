// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profile.resolver;

import java.util.Collections;
import java.util.function.Predicate;
import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayList;
import javax.annotation.Nullable;
import java.io.IOException;
import com.sk89q.worldguard.util.profile.Profile;
import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import com.google.common.base.Preconditions;
import java.util.List;

public class CombinedProfileService implements ProfileService
{
    private final List<ProfileService> services;
    
    public CombinedProfileService(final List<ProfileService> services) {
        Preconditions.checkNotNull((Object)services);
        this.services = (List<ProfileService>)ImmutableList.copyOf((Collection)services);
    }
    
    public CombinedProfileService(final ProfileService... services) {
        Preconditions.checkNotNull((Object)services);
        this.services = (List<ProfileService>)ImmutableList.copyOf((Object[])services);
    }
    
    @Override
    public int getIdealRequestLimit() {
        int ideal = Integer.MAX_VALUE;
        for (final ProfileService service : this.services) {
            ideal = Math.min(service.getIdealRequestLimit(), ideal);
        }
        return ideal;
    }
    
    @Nullable
    @Override
    public Profile findByName(final String name) throws IOException, InterruptedException {
        for (final ProfileService service : this.services) {
            final Profile profile = service.findByName(name);
            if (profile != null) {
                return profile;
            }
        }
        return null;
    }
    
    @Override
    public ImmutableList<Profile> findAllByName(final Iterable<String> names) throws IOException, InterruptedException {
        final List<String> missing = new ArrayList<String>();
        final List<Profile> totalResults = new ArrayList<Profile>();
        for (final String name : names) {
            missing.add(name.toLowerCase());
        }
        for (final ProfileService service : this.services) {
            final ImmutableList<Profile> results = service.findAllByName(missing);
            for (final Profile profile : results) {
                final String nameLower = profile.getName().toLowerCase();
                missing.remove(nameLower);
                totalResults.add(profile);
            }
            if (missing.isEmpty()) {
                break;
            }
        }
        return (ImmutableList<Profile>)ImmutableList.copyOf((Collection)totalResults);
    }
    
    @Override
    public void findAllByName(final Iterable<String> names, final Predicate<Profile> consumer) throws IOException, InterruptedException {
        final List<String> missing = Collections.synchronizedList(new ArrayList<String>());
        final Predicate<Profile> forwardingConsumer = profile -> {
            missing.remove(profile.getName().toLowerCase());
            return consumer.test(profile);
        };
        for (final String name : names) {
            missing.add(name.toLowerCase());
        }
        for (final ProfileService service : this.services) {
            service.findAllByName(new ArrayList<String>(missing), forwardingConsumer);
            if (missing.isEmpty()) {
                break;
            }
        }
    }
}
