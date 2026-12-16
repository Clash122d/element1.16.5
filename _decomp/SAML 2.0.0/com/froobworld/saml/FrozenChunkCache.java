// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml;

import java.io.IOException;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.bukkit.Chunk;
import org.bukkit.Location;
import java.util.Iterator;
import org.bukkit.configuration.file.YamlConfiguration;
import java.util.HashSet;
import java.io.File;
import com.froobworld.saml.utils.ChunkCoordinates;
import java.util.Set;

public class FrozenChunkCache
{
    private Set<ChunkCoordinates> frozenChunkCoordinates;
    private File cacheFile;
    private boolean unsavedChanges;
    private boolean shouldSaveOnExit;
    
    public FrozenChunkCache(final File cacheFile, final Saml saml, final boolean loadFromFile) {
        this.cacheFile = cacheFile;
        this.frozenChunkCoordinates = new HashSet<ChunkCoordinates>();
        if (loadFromFile) {
            this.loadFromFile();
        }
        this.unsavedChanges = false;
        this.shouldSaveOnExit = (!saml.getSamlConfig().getBoolean("unfreeze-on-shutdown") || !saml.getSamlConfig().getBoolean("unfreeze-on-unload"));
    }
    
    public boolean shouldSaveOnExit() {
        return this.shouldSaveOnExit;
    }
    
    public void setShouldSaveOnExit() {
        this.shouldSaveOnExit = true;
    }
    
    private void loadFromFile() {
        final YamlConfiguration config = YamlConfiguration.loadConfiguration(this.cacheFile);
        for (final String string : config.getStringList("frozen-chunks")) {
            this.frozenChunkCoordinates.add(ChunkCoordinates.fromString(string));
        }
    }
    
    public void addChunk(final Location location) {
        this.frozenChunkCoordinates.add(new ChunkCoordinates(location.getWorld().getUID(), location.getBlockX() >> 4, location.getBlockZ() >> 4));
        this.unsavedChanges = true;
    }
    
    public void removeChunk(final Chunk chunk) {
        this.frozenChunkCoordinates.remove(new ChunkCoordinates(chunk.getWorld().getUID(), chunk.getX(), chunk.getZ()));
        this.unsavedChanges = true;
    }
    
    public void deleteCacheFile() {
        this.cacheFile.delete();
    }
    
    public Set<ChunkCoordinates> getFrozenChunkCoordinates() {
        return this.frozenChunkCoordinates;
    }
    
    public boolean hasUnsavedChanges() {
        return this.unsavedChanges;
    }
    
    public void saveToFile() {
        final JsonObject jsonObject = new JsonObject();
        final JsonArray jsonArray = new JsonArray();
        for (final ChunkCoordinates coords : this.frozenChunkCoordinates) {
            jsonArray.add(coords.toString());
        }
        jsonObject.add("frozen-chunks", (JsonElement)jsonArray);
        try {
            if (!this.cacheFile.exists()) {
                this.cacheFile.createNewFile();
            }
            new Thread(new Runnable() {
                @Override
                public void run() {
                    try (final BufferedWriter writer = new BufferedWriter(new FileWriter(FrozenChunkCache.this.cacheFile))) {
                        writer.append((CharSequence)jsonObject.toString());
                        writer.flush();
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                }
            }).start();
            this.unsavedChanges = false;
        }
        catch (final IOException e) {
            e.printStackTrace();
            Saml.logger().warning("There was a problem creating the frozen chunk cache file.");
        }
    }
}
