// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profile.resolver;

import java.util.function.Predicate;
import java.util.Iterator;
import java.util.concurrent.CompletionService;
import java.util.concurrent.ExecutionException;
import com.google.common.collect.Iterables;
import java.util.concurrent.Executor;
import java.util.List;
import java.util.concurrent.ExecutorCompletionService;
import com.google.common.collect.ImmutableList;
import javax.annotation.Nullable;
import java.io.IOException;
import com.sk89q.worldguard.util.profile.Profile;
import java.util.concurrent.Executors;
import com.google.common.base.Preconditions;
import java.util.concurrent.ExecutorService;

public class ParallelProfileService implements ProfileService
{
    private final ProfileService resolver;
    private final ExecutorService executorService;
    private int profilesPerJob;
    
    public ParallelProfileService(final ProfileService resolver, final ExecutorService executorService) {
        this.profilesPerJob = 100;
        Preconditions.checkNotNull((Object)resolver);
        Preconditions.checkNotNull((Object)executorService);
        this.resolver = resolver;
        this.executorService = executorService;
    }
    
    public ParallelProfileService(final ProfileService resolver, final int nThreads) {
        this(resolver, Executors.newFixedThreadPool(nThreads));
    }
    
    public int getProfilesPerJob() {
        return this.profilesPerJob;
    }
    
    public void setProfilesPerJob(final int profilesPerJob) {
        Preconditions.checkArgument(profilesPerJob >= 1, (Object)"profilesPerJob must be >= 1");
        this.profilesPerJob = profilesPerJob;
    }
    
    @Override
    public int getIdealRequestLimit() {
        return this.resolver.getIdealRequestLimit();
    }
    
    protected int getEffectiveProfilesPerJob() {
        return Math.min(this.profilesPerJob, this.resolver.getIdealRequestLimit());
    }
    
    @Nullable
    @Override
    public Profile findByName(final String name) throws IOException, InterruptedException {
        return this.resolver.findByName(name);
    }
    
    @Override
    public ImmutableList<Profile> findAllByName(final Iterable<String> names) throws IOException, InterruptedException {
        final CompletionService<List<Profile>> completion = new ExecutorCompletionService<List<Profile>>(this.executorService);
        int count = 0;
        for (final List<String> partition : Iterables.partition((Iterable)names, this.getEffectiveProfilesPerJob())) {
            ++count;
            completion.submit(() -> this.resolver.findAllByName(partition));
        }
        final ImmutableList.Builder<Profile> builder = (ImmutableList.Builder<Profile>)ImmutableList.builder();
        for (int i = 0; i < count; ++i) {
            try {
                builder.addAll((Iterable)completion.take().get());
            }
            catch (final ExecutionException e) {
                if (e.getCause() instanceof IOException) {
                    throw (IOException)e.getCause();
                }
                throw new RuntimeException("Error occurred during the operation", e);
            }
        }
        return (ImmutableList<Profile>)builder.build();
    }
    
    @Override
    public void findAllByName(final Iterable<String> names, final Predicate<Profile> consumer) throws IOException, InterruptedException {
        final CompletionService<Object> completion = new ExecutorCompletionService<Object>(this.executorService);
        int count = 0;
        for (final List<String> partition : Iterables.partition((Iterable)names, this.getEffectiveProfilesPerJob())) {
            ++count;
            completion.submit(() -> {
                this.resolver.findAllByName(partition, consumer);
                return null;
            });
        }
        Throwable throwable = null;
        for (int i = 0; i < count; ++i) {
            try {
                completion.take().get();
            }
            catch (final ExecutionException e) {
                throwable = e.getCause();
            }
        }
        if (throwable == null) {
            return;
        }
        if (throwable instanceof IOException) {
            throw (IOException)throwable;
        }
        throw new RuntimeException("Error occurred during the operation", throwable);
    }
}
