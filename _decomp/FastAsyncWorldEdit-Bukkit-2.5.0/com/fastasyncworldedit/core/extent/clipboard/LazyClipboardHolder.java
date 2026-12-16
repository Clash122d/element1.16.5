// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard;

import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardReader;
import java.io.InputStream;
import java.net.URI;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.util.UUID;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormat;
import com.google.common.io.ByteSource;

public class LazyClipboardHolder extends URIClipboardHolder
{
    private final ByteSource source;
    private final ClipboardFormat format;
    private final UUID uuid;
    private Clipboard clipboard;
    
    public LazyClipboardHolder(final URI uri, final ByteSource source, final ClipboardFormat format, final UUID uuid) {
        super(uri, EmptyClipboard.getInstance());
        this.source = source;
        this.format = format;
        this.uuid = ((uuid != null) ? uuid : UUID.randomUUID());
    }
    
    @Override
    public boolean contains(final Clipboard clipboard) {
        return this.clipboard == clipboard;
    }
    
    @Override
    public synchronized Clipboard getClipboard() {
        if (this.clipboard == null) {
            try (final InputStream in = this.source.openBufferedStream()) {
                final ClipboardReader reader = this.format.getReader(in);
                this.clipboard = reader.read(this.uuid);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        return this.clipboard;
    }
    
    @Override
    public URI getURI(final Clipboard clipboard) {
        return (this.clipboard == clipboard) ? this.getUri() : null;
    }
    
    @Override
    public synchronized void close() {
        if (this.clipboard instanceof BlockArrayClipboard) {
            this.clipboard.close();
        }
        this.clipboard = null;
    }
    
    @Override
    public synchronized void flush() {
        if (this.clipboard instanceof BlockArrayClipboard) {
            this.clipboard.flush();
        }
    }
}
