// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import com.sk89q.worldguard.protection.managers.storage.RegionDatabase;
import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.managers.storage.StorageException;
import java.util.logging.Level;
import java.util.TimerTask;
import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.Collections;
import java.util.WeakHashMap;
import java.util.HashSet;
import com.sk89q.worldguard.protection.managers.index.ChunkHashTable;
import com.sk89q.worldguard.protection.managers.index.PriorityRTreeIndex;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import java.util.Timer;
import com.sk89q.worldguard.protection.managers.index.ConcurrentRegionIndex;
import java.util.function.Function;
import com.sk89q.worldguard.protection.managers.storage.RegionDriver;
import com.sk89q.worldguard.util.Normal;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

public class RegionContainerImpl
{
    private static final Logger log;
    private static final int LOAD_ATTEMPT_INTERVAL = 30000;
    private static final int SAVE_INTERVAL = 30000;
    private final ConcurrentMap<Normal, RegionManager> mapping;
    private final Object lock;
    private final RegionDriver driver;
    private final Function<String, ? extends ConcurrentRegionIndex> indexFactory;
    private final Timer timer;
    private final FlagRegistry flagRegistry;
    private final Set<Normal> failingLoads;
    private final Set<RegionManager> failingSaves;
    
    public RegionContainerImpl(final RegionDriver driver, final FlagRegistry flagRegistry) {
        this.mapping = new ConcurrentHashMap<Normal, RegionManager>();
        this.lock = new Object();
        this.indexFactory = new ChunkHashTable.Factory(new PriorityRTreeIndex.Factory());
        this.timer = new Timer("WorldGuard Region I/O");
        this.failingLoads = new HashSet<Normal>();
        this.failingSaves = Collections.synchronizedSet((Set<RegionManager>)Collections.newSetFromMap((Map<T, Boolean>)new WeakHashMap<Object, Boolean>()));
        Preconditions.checkNotNull((Object)driver);
        Preconditions.checkNotNull((Object)flagRegistry, (Object)"flagRegistry");
        this.driver = driver;
        this.timer.schedule(new BackgroundLoader(), 30000L, 30000L);
        this.timer.schedule(new BackgroundSaver(), 30000L, 30000L);
        this.flagRegistry = flagRegistry;
    }
    
    public RegionDriver getDriver() {
        return this.driver;
    }
    
    @Nullable
    public RegionManager load(final String name) {
        Preconditions.checkNotNull((Object)name);
        final Normal normal = Normal.normal(name);
        synchronized (this.lock) {
            RegionManager manager = this.mapping.get(normal);
            if (manager != null) {
                return manager;
            }
            try {
                manager = this.createAndLoad(name);
                this.mapping.put(normal, manager);
                this.failingLoads.remove(normal);
                return manager;
            }
            catch (final StorageException e) {
                RegionContainerImpl.log.log(Level.WARNING, "Failed to load the region data for '" + name + "' (periodic attempts will be made to load the data until success)", e);
                this.failingLoads.add(normal);
                return null;
            }
        }
    }
    
    private RegionManager createAndLoad(final String name) throws StorageException {
        final RegionDatabase store = this.driver.get(name);
        final RegionManager manager = new RegionManager(store, this.indexFactory, this.flagRegistry);
        manager.load();
        return manager;
    }
    
    public void unload(final String name) {
        Preconditions.checkNotNull((Object)name);
        final Normal normal = Normal.normal(name);
        synchronized (this.lock) {
            final RegionManager manager = this.mapping.get(normal);
            if (manager != null) {
                try {
                    manager.save();
                }
                catch (final StorageException e) {
                    RegionContainerImpl.log.log(Level.WARNING, "Failed to save the region data for '" + name + "'", e);
                }
                this.mapping.remove(normal);
                this.failingSaves.remove(manager);
            }
            this.failingLoads.remove(normal);
        }
    }
    
