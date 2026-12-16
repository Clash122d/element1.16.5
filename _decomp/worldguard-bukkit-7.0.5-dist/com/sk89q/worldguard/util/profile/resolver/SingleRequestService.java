// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profile.resolver;

import java.util.function.Predicate;
import java.io.IOException;
import java.util.Iterator;
import com.sk89q.worldguard.util.profile.Profile;
import com.google.common.collect.ImmutableList;

abstract class SingleRequestService implements ProfileService
{
    @Override
    public final ImmutableList<Profile> findAllByName(final Iterable<String> names) throws IOException, InterruptedException {
        final ImmutableList.Builder<Profile> builder = (ImmutableList.Builder<Profile>)ImmutableList.builder();
        for (final String name : names) {
            final Profile profile = this.findByName(name);
            if (profile != null) {
                builder.add((Object)profile);
            }
        }
        return (ImmutableList<Profile>)builder.build();
    }
    
    @Override
    public final void findAllByName(final Iterable<String> names, final Predicate<Profile> consumer) throws IOException, InterruptedException {
        for (final String name : names) {
            final Profile profile = this.findByName(name);
            if (profile != null) {
                consumer.test(profile);
            }
        }
    }
}
