// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profile.resolver;

import java.util.UUID;
import com.sk89q.worldguard.util.profile.util.UUIDs;
import java.util.Map;
import java.util.Collection;
import java.util.logging.Level;
import java.util.ArrayList;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Iterables;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import java.io.IOException;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import com.sk89q.worldguard.util.profile.Profile;
import com.sk89q.worldguard.util.profile.util.HttpRequest;
import com.google.common.base.Preconditions;
import java.net.URL;
import java.util.logging.Logger;

public class HttpRepositoryService implements ProfileService
{
    public static final String MINECRAFT_AGENT = "Minecraft";
    private static final Logger log;
    private static final int MAX_NAMES_PER_REQUEST = 100;
    private final URL profilesURL;
    private int maxRetries;
    private long retryDelay;
    
    public HttpRepositoryService(final String agent) {
        this.maxRetries = 5;
        this.retryDelay = 50L;
        Preconditions.checkNotNull((Object)agent);
        this.profilesURL = HttpRequest.url("https://api.mojang.com/profiles/" + agent);
    }
    
    public int getMaxRetries() {
        return this.maxRetries;
    }
    
    public void setMaxRetries(final int maxRetries) {
        Preconditions.checkArgument(maxRetries > 0, (Object)"maxRetries must be >= 0");
        this.maxRetries = maxRetries;
    }
    
    public long getRetryDelay() {
        return this.retryDelay;
    }
    
    public void setRetryDelay(final long retryDelay) {
        this.retryDelay = retryDelay;
    }
    
    @Override
    public int getIdealRequestLimit() {
        return 100;
    }
    
    @Nullable
    @Override
    public Profile findByName(final String name) throws IOException, InterruptedException {
        final ImmutableList<Profile> profiles = this.findAllByName(Arrays.asList(name));
        if (!profiles.isEmpty()) {
            return (Profile)profiles.get(0);
        }
        return null;
    }
    
    @Override
    public void findAllByName(final Iterable<String> names, final Predicate<Profile> consumer) throws IOException, InterruptedException {
        for (final List<String> partition : Iterables.partition((Iterable)names, 100)) {
            for (final Profile profile : this.query(partition)) {
                consumer.test(profile);
            }
        }
    }
    
    @Override
    public ImmutableList<Profile> findAllByName(final Iterable<String> names) throws IOException, InterruptedException {
        final ImmutableList.Builder<Profile> builder = (ImmutableList.Builder<Profile>)ImmutableList.builder();
        for (final List<String> partition : Iterables.partition((Iterable)names, 100)) {
            builder.addAll((Iterable)this.query(partition));
        }
        return (ImmutableList<Profile>)builder.build();
    }
    
    protected ImmutableList<Profile> query(final Iterable<String> names) throws IOException, InterruptedException {
        final List<Profile> profiles = new ArrayList<Profile>();
        int retriesLeft = this.maxRetries;
        long retryDelay = this.retryDelay;
        Object result;
        while (true) {
            try {
                result = HttpRequest.post(this.profilesURL).bodyJson(names).execute().returnContent().asJson();
            }
            catch (final IOException e) {
                if (retriesLeft == 0) {
                    throw e;
                }
                HttpRepositoryService.log.log(Level.WARNING, "Failed to query profile service -- retrying...", e);
                Thread.sleep(retryDelay);
                retryDelay *= 2L;
                --retriesLeft;
                continue;
            }
            break;
        }
        if (result instanceof Iterable) {
            for (final Object entry : (Iterable)result) {
                final Profile profile = decodeResult(entry);
                if (profile != null) {
                    profiles.add(profile);
                }
            }
        }
        return (ImmutableList<Profile>)ImmutableList.copyOf((Collection)profiles);
    }
    
    @Nullable
    private static Profile decodeResult(final Object entry) {
        try {
            if (entry instanceof Map) {
                final Map<Object, Object> mapEntry = (Map<Object, Object>)entry;
                final Object rawUuid = mapEntry.get("id");
                final Object rawName = mapEntry.get("name");
                if (rawUuid != null && rawName != null) {
                    final UUID uuid = UUID.fromString(UUIDs.addDashes(String.valueOf(rawUuid)));
                    final String name = String.valueOf(rawName);
                    return new Profile(uuid, name);
                }
            }
        }
        catch (final ClassCastException e) {
            HttpRepositoryService.log.log(Level.WARNING, "Got invalid value from UUID lookup service", e);
        }
        catch (final IllegalArgumentException e2) {
            HttpRepositoryService.log.log(Level.WARNING, "Got invalid value from UUID lookup service", e2);
        }
        return null;
    }
    
    public static ProfileService forMinecraft() {
        return new HttpRepositoryService("Minecraft");
    }
    
    static {
        log = Logger.getLogger(HttpRepositoryService.class.getCanonicalName());
    }
}
