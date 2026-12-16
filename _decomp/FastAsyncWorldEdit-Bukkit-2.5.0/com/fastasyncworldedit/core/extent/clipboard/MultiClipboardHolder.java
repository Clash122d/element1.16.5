// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Collection;
import java.util.UUID;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import com.sk89q.worldedit.session.ClipboardHolder;
import java.util.ArrayList;
import java.net.URI;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.util.List;

public class MultiClipboardHolder extends URIClipboardHolder
{
    private final List<URIClipboardHolder> holders;
    private Clipboard[] cached;
    
    public MultiClipboardHolder() {
        this(URI.create(""));
    }
    
    public MultiClipboardHolder(final URI uri) {
        super(uri, EmptyClipboard.getInstance());
        this.holders = new ArrayList<URIClipboardHolder>();
    }
    
    public MultiClipboardHolder(final URI uri, final URIClipboardHolder... addHolders) {
        this(uri);
        for (final URIClipboardHolder h : addHolders) {
            this.add(h);
        }
    }
    
    public MultiClipboardHolder(final Clipboard clipboard) {
        super(URI.create(""), EmptyClipboard.getInstance());
        this.holders = new ArrayList<URIClipboardHolder>();
        URI uri = URI.create("");
        if (clipboard.getURI() != null) {
            uri = clipboard.getURI();
        }
        this.add(uri, clipboard);
    }
    
    public void remove(final URI uri) {
        this.cached = null;
        if (this.getUri().equals(uri)) {
            for (final ClipboardHolder holder : this.holders) {
                holder.close();
            }
            this.holders.clear();
            return;
        }
        for (int i = this.holders.size() - 1; i >= 0; --i) {
            final URIClipboardHolder holder2 = this.holders.get(i);
            if (holder2.contains(uri)) {
                if (holder2 instanceof final MultiClipboardHolder multiClipboardHolder) {
                    multiClipboardHolder.remove(uri);
                }
                else {
                    this.holders.remove(i).close();
                }
            }
        }
    }
    
    @Override
    public URI getURI(final Clipboard clipboard) {
        for (final ClipboardHolder holder : this.getHolders()) {
            if (holder instanceof final URIClipboardHolder uriHolder) {
                final URI uri = uriHolder.getURI(clipboard);
                if (uri != null) {
                    return uri;
                }
                continue;
            }
        }
        return null;
    }
    
    public void add(final URIClipboardHolder holder) {
        this.add((ClipboardHolder)holder);
    }
    
    @Override
    public boolean contains(final Clipboard clipboard) {
        for (final ClipboardHolder holder : this.holders) {
            if (holder.contains(clipboard)) {
                return true;
            }
        }
        return false;
    }
    
    @Deprecated
    public void add(final ClipboardHolder holder) {
        Preconditions.checkNotNull((Object)holder);
        if (holder instanceof final URIClipboardHolder uriClipboardHolder) {
            this.holders.add(uriClipboardHolder);
        }
        else {
            final URI uri = URI.create(UUID.randomUUID().toString());
            if (!this.contains(uri)) {
                this.holders.add(new URIClipboardHolder(uri, holder.getClipboard()));
            }
        }
        this.cached = null;
    }
    
    public void add(final URI uri, final Clipboard clip) {
        Preconditions.checkNotNull((Object)clip);
        Preconditions.checkNotNull((Object)uri);
        this.add(new URIClipboardHolder(uri, clip));
    }
    
    @Override
    public List<Clipboard> getClipboards() {
        final ArrayList<Clipboard> all = new ArrayList<Clipboard>();
        for (final ClipboardHolder holder : this.holders) {
            all.addAll(holder.getClipboards());
        }
        return all;
    }
    
    @Override
    public List<ClipboardHolder> getHolders() {
        final ArrayList<ClipboardHolder> holders = new ArrayList<ClipboardHolder>();
        for (final ClipboardHolder holder : this.holders) {
            holders.addAll(holder.getHolders());
        }
        return holders;
    }
    
    @Override
    public boolean contains(final URI uri) {
        if (this.getUri().equals(uri)) {
            return true;
        }
        for (final URIClipboardHolder uch : this.holders) {
            if (uch.contains(uri)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Clipboard getClipboard() {
        Clipboard[] available = this.cached;
        if (available == null) {
            available = (this.cached = this.getClipboards().toArray(new Clipboard[0]));
        }
        switch (available.length) {
            case 0: {
                return EmptyClipboard.getInstance();
            }
            case 1: {
                return available[0];
            }
            default: {
                final int index = ThreadLocalRandom.current().nextInt(available.length);
                return available[index];
            }
        }
    }
    
    @Override
    public Set<URI> getURIs() {
        final Set<URI> set = new HashSet<URI>();
        for (final ClipboardHolder holder : this.getHolders()) {
            if (holder instanceof final URIClipboardHolder uriClipboardHolder) {
                final URI uri = uriClipboardHolder.getUri();
                if (uri.toString().isEmpty()) {
                    continue;
                }
                set.add(uri);
            }
        }
        return set;
    }
    
    @Override
    public void close() {
        this.cached = null;
        for (final ClipboardHolder holder : this.holders) {
            holder.close();
        }
    }
    
    @Override
    public void flush() {
        for (final ClipboardHolder holder : this.holders) {
            try {
                holder.flush();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
    }
}
