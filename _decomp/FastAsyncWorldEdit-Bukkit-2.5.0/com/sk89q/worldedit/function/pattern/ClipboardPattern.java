// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.pattern;

import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.clipboard.Clipboard;

public class ClipboardPattern extends RepeatingExtentPattern
{
    public ClipboardPattern(final Clipboard clipboard) {
        this(clipboard, BlockVector3.ZERO);
    }
    
    public ClipboardPattern(final Clipboard clipboard, final BlockVector3 offset) {
        super(clipboard, clipboard.getMinimumPoint(), offset);
    }
}
