// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io.file;

import com.sk89q.worldedit.util.formatting.text.Component;

public class InvalidFilenameException extends FilenameException
{
    public InvalidFilenameException(final String filename) {
        super(filename);
    }
    
    public InvalidFilenameException(final String filename, final Component msg) {
        super(filename, msg);
    }
    
    @Deprecated
    public InvalidFilenameException(final String filename, final String msg) {
        super(filename, msg);
    }
}
