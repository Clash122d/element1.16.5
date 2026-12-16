// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io.file;

import com.sk89q.worldedit.util.formatting.text.Component;

public class FileSelectionAbortedException extends FilenameException
{
    public FileSelectionAbortedException() {
        super("");
    }
    
    @Deprecated
    public FileSelectionAbortedException(final String msg) {
        super("", msg);
    }
    
    public FileSelectionAbortedException(final Component msg) {
        super("", msg);
    }
}
