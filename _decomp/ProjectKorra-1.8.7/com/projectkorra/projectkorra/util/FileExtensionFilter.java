// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.io.File;
import java.io.FileFilter;

public final class FileExtensionFilter implements FileFilter
{
    private final String extension;
    
    public FileExtensionFilter(final String extension) {
        this.extension = extension;
    }
    
    @Override
    public boolean accept(final File file) {
        return file.getName().endsWith(this.extension);
    }
}
