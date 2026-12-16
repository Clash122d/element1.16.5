// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profile.resolver;

import java.util.function.Predicate;
import com.google.common.collect.ImmutableList;
import javax.annotation.Nullable;
import java.io.IOException;
import com.sk89q.worldguard.util.profile.Profile;

public interface ProfileService
{
    int getIdealRequestLimit();
    
    @Nullable
    Profile findByName(final String p0) throws IOException, InterruptedException;
    
    ImmutableList<Profile> findAllByName(final Iterable<String> p0) throws IOException, InterruptedException;
    
    void findAllByName(final Iterable<String> p0, final Predicate<Profile> p1) throws IOException, InterruptedException;
}
