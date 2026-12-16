// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io.file;

import com.sk89q.worldedit.util.formatting.text.Component;

public class FilenameResolutionException extends FilenameException
{
    public FilenameResolutionException(final String filename) {
        super(filename);
    }
    
    public FilenameResolutionException(final String filename, final Component msg) {
        super(filename, msg);
    }
    
    @Deprecated
    public FilenameResolutionException(final String filename, final String msg) {
        super(filename, msg);
    }
}
