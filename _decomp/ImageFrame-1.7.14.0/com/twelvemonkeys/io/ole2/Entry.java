// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io.ole2;

import java.util.TreeSet;
import java.util.Collections;
import com.twelvemonkeys.io.SeekableInputStream;
import java.nio.charset.Charset;
import java.io.IOException;
import java.io.DataInput;
import java.util.SortedSet;

public final class Entry implements Comparable<Entry>
{
    String name;
    byte type;
    byte nodeColor;
    int prevDId;
    int nextDId;
    int rootNodeDId;
    long createdTimestamp;
    long modifiedTimestamp;
    int startSId;
    int streamSize;
    CompoundDocument document;
    Entry parent;
    SortedSet<Entry> children;
    public static final int LENGTH = 128;
    static final int EMPTY = 0;
    static final int USER_STORAGE = 1;
    static final int USER_STREAM = 2;
    static final int LOCK_BYTES = 3;
    static final int PROPERTY = 4;
    static final int ROOT_STORAGE = 5;
    private static final SortedSet<Entry> NO_CHILDREN;
    
    private Entry() {
    }
    
    static Entry readEntry(final DataInput dataInput) throws IOException {
        final Entry entry = new Entry();
        entry.read(dataInput);
        return entry;
    }
    
    private void read(final DataInput dataInput) throws IOException {
        final byte[] bytes = new byte[64];
        dataInput.readFully(bytes);
        this.name = new String(bytes, 0, dataInput.readShort() - 2, Charset.forName("UTF-16LE"));
        this.type = dataInput.readByte();
        this.nodeColor = dataInput.readByte();
        this.prevDId = dataInput.readInt();
        this.nextDId = dataInput.readInt();
        this.rootNodeDId = dataInput.readInt();
        if (dataInput.skipBytes(20) != 20) {
            throw new CorruptDocumentException();
        }
        this.createdTimestamp = CompoundDocument.toJavaTimeInMillis(dataInput.readLong());
        this.modifiedTimestamp = CompoundDocument.toJavaTimeInMillis(dataInput.readLong());
        this.startSId = dataInput.readInt();
        this.streamSize = dataInput.readInt();
        dataInput.readInt();
    }
    
    public boolean isRoot() {
        return this.type == 5;
    }
    
    public boolean isDirectory() {
        return this.type == 1;
    }
    
    public boolean isFile() {
        return this.type == 2;
    }
    
    public String getName() {
        return this.name;
    }
    
    public SeekableInputStream getInputStream() throws IOException {
        if (!this.isFile()) {
            return null;
        }
        return this.document.getInputStreamForSId(this.startSId, this.streamSize);
    }
    
    public long length() {
        if (!this.isFile()) {
            return 0L;
        }
        return this.streamSize;
    }
    
    public long created() {
        return this.createdTimestamp;
    }
    
    public long lastModified() {
        return this.modifiedTimestamp;
    }
    
    public Entry getParentEntry() {
        return this.parent;
    }
    
    public Entry getChildEntry(final String name) throws IOException {
        if (this.isFile() || this.rootNodeDId == -1) {
            return null;
        }
        final Entry entry = new Entry();
        entry.name = name;
        entry.parent = this;
        return this.getChildEntries().tailSet(entry).first();
    }
    
    public SortedSet<Entry> getChildEntries() throws IOException {
        if (this.children == null) {
            if (this.isFile() || this.rootNodeDId == -1) {
                this.children = Entry.NO_CHILDREN;
            }
            else {
                this.children = Collections.unmodifiableSortedSet(this.document.getEntries(this.rootNodeDId, this));
            }
        }
        return this.children;
    }
    
    @Override
    public String toString() {
        return "\"" + this.name + "\" (" + (this.isFile() ? "Document" : (this.isDirectory() ? "Directory" : "Root")) + ((this.parent != null) ? (", parent: \"" + this.parent.getName() + "\"") : "") + (this.isFile() ? "" : (", children: " + ((this.children != null) ? String.valueOf(this.children.size()) : "(unknown)"))) + ", SId=" + this.startSId + ", length=" + this.streamSize + ")";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Entry)) {
            return false;
        }
        final Entry entry = (Entry)o;
        return this.name.equals(entry.name) && (this.parent == entry.parent || (this.parent != null && this.parent.equals(entry.parent)));
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode() ^ this.startSId;
    }
    
    @Override
    public int compareTo(final Entry entry) {
        if (this == entry) {
            return 0;
        }
        final int n = this.name.length() - entry.name.length();
        if (n != 0) {
            return n;
        }
        return this.name.compareTo(entry.name);
    }
    
    static {
        NO_CHILDREN = Collections.unmodifiableSortedSet(new TreeSet<Entry>());
    }
}
