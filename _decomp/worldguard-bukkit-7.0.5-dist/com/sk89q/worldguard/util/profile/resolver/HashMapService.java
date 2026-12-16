// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profile.resolver;

import javax.annotation.Nullable;
import java.io.IOException;
import java.util.Collection;
import com.sk89q.worldguard.util.profile.Profile;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class HashMapService extends SingleRequestService
{
    private final ConcurrentHashMap<String, UUID> map;
    
    public HashMapService() {
        this.map = new ConcurrentHashMap<String, UUID>();
    }
    
    public HashMapService(final Map<String, UUID> map) {
        this.map = new ConcurrentHashMap<String, UUID>();
        for (final Map.Entry<String, UUID> entry : map.entrySet()) {
            this.map.put(entry.getKey().toLowerCase(), entry.getValue());
        }
    }
    
    public void put(final Profile profile) {
        this.map.put(profile.getName().toLowerCase(), profile.getUniqueId());
    }
    
    public void putAll(final Collection<Profile> profiles) {
        for (final Profile profile : profiles) {
            this.put(profile);
        }
    }
    
    @Override
    public int getIdealRequestLimit() {
        return Integer.MAX_VALUE;
    }
    
    @Nullable
    @Override
    public Profile findByName(final String name) throws IOException, InterruptedException {
        final UUID uuid = this.map.get(name.toLowerCase());
        if (uuid != null) {
            return new Profile(uuid, name);
        }
        return null;
    }
}