    public void unloadAll() {
        synchronized (this.lock) {
            for (final Map.Entry<Normal, RegionManager> entry : this.mapping.entrySet()) {
                final String name = entry.getKey().toString();
                final RegionManager manager = entry.getValue();
                try {
                    manager.saveChanges();
                }
                catch (final StorageException e) {
                    RegionContainerImpl.log.log(Level.WARNING, "Failed to save the region data for '" + name + "' while unloading the data for all worlds", e);
                }
            }
            this.mapping.clear();
            this.failingLoads.clear();
            this.failingSaves.clear();
        }
    }
    
    public void shutdown() {
        this.timer.cancel();
        this.unloadAll();
    }
    
    @Nullable
    public RegionManager get(final String name) {
        Preconditions.checkNotNull((Object)name);
        return this.mapping.get(Normal.normal(name));
    }
    
    public List<RegionManager> getLoaded() {
        return Collections.unmodifiableList((List<? extends RegionManager>)new ArrayList<RegionManager>(this.mapping.values()));
    }
    
    public Set<RegionManager> getSaveFailures() {
        return new HashSet<RegionManager>(this.failingSaves);
    }
    
    static {
        log = Logger.getLogger(RegionContainerImpl.class.getCanonicalName());
    }
    
    private class BackgroundSaver extends TimerTask
    {
        @Override
        public void run() {
            synchronized (RegionContainerImpl.this.lock) {
                for (final Map.Entry<Normal, RegionManager> entry : RegionContainerImpl.this.mapping.entrySet()) {
                    final String name = entry.getKey().toString();
                    final RegionManager manager = entry.getValue();
                    try {
                        if (manager.saveChanges()) {
                            RegionContainerImpl.log.info("Region data changes made in '" + name + "' have been background saved");
                        }
                        RegionContainerImpl.this.failingSaves.remove(manager);
                    }
                    catch (final StorageException e) {
                        RegionContainerImpl.this.failingSaves.add(manager);
                        RegionContainerImpl.log.log(Level.WARNING, "Failed to save the region data for '" + name + "' during a periodical save", e);
                    }
                    catch (final Exception e2) {
                        RegionContainerImpl.this.failingSaves.add(manager);
                        RegionContainerImpl.log.log(Level.WARNING, "An expected error occurred during a periodical save", e2);
                    }
                }
            }
        }
    }
    
    private class BackgroundLoader extends TimerTask
    {
        private String lastMsg;
        
        @Override
        public void run() {
            synchronized (RegionContainerImpl.this.lock) {
                if (!RegionContainerImpl.this.failingLoads.isEmpty()) {
                    RegionContainerImpl.log.info("Attempting to load region data that has previously failed to load...");
                    final Iterator<Normal> it = RegionContainerImpl.this.failingLoads.iterator();
                    while (it.hasNext()) {
                        final Normal normal = it.next();
                        try {
                            final RegionManager manager = RegionContainerImpl.this.createAndLoad(normal.toString());
                            RegionContainerImpl.this.mapping.put(normal, manager);
                            it.remove();
                            RegionContainerImpl.log.info("\u0414\u0430\u043d\u043d\u044b\u0435 \u0440\u0435\u0433\u0438\u043e\u043d\u0430 \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d\u044b \u0434\u043b\u044f '" + normal.toString() + "'");
                        }
                        catch (final StorageException e) {
                            if (e.getCause() != null && e.getCause().getMessage().equals(this.lastMsg)) {
                                RegionContainerImpl.log.log(Level.WARNING, "Region data is still failing to load, at least for the world named '" + normal.toString() + "'");
                                break;
                            }
                            RegionContainerImpl.log.log(Level.WARNING, "Region data is still failing to load, at least for the world named '" + normal.toString() + "'", e);
                            this.lastMsg = ((e.getCause() == null) ? e.getMessage() : e.getCause().getMessage());
                            break;
                        }
                    }
                }
            }
        }
    }
}
