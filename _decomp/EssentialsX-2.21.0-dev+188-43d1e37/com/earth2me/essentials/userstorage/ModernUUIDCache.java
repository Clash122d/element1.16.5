// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.userstorage;

import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import com.google.common.io.Files;
import java.io.IOException;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.HashSet;
import java.util.logging.Level;
import com.earth2me.essentials.utils.StringUtil;
import java.util.Map;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Executors;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.ScheduledExecutorService;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.ess3.api.IEssentials;

public class ModernUUIDCache
{
    private final IEssentials ess;
    private final ConcurrentHashMap<String, UUID> nameToUuidMap;
    private final Set<UUID> uuidCache;
    private final ScheduledExecutorService writeExecutor;
    private final AtomicBoolean pendingNameWrite;
    private final AtomicBoolean pendingUuidWrite;
    private final File nameToUuidFile;
    private final File uuidCacheFile;
    
    public ModernUUIDCache(final IEssentials ess) {
        this.nameToUuidMap = new ConcurrentHashMap<String, UUID>();
        this.uuidCache = (Set<UUID>)ConcurrentHashMap.newKeySet();
        this.writeExecutor = Executors.newSingleThreadScheduledExecutor();
        this.pendingNameWrite = new AtomicBoolean(false);
        this.pendingUuidWrite = new AtomicBoolean(false);
        this.ess = ess;
        this.nameToUuidFile = new File(ess.getDataFolder(), "usermap.bin");
        this.uuidCacheFile = new File(ess.getDataFolder(), "uuids.bin");
        this.loadCache();
        this.writeExecutor.scheduleWithFixedDelay(() -> {
            if (this.pendingNameWrite.compareAndSet(true, false)) {
                this.saveNameToUuidCache();
            }
            if (this.pendingUuidWrite.compareAndSet(true, false)) {
                this.saveUuidCache();
            }
        }, 5L, 5L, TimeUnit.SECONDS);
    }
    
    protected UUID getCachedUUID(final String name) {
        return this.nameToUuidMap.get(this.getSanitizedName(name));
    }
    
    protected Set<UUID> getCachedUUIDs() {
        return Collections.unmodifiableSet((Set<? extends UUID>)this.uuidCache);
    }
    
