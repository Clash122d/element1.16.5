// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io;

import com.fastasyncworldedit.core.internal.io.parallelgzip.ParallelGZIPOutputStream;
import java.util.UUID;
import com.fastasyncworldedit.core.util.MainUtil;
import com.fastasyncworldedit.core.util.task.RunnableVal;
import java.net.URL;
import java.io.FileInputStream;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.WorldEdit;
import com.google.common.base.Preconditions;
import com.fastasyncworldedit.core.extent.clipboard.URIClipboardHolder;
import java.net.URI;
import com.sk89q.worldedit.extension.platform.Actor;
import java.io.File;
import java.io.OutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;

public interface ClipboardFormat
{
    String getName();
    
    Set<String> getAliases();
    
    ClipboardReader getReader(final InputStream inputStream) throws IOException;
    
    ClipboardWriter getWriter(final OutputStream outputStream) throws IOException;
    
    boolean isFormat(final File file);
    
    String getPrimaryFileExtension();
    
    Set<String> getFileExtensions();
    
    default URIClipboardHolder hold(final Actor actor, final URI uri, final InputStream inputStream) throws IOException {
        Preconditions.checkNotNull((Object)actor);
        Preconditions.checkNotNull((Object)uri);
        Preconditions.checkNotNull((Object)inputStream);
        final ClipboardReader reader = this.getReader(inputStream);
        final LocalSession session = WorldEdit.getInstance().getSessionManager().get(actor);
        session.setClipboard(null);
        final Clipboard clipboard = reader.read(actor.getUniqueId());
        final URIClipboardHolder holder = new URIClipboardHolder(uri, clipboard);
        session.setClipboard(holder);
        return holder;
    }
    
    default Clipboard load(final File file) throws IOException {
        return this.load(new FileInputStream(file));
    }
    
    default Clipboard load(final InputStream stream) throws IOException {
        return this.getReader(stream).read();
    }
    
    default URL upload(final Clipboard clipboard) {
        return MainUtil.upload(null, null, this.getPrimaryFileExtension(), new RunnableVal<OutputStream>() {
            @Override
            public void run(final OutputStream value) {
                ClipboardFormat.this.write(value, clipboard);
            }
        });
    }
    
    default void write(final OutputStream value, final Clipboard clipboard) {
        try (final ParallelGZIPOutputStream gzip = new ParallelGZIPOutputStream(value);
             final ClipboardWriter writer = this.getWriter(gzip)) {
            writer.write(clipboard);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
}
