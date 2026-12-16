// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io;

import java.nio.file.Path;
import com.sk89q.worldedit.WorldEdit;

public class WorldEditResourceLoader implements ResourceLoader
{
    private final WorldEdit worldEdit;
    
    public WorldEditResourceLoader(final WorldEdit worldEdit) {
        this.worldEdit = worldEdit;
    }
    
    @Override
    public Path getLocalResource(final String pathName) {
        return this.worldEdit.getWorkingDirectoryPath(pathName);
    }
}