    protected Map<String, UUID> getNameCache() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends UUID>)this.nameToUuidMap);
    }
    
    protected int getCacheSize() {
        return this.uuidCache.size();
    }
    
    protected String getSanitizedName(final String name) {
        return this.ess.getSettings().isSafeUsermap() ? StringUtil.safeString(name) : name;
    }
    
    protected void updateCache(final UUID uuid, final String name) {
        if (this.uuidCache.add(uuid)) {
            this.pendingUuidWrite.set(true);
        }
        if (name != null) {
            final String sanitizedName = this.getSanitizedName(name);
            final UUID replacedUuid = this.nameToUuidMap.put(sanitizedName, uuid);
            if (!uuid.equals(replacedUuid)) {
                if (this.ess.getSettings().isDebug()) {
                    this.ess.getLogger().log(Level.WARNING, "Replaced UUID during cache update for " + sanitizedName + ": " + replacedUuid + " -> " + uuid);
                }
                this.pendingNameWrite.set(true);
            }
        }
    }
    
    protected void removeCache(final UUID uuid) {
        if (uuid == null) {
            return;
        }
        if (this.uuidCache.remove(uuid)) {
            this.pendingUuidWrite.set(true);
        }
        final Set<String> toRemove = new HashSet<String>();
        for (final Map.Entry<String, UUID> entry : this.nameToUuidMap.entrySet()) {
            if (uuid.equals(entry.getValue())) {
                toRemove.add(entry.getKey());
            }
        }
        for (final String name : toRemove) {
            this.nameToUuidMap.remove(name);
        }
        if (!toRemove.isEmpty()) {
            this.pendingNameWrite.set(true);
        }
    }
    
    private void loadCache() {
        final boolean debug = this.ess.getSettings().isDebug();
        try {
            if (!this.nameToUuidFile.exists()) {
                if (!this.nameToUuidFile.createNewFile()) {
                    throw new RuntimeException("Error while creating usermap.bin");
                }
                return;
            }
            else {
                if (debug) {
                    this.ess.getLogger().log(Level.INFO, "Loading Name->UUID cache from disk...");
                }
                this.nameToUuidMap.clear();
                try (final DataInputStream dis = new DataInputStream(new FileInputStream(this.nameToUuidFile))) {
                    while (dis.available() > 0) {
                        final String username = dis.readUTF();
                        final UUID uuid = new UUID(dis.readLong(), dis.readLong());
                        final UUID previous = this.nameToUuidMap.put(username, uuid);
                        if (previous != null && debug) {
                            this.ess.getLogger().log(Level.WARNING, "Replaced UUID during cache load for " + username + ": " + previous + " -> " + uuid);
                        }
                    }
                }
            }
        }
        catch (final IOException e) {
            this.ess.getLogger().log(Level.SEVERE, "Error while loading Name->UUID cache", e);
        }
        try {
            if (!this.uuidCacheFile.exists()) {
                if (!this.uuidCacheFile.createNewFile()) {
                    throw new RuntimeException("Error while creating uuids.bin");
                }
            }
            else {
                if (debug) {
                    this.ess.getLogger().log(Level.INFO, "Loading UUID cache from disk...");
                }
                this.uuidCache.clear();
                try (final DataInputStream dis = new DataInputStream(new FileInputStream(this.uuidCacheFile))) {
                    while (dis.available() > 0) {
                        final UUID uuid2 = new UUID(dis.readLong(), dis.readLong());
                        if (this.uuidCache.contains(uuid2) && debug) {
                            this.ess.getLogger().log(Level.WARNING, "UUID " + uuid2 + " duplicated in cache");
                        }
                        this.uuidCache.add(uuid2);
                    }
                }
            }
        }
        catch (final IOException e) {
            this.ess.getLogger().log(Level.SEVERE, "Error while loading UUID cache", e);
        }
    }
    
    private void saveUuidCache() {
        if (this.ess.getSettings().isDebug()) {
            this.ess.getLogger().log(Level.INFO, "Saving UUID cache to disk...");
        }
        try {
            final File tmpMap = File.createTempFile("uuids", ".tmp.bin", this.ess.getDataFolder());
            writeUuidCache(tmpMap, this.uuidCache);
            Files.move(tmpMap, this.uuidCacheFile);
        }
        catch (final IOException e) {
            this.ess.getLogger().log(Level.SEVERE, "Error while saving UUID cache", e);
        }
    }
    
    private void saveNameToUuidCache() {
        if (this.ess.getSettings().isDebug()) {
            this.ess.getLogger().log(Level.INFO, "Saving Name->UUID cache to disk...");
        }
        try {
            final File tmpMap = File.createTempFile("usermap", ".tmp.bin", this.ess.getDataFolder());
            writeNameUuidMap(tmpMap, this.nameToUuidMap);
            Files.move(tmpMap, this.nameToUuidFile);
        }
        catch (final IOException e) {
            this.ess.getLogger().log(Level.SEVERE, "Error while saving Name->UUID cache", e);
        }
    }
    
    protected void blockingSave() {
        this.saveUuidCache();
        this.saveNameToUuidCache();
    }
    
    public static void writeUuidCache(final File file, final Set<UUID> uuids) throws IOException {
        try (final DataOutputStream dos = new DataOutputStream(new FileOutputStream(file))) {
            for (final UUID uuid : uuids) {
                dos.writeLong(uuid.getMostSignificantBits());
                dos.writeLong(uuid.getLeastSignificantBits());
            }
        }
    }
    
    public static void writeNameUuidMap(final File file, final Map<String, UUID> nameToUuidMap) throws IOException {
        try (final DataOutputStream dos = new DataOutputStream(new FileOutputStream(file))) {
            for (final Map.Entry<String, UUID> entry : nameToUuidMap.entrySet()) {
                dos.writeUTF(entry.getKey());
                final UUID uuid = entry.getValue();
                dos.writeLong(uuid.getMostSignificantBits());
                dos.writeLong(uuid.getLeastSignificantBits());
            }
        }
    }
    
    public void shutdown() {
        this.writeExecutor.shutdownNow();
        this.blockingSave();
    }
}
