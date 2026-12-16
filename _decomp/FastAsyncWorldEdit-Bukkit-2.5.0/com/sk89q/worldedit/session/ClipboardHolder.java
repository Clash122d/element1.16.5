// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.session;

import java.io.IOException;
import com.sk89q.worldedit.extent.Extent;
import java.util.Collections;
import java.util.List;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.transform.Identity;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.io.Flushable;
import java.io.Closeable;

public class ClipboardHolder implements Closeable, Flushable
{
    private Clipboard clipboard;
    private Transform transform;
    
    public ClipboardHolder(final Clipboard clipboard) {
        this.transform = new Identity();
        Preconditions.checkNotNull((Object)clipboard);
        this.clipboard = clipboard;
    }
    
    @Deprecated
    public Clipboard getClipboard() {
        return this.clipboard;
    }
    
    public List<Clipboard> getClipboards() {
        return Collections.singletonList(this.getClipboard());
    }
    
    public boolean contains(final Clipboard clipboard) {
        return this.clipboard == clipboard;
    }
    
    public List<ClipboardHolder> getHolders() {
        return Collections.singletonList(this);
    }
    
    public void setTransform(final Transform transform) {
        Preconditions.checkNotNull((Object)transform);
        this.transform = transform;
    }
    
    public Transform getTransform() {
        return this.transform;
    }
    
    public PasteBuilder createPaste(final Extent targetExtent) {
        return new PasteBuilder(this, targetExtent);
    }
    
    @Override
    public void close() {
        if (this.clipboard != null) {
            this.clipboard.close();
        }
        this.clipboard = null;
    }
    
    @Override
    public void flush() throws IOException {
        if (this.clipboard != null) {
            this.clipboard.flush();
        }
    }
}
