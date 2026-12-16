// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags.registry;

import com.sk89q.worldguard.protection.flags.EnumFlag;
import com.google.common.collect.Iterators;
import com.sk89q.worldguard.protection.flags.Flags;
import java.util.Map;
import com.google.common.collect.Lists;
import java.util.List;
import javax.annotation.Nullable;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.Collection;
import com.google.common.collect.Maps;
import com.sk89q.worldguard.protection.flags.Flag;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

public class SimpleFlagRegistry implements FlagRegistry
{
    private static final Logger log;
    private final Object lock;
    private final ConcurrentMap<String, Flag<?>> flags;
    private boolean initialized;
    
    public SimpleFlagRegistry() {
        this.lock = new Object();
        this.flags = Maps.newConcurrentMap();
        this.initialized = false;
    }
    
    public boolean isInitialized() {
        return this.initialized;
    }
    
    public void setInitialized(final boolean initialized) {
        this.initialized = initialized;
    }
    
    @Override
    public void register(final Flag<?> flag) throws FlagConflictException {
        synchronized (this.lock) {
            if (this.initialized) {
                throw new IllegalStateException("New flags cannot be registered at this time");
            }
            this.forceRegister(flag);
        }
    }
    
    @Override
    public void registerAll(final Collection<Flag<?>> flags) {
        synchronized (this.lock) {
            for (final Flag<?> flag : flags) {
                try {
                    this.register(flag);
                }
                catch (final FlagConflictException e) {
                    SimpleFlagRegistry.log.log(Level.WARNING, e.getMessage());
                }
            }
        }
    }
    
    private Flag<?> forceRegister(final Flag<?> flag) throws FlagConflictException {
        Preconditions.checkNotNull((Object)flag, (Object)"flag");
        Preconditions.checkNotNull((Object)flag.getName(), (Object)"flag.getName()");
        synchronized (this.lock) {
            final String name = flag.getName().toLowerCase();
            if (this.flags.containsKey(name)) {
                throw new FlagConflictException("A flag already exists by the name " + name);
            }
            this.flags.put(name, flag);
        }
        return flag;
    }
    
    @Nullable
    @Override
    public Flag<?> get(final String name) {
        Preconditions.checkNotNull((Object)name, (Object)"name");
        return this.flags.get(name.toLowerCase());
    }
    
    @Override
    public List<Flag<?>> getAll() {
        return Lists.newArrayList((Iterable)this.flags.values());
    }
    
    private Flag<?> getOrCreate(final String name) {
        Flag<?> flag = this.get(name);
        if (flag != null) {
            return flag;
        }
        synchronized (this.lock) {
            flag = this.get(name);
            return (flag != null) ? flag : this.forceRegister(new UnknownFlag(name));
        }
    }
    
    @Override
    public Map<Flag<?>, Object> unmarshal(final Map<String, Object> rawValues, final boolean createUnknown) {
        Preconditions.checkNotNull((Object)rawValues, (Object)"rawValues");
        Flags.registerAll();
        final ConcurrentMap<Flag<?>, Object> values = Maps.newConcurrentMap();
        final ConcurrentMap<String, Object> regionFlags = Maps.newConcurrentMap();
        for (final Map.Entry<String, Object> entry : rawValues.entrySet()) {
            if (entry.getKey().endsWith("-group")) {
                regionFlags.put(entry.getKey(), entry.getValue());
            }
            else {
                final Flag<?> flag = createUnknown ? this.getOrCreate(entry.getKey()) : this.get(entry.getKey());
                if (flag == null) {
                    continue;
                }
                try {
                    final Object unmarshalled = flag.unmarshal(entry.getValue());
                    if (unmarshalled != null) {
                        values.put(flag, unmarshalled);
                    }
                    else {
                        SimpleFlagRegistry.log.warning("Failed to parse flag '" + flag.getName() + "' with value '" + entry.getValue() + "'");
                    }
                }
                catch (final Throwable e) {
                    SimpleFlagRegistry.log.log(Level.WARNING, "Failed to unmarshal flag value for " + flag, e);
                }
            }
        }
        for (final Map.Entry<String, Object> entry : regionFlags.entrySet()) {
            final String parentName = entry.getKey().replaceAll("-group", "");
            final Flag<?> parent = this.get(parentName);
            if (parent == null || parent instanceof UnknownFlag) {
                if (createUnknown && this.get(entry.getKey()) == null) {
                    final UnknownFlag unknownFlag = new UnknownFlag(entry.getKey());
                    this.forceRegister(unknownFlag);
                }
                final Flag<?> unk = this.get(entry.getKey());
                if (unk == null) {
                    continue;
                }
                values.put(unk, entry.getValue());
            }
            else {
                values.put(parent.getRegionGroupFlag(), ((EnumFlag<Object>)parent.getRegionGroupFlag()).unmarshal(entry.getValue()));
            }
        }
        return values;
    }
    
    @Override
    public int size() {
        return this.flags.size();
    }
    
    @Override
    public Iterator<Flag<?>> iterator() {
        return (Iterator<Flag<?>>)Iterators.unmodifiableIterator((Iterator)this.flags.values().iterator());
    }
    
    static {
        log = Logger.getLogger(SimpleFlagRegistry.class.getCanonicalName());
    }
}
