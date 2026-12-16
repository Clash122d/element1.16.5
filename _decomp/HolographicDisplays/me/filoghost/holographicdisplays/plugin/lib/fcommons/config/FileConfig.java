// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config;

import java.nio.file.Path;

public class FileConfig extends Config
{
    private final Path sourceFile;
    
    public FileConfig(final Path sourceFile) {
        this.sourceFile = sourceFile;
    }
    
    public Path getSourceFile() {
        return this.sourceFile;
    }
}
