// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io.file;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;

public class FilenameException extends WorldEditException
{
    private final String filename;
    
    public FilenameException(final String filename) {
        this.filename = filename;
    }
    
    public FilenameException(final String filename, final Component msg) {
        super(msg);
        this.filename = filename;
    }
    
    @Deprecated
    public FilenameException(final String filename, final String msg) {
        super(msg);
        this.filename = filename;
    }
    
    public String getFilename() {
        return this.filename;
    }
}
