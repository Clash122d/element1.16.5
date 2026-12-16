// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard;

import java.util.Collections;
import java.util.Set;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.net.URI;
import com.sk89q.worldedit.session.ClipboardHolder;

public class URIClipboardHolder extends ClipboardHolder
{
    private final URI uri;
    
    public URIClipboardHolder(final URI uri, final Clipboard clipboard) {
        super(clipboard);
        Preconditions.checkNotNull((Object)uri);
        this.uri = uri;
    }
    
    public boolean contains(final URI uri) {
        Preconditions.checkNotNull((Object)uri);
        return this.uri.equals(uri);
    }
    
    @Deprecated
    public URI getUri() {
        return this.uri;
    }
    
    public Set<URI> getURIs() {
        return Collections.singleton(this.uri);
    }
    
    public URI getURI(final Clipboard clipboard) {
        return (this.getClipboard() == clipboard) ? this.getUri() : null;
    }
}
