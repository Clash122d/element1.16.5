// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage.file;

import com.sk89q.worldguard.protection.managers.storage.StorageException;
import java.util.ArrayList;
import java.util.List;
import com.sk89q.worldguard.protection.managers.storage.RegionDatabase;
import java.io.IOException;
import com.google.common.base.Preconditions;
import java.io.File;
import com.sk89q.worldguard.protection.managers.storage.RegionDriver;

public class DirectoryYamlDriver implements RegionDriver
{
    private final File rootDir;
    private final String filename;
    
    public DirectoryYamlDriver(final File rootDir, final String filename) {
        Preconditions.checkNotNull((Object)rootDir);
        Preconditions.checkNotNull((Object)filename);
        this.rootDir = rootDir;
        this.filename = filename;
    }
    
    private File getPath(final String id) {
        Preconditions.checkNotNull((Object)id);
        final File f = new File(this.rootDir, id + File.separator + this.filename);
        try {
            f.getCanonicalPath();
            return f;
        }
        catch (final IOException e) {
            throw new IllegalArgumentException("Invalid file path for the world's regions file");
        }
    }
    
    @Override
    public RegionDatabase get(final String id) {
        Preconditions.checkNotNull((Object)id);
        final File file = this.getPath(id);
        return new YamlRegionFile(id, file);
    }
    
    @Override
    public List<RegionDatabase> getAll() throws StorageException {
        final List<RegionDatabase> stores = new ArrayList<RegionDatabase>();
        final File[] files = this.rootDir.listFiles();
        if (files != null) {
            for (final File dir : files) {
                if (dir.isDirectory() && new File(dir, "regions.yml").isFile()) {
                    stores.add(new YamlRegionFile(dir.getName(), this.getPath(dir.getName())));
                }
            }
        }
        return stores;
    }
}
